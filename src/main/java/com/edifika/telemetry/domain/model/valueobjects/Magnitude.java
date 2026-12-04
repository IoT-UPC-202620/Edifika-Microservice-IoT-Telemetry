package com.edifika.telemetry.domain.model.valueobjects;

public enum Magnitude {
    TEMPERATURE,
    HUMIDITY,
    /** Presence lights state change: 1 = switched on, 0 = switched off (one reading per change). */
    LIGHT,
    /** Soil moisture of an irrigation zone, in %. */
    SOIL_MOISTURE,
    /** Sprinkler (valve) state change: 1 = watering, 0 = stopped (one reading per change). */
    SPRINKLER
}
