package com.hitecart.deliverysystem.services.impl;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hitecart.deliverysystem.dao.DeliveryPointRepository;
import com.hitecart.deliverysystem.dto.deliverypoint.DeliveryPointRequest;
import com.hitecart.deliverysystem.exception.ErrorCodes;
import com.hitecart.deliverysystem.exception.InvalidOperationException;
import com.hitecart.deliverysystem.mapper.DeliveryPointMapper;
import com.hitecart.deliverysystem.model.Client;
import com.hitecart.deliverysystem.model.DeliveryPoint;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for delivery point management.
 * Verifies business rules and data consistency.
 */
@ExtendWith(MockitoExtension.class)
public class DeliveryPointServiceImplTest {


    @Mock
    private DeliveryPointRepository deliveryPointRepository;
    @Mock
    private DeliveryPointMapper deliveryPointMapper;



    private final DeliveryPointMapper mapper =
            Mappers.getMapper(DeliveryPointMapper.class);

    private final ObjectMapper objectMapper = new ObjectMapper();

    @InjectMocks
    private DeliveryPointServiceImpl deliveryPointService;

    /**
     * Verifies that updating a delivery point with a different
     * client identifier is rejected before mapping or saving.
     */
    @Test
     void shouldRejectUpdateWhenClientOwnershipChanges(){
        //Arrage
            Client owner = new Client();
            owner.setId(29);
        DeliveryPoint deliveryPoint = new DeliveryPoint();
        deliveryPoint.setId(1);
        deliveryPoint.setName("Galeries Lafayette Femme");
        deliveryPoint.setClient(owner);
        DeliveryPointRequest request = mock(DeliveryPointRequest.class);
        when(request.clientId()).thenReturn(30);
        when(deliveryPointRepository.findById(1))
                .thenReturn(Optional.of(deliveryPoint));
        //Act
        InvalidOperationException exception = assertThrows(
                InvalidOperationException.class,
                ()->deliveryPointService.updateDeliveryPointInfo(
                        1,request
                )
        );


        //Assert
        assertEquals(
                ErrorCodes.DELIVERY_POINT_NOT_VALID_OPERATION,
                exception.getErrorCodes()
        );
        verify(deliveryPointRepository, never()).save(any());
        verifyNoInteractions(deliveryPointMapper);




    }

    /**
     * Verifies that a delivery point can be explicitly disabled
     * without modifying its existing name or identifier.
     *
     * @throws JsonProcessingException if JSON parsing fails
     */
    @Test
    void shouldDisableDeliveryPointWhenEnabledIsExplicitlyFalse()
            throws JsonProcessingException {

        // Arrange
        DeliveryPoint deliveryPoint = new DeliveryPoint();
        deliveryPoint.setId(1);
        deliveryPoint.setName("Galeries Lafayette Femme");
        deliveryPoint.setEnabled(true);

        String json = """
            {
                "enabled": false
            }
            """;

        DeliveryPointRequest request =
                objectMapper.readValue(
                        json,
                        DeliveryPointRequest.class
                );

        // Act
        mapper.updateDeliveryPointFromRequest(
                request,
                deliveryPoint
        );

        // Assert
        assertFalse(deliveryPoint.isEnabled());
        assertEquals("Galeries Lafayette Femme", deliveryPoint.getName());
        assertEquals(1, deliveryPoint.getId());
    }

}
