package com.hitecart.deliverysystem.dto.feedback;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hitecart.deliverysystem.dto.AbstractAuditResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class FeedbackResponse extends AbstractAuditResponse {
    private Integer id;
    private Double note;
    private String comment;
    private boolean ownFeedback;

}
