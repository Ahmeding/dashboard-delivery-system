package com.hitecart.deliverysystem.services.impl;

import com.hitecart.deliverysystem.exception.InvalidOperationException;
import com.hitecart.deliverysystem.model.Driver;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

// Ajoute le même import de InvalidOperationException que dans MissionAssignmentServiceImpl.

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MissionAssignmentDriverStatusTest {

    @Mock
    private Driver driver;

    @InjectMocks
    private MissionAssignmentServiceImpl service;

    @Test
    void refuseUnChauffeurBloqueMemeSiSonCompteEstActive() {
        when(driver.isAccountLocked()).thenReturn(true);
        // Avec ||, Java ne lit pas isEnabled() si le compte est déjà bloqué.
        // lenient permet aussi de tester la régression si && est réintroduit.
        org.mockito.Mockito.lenient().when(driver.isEnabled()).thenReturn(true);

        assertThrows(
                InvalidOperationException.class,
                () -> service.checkDriverAccountStatus(driver)
        );
    }

    @Test
    void refuseUnChauffeurDesactiveMemeSiSonCompteEstDebloque() {
        when(driver.isAccountLocked()).thenReturn(false);
        when(driver.isEnabled()).thenReturn(false);

        assertThrows(
                InvalidOperationException.class,
                () -> service.checkDriverAccountStatus(driver)
        );
    }

    @Test
    void accepteUnChauffeurActiveEtDebloque() {
        when(driver.isAccountLocked()).thenReturn(false);
        when(driver.isEnabled()).thenReturn(true);

        assertDoesNotThrow(() -> service.checkDriverAccountStatus(driver));
    }
}
