package com.hitecart.deliverysystem.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

/**
 * Represents a brand managed by a single logistics client.
 * A brand may be delivered to multiple delivery points
 * belonging to the same client.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Entity
@Table(
        name = "brand",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_brand_client_name",
                        columnNames = {"client_id", "name"}
                )
        }
)
public class Brand extends AbstractEntity {

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description", length = 500)
    private String description;

    @Builder.Default
    @Column(name = "enabled", nullable = false)
    private boolean enabled = true;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "client_id",
            nullable = false,
            updatable = false
    )
    private Client client;
}
