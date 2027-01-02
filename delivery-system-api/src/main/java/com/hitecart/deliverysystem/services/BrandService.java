package com.hitecart.deliverysystem.services;

import com.hitecart.deliverysystem.dto.brand.BrandRequest;
import com.hitecart.deliverysystem.dto.brand.BrandResponse;
import com.hitecart.deliverysystem.model.Brand;

import java.util.List;
import java.util.Set;

/**
 * Defines business operations for managing client brands.
 */
public interface BrandService {

    /**
     * Creates a brand for an existing client.
     *
     * @param request the brand creation request
     * @return the created brand
     */
    BrandResponse save(BrandRequest request);

    /**
     * Retrieves all brands belonging to a client.
     *
     * @param clientId the client identifier
     * @return the client's brands
     */
    List<BrandResponse> findAllByClientId(Integer clientId);

    /**
     * Retrieves active brands belonging to the specified client.
     *
     * @param clientId the owning client identifier
     * @param brandIds the requested brand identifiers
     * @return the validated brand entities
     */
    Set<Brand> resolveBrandsForClient(
            Integer clientId,
            Set<Integer> brandIds
    );
}
