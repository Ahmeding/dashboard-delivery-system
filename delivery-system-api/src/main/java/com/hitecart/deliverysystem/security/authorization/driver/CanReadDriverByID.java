package com.hitecart.deliverysystem.security.authorization.driver;

import org.springframework.security.access.prepost.PreAuthorize;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@PreAuthorize("""
    hasAnyRole('ADMIN', 'MANAGER') or
    (hasRole('DRIVER') and #id == authentication.principal.id)
    """)
public @interface CanReadDriverByID {
}
