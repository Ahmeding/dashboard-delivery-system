package com.hitecart.deliverysystem.dto.brand;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * Represents the data required to create a brand.
 *
 * @param name the brand name
 * @param description an optional brand description
 * @param clientId the identifier of the owning client
 */
public record BrandRequest(

        @NotBlank(message = "Brand name is required")
        @Size(max = 100, message = "Brand name must not exceed 100 characters")
        String name,

        @Size(max = 500, message = "Description must not exceed 500 characters")
        String description,

        @NotNull(message = "Client ID is required")
        @Positive(message = "Client ID must be positive")
        Integer clientId

) {
}
