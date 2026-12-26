package com.hitecart.deliverysystem.dto.user;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hitecart.deliverysystem.dto.AbstractAuditResponse;
import com.hitecart.deliverysystem.dto.address.AddressResponse;
import com.hitecart.deliverysystem.dto.notification.NotificationResponse;
import com.hitecart.deliverysystem.dto.role.RoleResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class UserResponse extends AbstractAuditResponse {
    private Integer id;
    private String firstname;
    private String lastname;
    private String phoneNbr;
    private String email;
    private AddressResponse address;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @Schema(type = "string", format = "date", example = "2025-05-27")
    private LocalDate birthDate;
    private boolean accountLocked;
    private boolean enabled;

    private List<RoleResponse> roles;

}
