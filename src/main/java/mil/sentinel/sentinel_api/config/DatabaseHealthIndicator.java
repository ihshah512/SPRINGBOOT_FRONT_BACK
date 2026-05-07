package mil.sentinel.sentinel_api.config;

import mil.sentinel.sentinel_api.repository.PersonnelRepository;
// FIXED: org.springframework.boot.health.contributor does NOT exist in Spring Boot 3.x.
// The correct actuator health package is org.springframework.boot.actuate.health
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component("sentinelDatabase")
public class DatabaseHealthIndicator implements HealthIndicator {

    private final PersonnelRepository personnelRepository;

    public DatabaseHealthIndicator(PersonnelRepository personnelRepository) {
        this.personnelRepository = personnelRepository;
    }

    @Override
    public Health health() {
        try {
            long count = personnelRepository.count();
            return Health.up()
                .withDetail("status", "OPERATIONAL")
                .withDetail("personnelRecords", count)
                .withDetail("timestamp", LocalDateTime.now())
                .build();
        } catch (Exception e) {
            return Health.down()
                .withDetail("status", "DATABASE UNREACHABLE")
                .withDetail("error", e.getMessage())
                .build();
        }
    }
}
