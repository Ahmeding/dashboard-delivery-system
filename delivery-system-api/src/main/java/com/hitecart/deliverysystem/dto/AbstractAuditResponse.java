package com.hitecart.deliverysystem.dto;

import java.time.LocalDateTime;

public class AbstractAuditResponse {
    private Integer createdBy;
    private String createdByName;

    private Integer lastModifiedBy;
    private String lastModifiedByName;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
