package mil.sentinel.sentinel_api.repository;

import mil.sentinel.sentinel_api.domain.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    // Find all audit entries for a specific record
    List<AuditLog> findByEntityTypeAndEntityId(String entityType, Long entityId);

    // Find all actions performed by a specific user
    List<AuditLog> findByPerformedBy(String performedBy);

    // Find all entries for a specific action type
    List<AuditLog> findByAction(String action);
}
