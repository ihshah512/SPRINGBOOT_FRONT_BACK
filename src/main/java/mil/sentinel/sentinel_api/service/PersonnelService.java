package mil.sentinel.sentinel_api.service;

// ── Spring Framework ──────────────────────────────────────────
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// ── Lombok ────────────────────────────────────────────────────
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

// ── Your Domain (Entity) ──────────────────────────────────────
import mil.sentinel.sentinel_api.domain.Personnel;

// ── Your Repositories ─────────────────────────────────────────
import mil.sentinel.sentinel_api.repository.PersonnelRepository;

// ── Your DTOs ─────────────────────────────────────────────────
import mil.sentinel.sentinel_api.dto.request.CreatePersonnelRequest;
import mil.sentinel.sentinel_api.dto.response.PersonnelResponse;

// ── Your Exceptions ───────────────────────────────────────────
import mil.sentinel.sentinel_api.exception.ResourceNotFoundException;

// ── Java Standard Library ─────────────────────────────────────
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class PersonnelService {

    private final PersonnelRepository personnelRepository;
    private final AuditService auditService;

    @Transactional
    public PersonnelResponse createPersonnel(CreatePersonnelRequest request, String createdByUsername) {
        log.info("Creating personnel with service number: {}", request.getServiceNumber());

        if (personnelRepository.existsByServiceNumber(request.getServiceNumber())) {
            throw new IllegalArgumentException(
                "Service number already exists: " + request.getServiceNumber()
            );
        }

        Personnel personnel = Personnel.builder()
            .serviceNumber(request.getServiceNumber())
            .firstName(request.getFirstName())
            .lastName(request.getLastName())
            .rank(Personnel.Rank.valueOf(request.getRank()))
            .branch(Personnel.Branch.valueOf(request.getBranch()))
            .status(Personnel.PersonnelStatus.ACTIVE)
            .clearanceLevel(Personnel.ClearanceLevel.valueOf(request.getClearanceLevel()))
            .dateEnlisted(request.getDateEnlisted())
            .build();

        Personnel saved = personnelRepository.save(personnel);
        auditService.log("CREATE", "PERSONNEL", saved.getId(), createdByUsername);

        log.info("Personnel created successfully with ID: {}", saved.getId());
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public PersonnelResponse getPersonnelById(Long id) {
        Personnel personnel = personnelRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Personnel not found with id: " + id));
        return mapToResponse(personnel);
    }

    @Transactional(readOnly = true)
    public List<PersonnelResponse> getAllPersonnel() {
        return personnelRepository.findAll()
            .stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public PersonnelResponse updatePersonnelStatus(Long id, String status, String updatedByUsername) {
        Personnel personnel = personnelRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Personnel not found with id: " + id));

        Personnel.PersonnelStatus newStatus = Personnel.PersonnelStatus.valueOf(status);
        personnel.setStatus(newStatus);

        Personnel updated = personnelRepository.save(personnel);
        auditService.log("UPDATE_STATUS", "PERSONNEL", id, updatedByUsername);

        return mapToResponse(updated);
    }

    private PersonnelResponse mapToResponse(Personnel p) {
        return PersonnelResponse.builder()
            .id(p.getId())
            .serviceNumber(p.getServiceNumber())
            .firstName(p.getFirstName())
            .lastName(p.getLastName())
            .rank(p.getRank().name())
            .branch(p.getBranch().name())
            .status(p.getStatus().name())
            .clearanceLevel(p.getClearanceLevel().name())
            .build();
    }
}
