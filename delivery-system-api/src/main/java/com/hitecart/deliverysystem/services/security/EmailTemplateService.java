package com.hitecart.deliverysystem.services.security;

public interface EmailTemplateService {
    String render(
            String title,
            String message,
            String actionLabel,
            String actionUrl,
            String securityNotice
    );
}
