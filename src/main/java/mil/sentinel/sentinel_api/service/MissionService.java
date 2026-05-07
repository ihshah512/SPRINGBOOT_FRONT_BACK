package mil.sentinel.sentinel_api.service;

import lombok.RequiredArgsConstructor;
import mil.sentinel.sentinel_api.repository.MissionRepository;
import mil.sentinel.sentinel_api.repository.PersonnelRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MissionService {
    // FIXED: MissionRepository is now in mil.sentinel.sentinel_api.repository,
    // not in the service package. Import updated accordingly.
    private final MissionRepository missionRepository;
    private final PersonnelRepository personnelRepository;
}
