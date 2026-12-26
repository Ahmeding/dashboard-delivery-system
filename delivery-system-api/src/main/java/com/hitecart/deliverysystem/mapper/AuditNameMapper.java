package com.hitecart.deliverysystem.mapper;

import com.hitecart.deliverysystem.dto.AbstractAuditResponse;
import com.hitecart.deliverysystem.services.AuditService;
import lombok.RequiredArgsConstructor;
import org.mapstruct.AfterMapping;
import org.mapstruct.MappingTarget;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuditNameMapper {
    private final AuditService auditService;
    @AfterMapping
    public void fillNames(
           @MappingTarget AbstractAuditResponse response
    ){
            if(response.getCreatedBy() != null){
                response.setCreatedByName(auditService.getCreatorName(response.getCreatedBy()));
            }
            if(response.getLastModifiedBy()!=null){
                response.setLastModifiedByName(
                        auditService.getCreatorName(response.getLastModifiedBy())
                );
            }
    }
}
