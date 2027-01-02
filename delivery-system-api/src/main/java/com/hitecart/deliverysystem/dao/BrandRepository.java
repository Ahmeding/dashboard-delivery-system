package com.hitecart.deliverysystem.dao;

import com.hitecart.deliverysystem.model.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

/**
 * Provides persistence operations for brands
 * and client-specific brand queries.
 */
@Repository
public interface BrandRepository
        extends JpaRepository<Brand, Integer> {

    /**
     * Retrieves all brands belonging to a client.
     *
     * @param clientId the client identifier
     * @return the client's brands ordered by name
     */
    List<Brand> findAllByClient_IdOrderByNameAsc(
            Integer clientId
    );

    /**
     * Retrieves active brands belonging to a client.
     *
     * @param clientId the client identifier
     * @return active brands ordered by name
     */
    List<Brand> findAllByClient_IdAndEnabledTrueOrderByNameAsc(
            Integer clientId
    );

    /**
     * Finds a brand belonging to a specific client.
     *
     * @param id the brand identifier
     * @param clientId the client identifier
     * @return the matching brand if present
     */
    Optional<Brand> findByIdAndClient_Id(
            Integer id,
            Integer clientId
    );

    /**
     * Checks whether a client already owns a brand
     * with the specified name, ignoring case.
     *
     * @param clientId the client identifier
     * @param name the brand name
     * @return true if the brand already exists
     */
    boolean existsByClient_IdAndNameIgnoreCase(
            Integer clientId,
            String name
    );

    /**
     * Retrieves the requested brands belonging to a client
     * using a single database query.
     *
     * @param clientId the client identifier
     * @param brandIds the requested brand identifiers
     * @return matching brands belonging to the client
     */
    List<Brand> findAllByClient_IdAndIdIn(
            Integer clientId,
            Collection<Integer> brandIds
    );
}
