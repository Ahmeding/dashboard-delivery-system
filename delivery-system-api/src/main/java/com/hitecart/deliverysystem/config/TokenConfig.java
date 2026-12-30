package com.hitecart.deliverysystem.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.security.SecureRandom;
import java.time.Clock;

/**
 * Provides shared dependencies for account token management.
 */
@Configuration(proxyBeanMethods = false)
@EnableConfigurationProperties(TokenProperties.class)
public class TokenConfig {

    /**
     * Provides a UTC clock for consistent time calculations.
     */
    @Bean
    public Clock clock() {
        return Clock.systemUTC();
    }

    /**
     * Provides a cryptographically secure random number generator.
     */
    @Bean
    public SecureRandom secureRandom() {
        return new SecureRandom();
    }
}
