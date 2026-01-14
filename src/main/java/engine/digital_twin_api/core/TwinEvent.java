package engine.digital_twin_api.core;

import java.io.Serializable;
import java.time.Instant;

public interface TwinEvent extends Serializable {
    TwinId twinId();
    Instant occurredAt();
}
