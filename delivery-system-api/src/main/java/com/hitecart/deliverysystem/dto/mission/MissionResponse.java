package com.hitecart.deliverysystem.dto.mission;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hitecart.deliverysystem.dto.AbstractAuditResponse;
import com.hitecart.deliverysystem.dto.deliverydestination.DeliveryDestinationResponse;
import com.hitecart.deliverysystem.dto.missionexpense.MissionExpenseResponse;
import com.hitecart.deliverysystem.dto.missionvehicle.MissionVehicleResponse;
import com.hitecart.deliverysystem.dto.stoppoint.StopPointResponse;
import com.hitecart.deliverysystem.model.enums.AssignmentStatus;
import com.hitecart.deliverysystem.model.enums.MissionStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class MissionResponse extends AbstractAuditResponse {


    private Integer id;
    private String reference;
    private String title;
    private String comment;
    private BigDecimal volume;
    private BigDecimal weight;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", format = "date-time", example = "2025-05-27T06:00:00")
    private LocalDateTime startDate;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", format = "date-time", example = "2025-05-27T06:00:00")
    private LocalDateTime endDate;
    private double startMileage;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", format = "date-time", example = "2025-05-27T06:00:00")
    private LocalDateTime eta;
    private double endMileage;
    private AssignmentStatus assignmentStatus;
    private MissionStatus missionStatus;
    private Boolean  isAccomplished;
    boolean returnTransportRequired;


    private List<StopPointResponse> stopPoints;
    private List<MissionVehicleResponse> missionVehicles;
    private List<MissionExpenseResponse> missionExpenses;
    private DeliveryDestinationResponse deliveryDestination;

}
