package com.edifika.telemetry.domain.model.valueobjects;

public enum Magnitude {
    TEMPERATURE,
    HUMIDITY,
    /** Presence lights state change: 1 = switched on, 0 = switched off (one reading per change). */
    LIGHT
}
