package com.edifika.telemetry.infrastructure.persistence.timescale;

import com.edifika.telemetry.domain.model.valueobjects.Magnitude;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * Keeps the CHECK constraint on sensor_readings.magnitude in step with the {@link Magnitude} enum.
 * Hibernate creates that constraint with the enum values of the first run and ddl-auto=update never
 * widens it, so a new magnitude (e.g. LIGHT) would be rejected on insert in an existing database.
 */
@Slf4j
@Component
public class MagnitudeConstraintInitializer implements ApplicationRunner {

    private static final String CONSTRAINT = "sensor_readings_magnitude_check";

    private final JdbcTemplate jdbcTemplate;

    public MagnitudeConstraintInitializer(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(ApplicationArguments args) {
        String allowed = Arrays.stream(Magnitude.values())
                .map(magnitude -> "'" + magnitude.name() + "'")
                .collect(Collectors.joining(", "));
        try {
            jdbcTemplate.execute("ALTER TABLE sensor_readings DROP CONSTRAINT IF EXISTS " + CONSTRAINT);
            jdbcTemplate.execute("ALTER TABLE sensor_readings ADD CONSTRAINT " + CONSTRAINT
                    + " CHECK (magnitude IN (" + allowed + "))");
            log.info("sensor_readings.magnitude accepts: {}", allowed);
        } catch (Exception ex) {
            log.warn("Could not update {}: {}", CONSTRAINT, ex.getMessage());
        }
    }
}
