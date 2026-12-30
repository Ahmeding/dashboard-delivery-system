package com.hitecart.deliverysystem.services.impl;

import com.hitecart.deliverysystem.exception.InvalidOperationException;
import com.hitecart.deliverysystem.model.Driver;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Unit tests for driver operational status validation
 * during mission assignment.
 *
 * <p>Mission assignment eligibility must be independent
 * of the driver's authentication status.</p>
 */
@ExtendWith(MockitoExtension.class)
class MissionAssignmentDriverStatusTest {

    @Mock
    private Driver driver;

    @InjectMocks
    private MissionAssignmentServiceImpl service;

    @Test
    @DisplayName("Should reject a non-operational driver")
    void shouldRejectNonOperationalDriver() {
        // Given
        when(driver.isOperationalActive()).thenReturn(false);

        // When & Then
        assertThrows(
                InvalidOperationException.class,
                () -> service.checkDriverOperationalStatus(driver)
        );
    }

    @Test
    @DisplayName("Should accept an operational driver")
    void shouldAcceptOperationalDriver() {
        // Given
        when(driver.isOperationalActive()).thenReturn(true);

        // When & Then
        assertDoesNotThrow(
                () -> service.checkDriverOperationalStatus(driver)
        );
    }

    @Test
    @DisplayName("Should ignore authentication status during operational validation")
    void shouldIgnoreAuthenticationStatus() {
        // Given
        when(driver.isOperationalActive()).thenReturn(true);

        // When
        service.checkDriverOperationalStatus(driver);

        // Then
        verify(driver, never()).isEnabled();
        verify(driver, never()).isAccountLocked();
    }
}
