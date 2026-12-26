package com.hitecart.deliverysystem.dto.sparepart;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hitecart.deliverysystem.dto.AbstractAuditResponse;
import com.hitecart.deliverysystem.dto.repair.RepairResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class SparePartResponse extends AbstractAuditResponse {

    private Integer id;
    private String reference;
    private String name;
    private BigDecimal price;
    private Double quantity;
    private Integer repairId;
}
