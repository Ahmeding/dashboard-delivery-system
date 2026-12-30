package com.hitecart.deliverysystem.services.impl.security;

import com.hitecart.deliverysystem.services.security.EmailTemplateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.time.Year;
import java.util.Locale;
import java.util.Map;

/**
 * Renders account access email templates.
 */
@Service
@RequiredArgsConstructor
public class EmailTemplateServiceImpl implements EmailTemplateService {

    private final SpringTemplateEngine engine;

    public String render(
            String title,
            String message,
            String actionLabel,
            String actionUrl,
            String securityNotice
    ) {

        Context context = new Context(Locale.ENGLISH, Map.of(
                "title", title,
                "message", message,
                "actionLabel", actionLabel,
                "actionUrl", actionUrl,
                "securityNotice", securityNotice,
                "year", Year.now().getValue()
        ));

        return engine.process("email/account-access", context);
    }
}
