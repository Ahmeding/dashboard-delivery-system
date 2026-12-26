package com.hitecart.deliverysystem.dto.deliverypointcategory;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hitecart.deliverysystem.dto.AbstractAuditResponse;
import com.hitecart.deliverysystem.dto.deliverypoint.DeliveryPointResponse;
import com.hitecart.deliverysystem.model.DeliveryPoint;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class DeliveryPointCatResponse extends AbstractAuditResponse {
    private Integer id;
    private String reference;
    private String name;
    private String description;
    private Double additionalFees;

    private List<Integer> deliveryPointIds;

}
