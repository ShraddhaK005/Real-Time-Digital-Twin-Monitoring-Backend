package engine.digital_twin_api.core;

import java.time.Instant;
import java.util.Map;

public record TwinState(
        TwinId twinId,
        TwinLifecycleState lifecycle,
        Map<String, Object> attributes,
        Instant lastUpdated,
        long version
) {}
