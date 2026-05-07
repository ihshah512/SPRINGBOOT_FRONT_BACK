package mil.sentinel.sentinel_api.domain;

// ── JPA ───────────────────────────────────────────────────────
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

// ── Lombok ────────────────────────────────────────────────────
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// ── Java Standard Library ─────────────────────────────────────
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_log")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // What happened — "CREATE", "UPDATE_STATUS", "DELETE", "LOGIN", "LOGOUT"
    @Column(nullable = false)
    private String action;

    // Which table/resource was affected — "PERSONNEL", "MISSION", "ASSIGNMENT"
    @Column(name = "entity_type", nullable = false)
    private String entityType;

    // The ID of the record that was affected
    @Column(name = "entity_id")
    private Long entityId;

    // Username of whoever performed the action
    @Column(name = "performed_by", nullable = false)
    private String performedBy;

    // When it happened
    @Column(name = "timestamp", nullable = false, updatable = false)
    private LocalDateTime timestamp;

    // Optional: extra details about the action
    @Column(name = "details", columnDefinition = "TEXT")
    private String details;

    @PrePersist
    protected void onCreate() {
        if (timestamp == null) {
            timestamp = LocalDateTime.now();
        }
    }
}
