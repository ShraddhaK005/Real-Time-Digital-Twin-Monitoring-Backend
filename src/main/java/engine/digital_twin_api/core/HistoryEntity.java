package engine.digital_twin_api.core;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "twin_history")
public class HistoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String twinId;
    private String keyName;
    private String value;
    private Instant timestamp;

    public HistoryEntity() {}

    public HistoryEntity(String twinId, String keyName, String value, Instant timestamp) {
        this.twinId = twinId;
        this.keyName = keyName;
        this.value = value;
        this.timestamp = timestamp;
    }

    // getters
    public String getTwinId() { return twinId; }
    public String getKeyName() { return keyName; }
    public String getValue() { return value; }
    public Instant getTimestamp() { return timestamp; }
}
