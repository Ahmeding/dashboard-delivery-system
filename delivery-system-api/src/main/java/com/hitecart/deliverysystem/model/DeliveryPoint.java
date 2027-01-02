package com.hitecart.deliverysystem.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hitecart.deliverysystem.model.enums.DeliveryPointType;
import com.hitecart.deliverysystem.model.enums.ReceptionMode;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@Entity
@Table(name = "delivery_point")
public class DeliveryPoint extends AbstractEntity {

    @Column(name = "reference")
    private String reference;
    @Column(name = "name")
    private String name;
    @Column(name = "address")
    @Embedded
    private Address address;
    @Embedded
    @Column(name = "contact")
    private DeliveryPointContact contact;
    @Column(name = "schedule")
    private LocalTime schedule;
    @Embedded
    private RecurrencePattern recurrencePattern;

    @Column(name = "type")
    @Enumerated(EnumType.STRING)
    private DeliveryPointType deliveryPointType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "delivery_destination_id")
    private DeliveryDestination deliveryDestination;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;
    private boolean enabled;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "delivery_point_category_id")
    private DeliveryPointCategory deliveryPointCategory;

    /**
     * Defines how goods are received at this delivery point.
     * May be undefined for existing delivery points.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "reception_mode", length = 30)
    private ReceptionMode receptionMode;
    /**
     * Brands authorized for delivery at this location.
     * All associated brands must belong to the same client
     * as the delivery point.
     */
    @Builder.Default
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "delivery_point_brand",
            joinColumns = @JoinColumn(
                    name = "delivery_point_id"
            ),
            inverseJoinColumns = @JoinColumn(
                    name = "brand_id"
            ),
            uniqueConstraints = @UniqueConstraint(
                    name = "uk_delivery_point_brand",
                    columnNames = {
                            "delivery_point_id",
                            "brand_id"
                    }
            )
    )
    private Set<Brand> brandSet =  new HashSet<>();
    @PrePersist
    private void generateReference() {
        if (this.reference == null || this.reference.isEmpty()) {
            this.reference = "DP-" + UUID.randomUUID().toString().substring(0, 8);
        }
    }
}
