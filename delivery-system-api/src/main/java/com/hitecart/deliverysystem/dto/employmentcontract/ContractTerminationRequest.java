package com.hitecart.deliverysystem.dto.employmentcontract;

import com.hitecart.deliverysystem.model.enums.TerminationReason;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record ContractTerminationRequest(

   @NotNull(message = "Termination date is required")
LocalDate terminationDate,
@NotNull(message = "Termination reason is required")
TerminationReason terminationReason,


   @Size(max = 500, message = "Comment cannot exceed 500 characters")
   String terminationComment
) {}
