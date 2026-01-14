package engine.digital_twin_api.api;

import engine.digital_twin_api.core.*;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/twin")
public class TwinController {

    private final TwinEngine engine;

    public TwinController(TwinEngine engine) {
        this.engine = engine;
    }

    // 1️⃣ Create a new twin (POST)
    @PostMapping
    public String createTwin(@RequestBody Map<String, String> body) {

        TwinId twinId = new TwinId(
                UUID.randomUUID(),
                body.get("type"),
                body.get("location")
        );

        engine.registerTwin(twinId);
        return twinId.id().toString();
    }

    // 2️⃣ Send sensor data (POST)
    @PostMapping("/{id}/event")
    public String sendEvent(@PathVariable UUID id,
                            @RequestBody Map<String, Object> data) {

        TwinId twinId = engine.getTwinById(id);

        engine.processEvent(new SensorUpdateEvent(
                twinId,
                Instant.now(),
                data
        ));

        return "Event received";
    }

    // 3️⃣ Get live twin state (GET)
    @GetMapping("/{id}")
    public TwinState getState(@PathVariable UUID id) {
        return engine.getLiveStateById(id);
    }

    // 4️⃣ Get twin history (GET)
    @GetMapping("/{id}/history")
    public Object getHistory(@PathVariable UUID id) {
        return engine.getHistory(id);
    }
}
