package engine.digital_twin_api.core;

import java.time.Instant;
import java.util.*;

public class TwinHistoryStore {

    private final Map<TwinId, List<HistoryPoint>> history = new HashMap<>();

    public void add(TwinId id, Map<String, Object> data) {
        history.computeIfAbsent(id, k -> new ArrayList<>())
               .add(new HistoryPoint(Instant.now(), data));
    }

    public List<HistoryPoint> get(TwinId id) {
        return history.getOrDefault(id, List.of());
    }

    public record HistoryPoint(Instant time, Map<String, Object> data) {}
}
