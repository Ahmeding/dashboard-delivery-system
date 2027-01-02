package com.hitecart.deliverysystem.services.impl;

import com.hitecart.deliverysystem.dao.BrandRepository;
import com.hitecart.deliverysystem.dao.ClientRepository;
import com.hitecart.deliverysystem.dto.brand.BrandRequest;
import com.hitecart.deliverysystem.dto.brand.BrandResponse;
import com.hitecart.deliverysystem.exception.EntityNotFoundException;
import com.hitecart.deliverysystem.exception.ErrorCodes;
import com.hitecart.deliverysystem.exception.InvalidOperationException;
import com.hitecart.deliverysystem.mapper.BrandMapper;
import com.hitecart.deliverysystem.model.Brand;
import com.hitecart.deliverysystem.model.Client;
import com.hitecart.deliverysystem.services.BrandService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Implements brand management business rules,
 * including client ownership and duplicate prevention.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BrandServiceImpl implements BrandService {

    private final BrandRepository brandRepository;
    private final ClientRepository clientRepository;
    private final BrandMapper brandMapper;

    /**
     * Creates a brand after validating its owner and name.
     *
     * @param request the validated creation request
     * @return the created brand
     * @throws EntityNotFoundException if the client does not exist
     * @throws InvalidOperationException if the brand already exists
     */
    @Override
    @Transactional
    public BrandResponse save(BrandRequest request) {

        Client client = findClientOrThrow(request.clientId());

        String name = request.name().strip();

        if (brandRepository.existsByClient_IdAndNameIgnoreCase(
                client.getId(), name)) {

            throw new InvalidOperationException(
                    "This brand already exists for the client.",
                    ErrorCodes.BRAND_ALREADY_EXISTS
            );
        }

        Brand brand = brandMapper.toEntity(request);

        brand.setName(name);
        brand.setClient(client);

        return brandMapper.toResponse(
                brandRepository.save(brand)
        );
    }

    /**
     * Retrieves all brands belonging to an existing client.
     *
     * @param clientId the client identifier
     * @return brands ordered alphabetically
     * @throws EntityNotFoundException if the client does not exist
     */
    @Override
    public List<BrandResponse> findAllByClientId(Integer clientId) {

        findClientOrThrow(clientId);

        return brandRepository
                .findAllByClient_IdOrderByNameAsc(clientId)
                .stream()
                .map(brandMapper::toResponse)
                .toList();
    }

    /**
     * Resolves the requested brands and verifies that they
     * are active and belong to the specified client.
     *
     * @param clientId the owning client identifier
     * @param brandIds the requested brand identifiers
     * @return the validated brands
     * @throws InvalidOperationException if a brand is missing,
     *         inactive or belongs to another client
     */
    @Override
    public Set<Brand> resolveBrandsForClient(
            Integer clientId,
            Set<Integer> brandIds
    ) {
        if (brandIds == null || brandIds.isEmpty()) {
            return new HashSet<>();
        }

        List<Brand> brands =
                brandRepository.findAllByClient_IdAndIdIn(
                        clientId,
                        brandIds
                );

        if (brands.size() != brandIds.size()) {
            throw new InvalidOperationException(
                    "One or more brands are unavailable for this client.",
                    ErrorCodes.BRAND_CLIENT_MISMATCH
            );
        }

        boolean containsInactiveBrand = brands.stream()
                .anyMatch(brand -> !brand.isEnabled());

        if (containsInactiveBrand) {
            throw new InvalidOperationException(
                    "Inactive brands cannot be assigned.",
                    ErrorCodes.BRAND_NOT_VALID_OPERATION
            );
        }

        return new HashSet<>(brands);
    }

    /**
     * Retrieves an existing client by its identifier.
     *
     * @param clientId the client identifier
     * @return the existing client
     * @throws EntityNotFoundException if the client does not exist
     */
    private Client findClientOrThrow(Integer clientId) {

        return clientRepository.findById(clientId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Client not found with ID: " + clientId,
                        ErrorCodes.CLIENT_NOT_FOUND
                ));
    }
}
