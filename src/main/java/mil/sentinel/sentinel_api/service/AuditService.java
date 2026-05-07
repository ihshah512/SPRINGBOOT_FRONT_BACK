package mil.sentinel.sentinel_api.service;

// ── Spring Framework ──────────────────────────────────────────
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// ── Lombok ────────────────────────────────────────────────────
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

// ── Your Domain ───────────────────────────────────────────────
import mil.sentinel.sentinel_api.domain.AuditLog;

// ── Your Repository ───────────────────────────────────────────
import mil.sentinel.sentinel_api.repository.AuditLogRepository;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    @Async
    @Transactional
    public void log(String action, String entityType, Long entityId, String performedBy) {
        AuditLog entry = AuditLog.builder()
            .action(action)
            .entityType(entityType)
            .entityId(entityId)
            .performedBy(performedBy)
            .build();

        auditLogRepository.save(entry);
        log.info("AUDIT | {} | {} | ID:{} | BY:{}", action, entityType, entityId, performedBy);
    }
}
