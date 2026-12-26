package com.hitecart.deliverysystem.dto.order;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hitecart.deliverysystem.dto.AbstractAuditResponse;
import com.hitecart.deliverysystem.dto.orderline.OrderLineResponse;
import com.hitecart.deliverysystem.model.enums.OrderStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class OrderResponse extends AbstractAuditResponse {

    private Integer id;
    private String reference;
    private String code;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", format = "date-time", example = "2025-05-27T06:00:00")
    private LocalDateTime orderDate;
    private BigDecimal totalAmountHT;
    private BigDecimal totalAmountTTC;
    private OrderStatus orderStatus;
    private Integer clientId;
    private List<OrderLineResponse> orderLines;
}
