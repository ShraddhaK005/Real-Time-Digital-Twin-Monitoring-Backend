package engine.digital_twin_api.core;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HistoryRepository extends JpaRepository<HistoryEntity, Long> {

    List<HistoryEntity> findByTwinIdOrderByTimestampAsc(String twinId);
}
