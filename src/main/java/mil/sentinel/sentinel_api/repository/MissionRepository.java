package mil.sentinel.sentinel_api.repository;

import mil.sentinel.sentinel_api.domain.Mission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MissionRepository extends JpaRepository<Mission, Long> {
    Optional<Mission> findByMissionCode(String missionCode);
    List<Mission> findByStatus(Mission.MissionStatus status);
    boolean existsByMissionCode(String missionCode);
}
