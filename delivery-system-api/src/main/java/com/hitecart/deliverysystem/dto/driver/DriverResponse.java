package com.hitecart.deliverysystem.dto.driver;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hitecart.deliverysystem.dto.AbstractAuditResponse;
import com.hitecart.deliverysystem.dto.address.AddressResponse;
import com.hitecart.deliverysystem.dto.role.RoleResponse;
import com.hitecart.deliverysystem.model.DriverStats;
import com.hitecart.deliverysystem.model.enums.DriverExperience;
import com.hitecart.deliverysystem.model.enums.DrivingLicenseType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class DriverResponse extends AbstractAuditResponse {

    @Schema(description = "Unique user identifier", example = "12345")
    private Integer id;

    @Schema(description = "User's family name", example = "Dupont")
    private String lastname;

    @Schema(description = "User's given name", example = "Marie")
    private String firstname;

    @Schema(description = "Contact phone number", example = "+33 6 12 34 56 78")
    private String phoneNbr;

    @Schema(description = "Verified email address", example = "marie.dupont@example.com")
    private String email;

    @Schema(description = "Experience classification")
    private DriverExperience experienceLevel;

    private AddressResponse address;
    private boolean accountLocked;
    @Schema(description = "Whether the login account is enabled")
    private boolean enabled;

    @Schema(
            description = "Whether the driver is authorized for mission assignments",
            example = "true"
    )
    private boolean operationalActive;
    //Driver
    private String drivingLicenseNbr;
    private DrivingLicenseType drivingLicenseType;
    private String secuNbr;
    private String rib;

    private boolean isAssigned;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", format = "date-time", example = "2025-05-27T06:00:00")
    private LocalDateTime nextAvailableTime;

    private double rate;
    private DriverStats stats;

    private List<Integer> employmentContractsIds;
    private List<Integer> assignmentIds;
    private List<RoleResponse> roles;

}

