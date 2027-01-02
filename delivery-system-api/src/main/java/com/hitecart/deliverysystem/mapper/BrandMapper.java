package com.hitecart.deliverysystem.mapper;

import com.hitecart.deliverysystem.dto.brand.BrandRequest;
import com.hitecart.deliverysystem.dto.brand.BrandResponse;
import com.hitecart.deliverysystem.model.Brand;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Converts brand entities and their corresponding DTOs.
 */
@Mapper(
        componentModel = "spring",
        uses = AuditNameMapper.class
)
public interface BrandMapper {

    /**
     * Creates a brand entity from the allowed request fields.
     *
     * @param request the brand creation request
     * @return the mapped brand entity
     */
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "name", source = "name")
    @Mapping(target = "description", source = "description")
    Brand toEntity(BrandRequest request);

    /**
     * Converts a brand entity into an API response.
     *
     * @param brand the brand entity
     * @return the corresponding brand response
     */
    @Mapping(target = "clientId", source = "client.id")
    BrandResponse toResponse(Brand brand);
}
