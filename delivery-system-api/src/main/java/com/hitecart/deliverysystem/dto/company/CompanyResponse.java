package com.hitecart.deliverysystem.dto.company;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hitecart.deliverysystem.dto.AbstractAuditResponse;
import com.hitecart.deliverysystem.dto.address.AddressResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class CompanyResponse extends AbstractAuditResponse {
    private Integer id;
    private String name;
    private String taxNbr;
    private String phoneNbr;
    private String email;
    private AddressResponse address;

}
