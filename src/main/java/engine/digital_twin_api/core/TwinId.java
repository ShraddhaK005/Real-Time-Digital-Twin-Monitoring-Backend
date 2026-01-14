package engine.digital_twin_api.core;

import java.io.Serializable;
import java.util.UUID;

public record TwinId(
        UUID id,
        String type,
        String location
) implements Serializable {}
