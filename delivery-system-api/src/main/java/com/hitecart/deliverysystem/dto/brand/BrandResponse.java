package com.hitecart.deliverysystem.dto.brand;

import com.hitecart.deliverysystem.dto.AbstractAuditResponse;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents brand information returned by the API,
 * including ownership and audit information.
 */
@Getter
@Setter
public class BrandResponse extends AbstractAuditResponse {

    private Integer id;

    private String name;

    private String description;

    private boolean enabled;

    private Integer clientId;
}
