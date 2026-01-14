package engine.digital_twin_api.core;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TwinEngine {

    private final Map<TwinId, TwinState> liveStates = new ConcurrentHashMap<>();
    private final Map<TwinId, EventStore> eventStores = new ConcurrentHashMap<>();
    private final TwinStateReducer reducer = new TwinStateReducer();
    private final HistoryRepository historyRepository;

    public TwinEngine(HistoryRepository historyRepository) {
        this.historyRepository = historyRepository;
    }

    // Register a new twin
    public void registerTwin(TwinId twinId) {

        TwinState initial = new TwinState(
                twinId,
                TwinLifecycleState.RUNNING,
                new ConcurrentHashMap<>(),
                Instant.now(),
                0
        );

        liveStates.put(twinId, initial);
        eventStores.put(twinId, new EventStore(twinId.id() + ".events"));
    }

    // Process incoming sensor event
    public void processEvent(TwinEvent event) {

        TwinId id = event.twinId();

        if (!liveStates.containsKey(id)) {
            throw new TwinNotFoundException("Twin not found");
        }

        // Save event (file-based)
        eventStores.get(id).append(event);

        // Update live state
        TwinState updated = reducer.apply(liveStates.get(id), event);
        liveStates.put(id, updated);

        // Save history to database
        if (event instanceof SensorUpdateEvent e) {
            e.data().forEach((key, value) -> {
                historyRepository.save(
                        new HistoryEntity(
                                id.id().toString(),
                                key,
                                value.toString(),
                                Instant.now()
                        )
                );
            });
        }
    }

    // Get current live state
    public TwinState getLiveStateById(UUID id) {
        return liveStates.keySet().stream()
                .filter(t -> t.id().equals(id))
                .map(liveStates::get)
                .findFirst()
                .orElseThrow(() -> new TwinNotFoundException("Twin not found"));
    }

    // Resolve TwinId from UUID
    public TwinId getTwinById(UUID id) {
        return liveStates.keySet().stream()
                .filter(t -> t.id().equals(id))
                .findFirst()
                .orElseThrow(() -> new TwinNotFoundException("Twin not found"));
    }

    // Get history from database
    public Object getHistory(UUID id) {
        return historyRepository.findByTwinIdOrderByTimestampAsc(id.toString());
    }
}
