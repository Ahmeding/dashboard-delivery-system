package com.hitecart.deliverysystem.security.authorization.MissionExpense;

import org.springframework.security.access.prepost.PreAuthorize;

import java.lang.annotation.*;

@Target({ElementType.METHOD,ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
public @interface CanCreateMissionExpense {
}
