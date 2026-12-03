package com.hitecart.deliverysystem.security.authorization.Quote;


import org.springframework.security.access.prepost.PreAuthorize;

import java.lang.annotation.*;

@Target({ElementType.METHOD,ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@PreAuthorize("hasAuthority('MANAGER')")
public @interface CanCreateQuote {
}
