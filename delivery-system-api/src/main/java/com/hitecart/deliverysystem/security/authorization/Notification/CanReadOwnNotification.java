package com.hitecart.deliverysystem.security.authorization.Notification;

import org.springframework.security.access.prepost.PreAuthorize;

import java.lang.annotation.*;

@Target({ElementType.METHOD,ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@PreAuthorize("isAuthenticated() and #p0 == authentication.principal.id")
public @interface CanReadOwnNotification {
}
