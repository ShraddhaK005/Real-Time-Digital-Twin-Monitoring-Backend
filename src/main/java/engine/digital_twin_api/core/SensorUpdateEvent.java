package engine.digital_twin_api.core;

import java.time.Instant;
import java.util.Map;

public record SensorUpdateEvent(
        TwinId twinId,
        Instant occurredAt,
        Map<String, Object> data
) implements TwinEvent {}
