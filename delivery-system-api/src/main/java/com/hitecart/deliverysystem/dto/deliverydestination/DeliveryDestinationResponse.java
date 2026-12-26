package com.hitecart.deliverysystem.dto.deliverydestination;

import com.hitecart.deliverysystem.dto.AbstractAuditResponse;
import com.hitecart.deliverysystem.dto.deliverypoint.DeliveryPointResponse;
import com.hitecart.deliverysystem.dto.deliveryservice.DeliveryServiceResponse;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class DeliveryDestinationResponse extends AbstractAuditResponse {
        private Integer id;
        private String reference;
        private DeliveryServiceResponse deliveryService;
        private List<Integer> deliveryPointIds;
}
