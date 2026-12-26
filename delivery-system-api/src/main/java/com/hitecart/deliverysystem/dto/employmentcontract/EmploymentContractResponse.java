package com.hitecart.deliverysystem.dto.employmentcontract;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hitecart.deliverysystem.dto.AbstractAuditResponse;
import com.hitecart.deliverysystem.dto.driver.DriverResponse;
import com.hitecart.deliverysystem.model.Driver;
import com.hitecart.deliverysystem.model.enums.ContractStatus;
import com.hitecart.deliverysystem.model.enums.ContractType;
import com.hitecart.deliverysystem.model.enums.TerminationReason;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class EmploymentContractResponse extends AbstractAuditResponse {

    private Integer id;
    private String reference;
    private ContractType contractType;
    private ContractStatus contractStatus;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @Schema(type = "string", format = "date", example = "27-05-2025")
    private LocalDate startDate;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @Schema(type = "string", format = "date", example = "27-05-2025")
    private LocalDate endDate;
    private LocalDate terminationDate;
    private TerminationReason terminationReason;
    private String terminationComment;
    private Integer driverId;
    private String driverFirstname;
    private String driverLastname;

}
