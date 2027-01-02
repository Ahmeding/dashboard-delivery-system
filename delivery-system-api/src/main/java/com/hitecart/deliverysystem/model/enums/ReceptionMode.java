package com.hitecart.deliverysystem.model.enums;

/**
 * Defines how goods are received at a delivery point.
 * Determines how delivery confirmations are organized.
 */
public enum ReceptionMode {

    /**
     * Each brand requires a separate recipient
     * and delivery confirmation.
     */
    BY_BRAND,

    /**
     * A single recipient receives goods
     * on behalf of multiple brands.
     */
    GROUPED
}
