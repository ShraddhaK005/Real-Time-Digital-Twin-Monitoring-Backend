package engine.digital_twin_api.core;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

public class TwinStateReducer {

    public TwinState apply(TwinState current, TwinEvent event) {

        if (event instanceof SensorUpdateEvent e) {
            Map<String, Object> updated = new HashMap<>(current.attributes());
            updated.putAll(e.data());

            return new TwinState(
                    current.twinId(),
                    current.lifecycle(),
                    updated,
                    Instant.now(),
                    current.version() + 1
            );
        }

        throw new IllegalArgumentException("Unknown event");
    }
}
