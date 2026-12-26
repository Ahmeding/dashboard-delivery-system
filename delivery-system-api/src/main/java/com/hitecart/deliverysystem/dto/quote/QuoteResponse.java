package com.hitecart.deliverysystem.dto.quote;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hitecart.deliverysystem.dto.AbstractAuditResponse;
import com.hitecart.deliverysystem.dto.client.ClientResponse;
import com.hitecart.deliverysystem.dto.quoteline.QuoteLineResponse;
import com.hitecart.deliverysystem.model.enums.QuoteStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class QuoteResponse extends AbstractAuditResponse {

    private Integer id;
    private String reference;
    private String code;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", format = "date-time", example = "2025-05-27T06:00:00")
    private LocalDateTime quoteDate;
    private BigDecimal totalAmountHT;
    private BigDecimal totalAmountTTC;
    private QuoteStatus quoteStatus;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", format = "date-time", example = "2025-05-27T06:00:00")
    private LocalDate expDate;

    private ClientResponse client;

    private List<QuoteLineResponse> quoteLines;
}
