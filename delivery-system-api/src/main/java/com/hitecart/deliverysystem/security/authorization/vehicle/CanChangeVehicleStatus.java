package com.hitecart.deliverysystem.security.authorization.vehicle;

import org.springframework.security.access.prepost.PreAuthorize;

import java.lang.annotation.*;

@Target({ElementType.METHOD,ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@PreAuthorize("hasAuthority('ROLE_MANAGER')")
public @interface CanChangeVehicleStatus {
}
