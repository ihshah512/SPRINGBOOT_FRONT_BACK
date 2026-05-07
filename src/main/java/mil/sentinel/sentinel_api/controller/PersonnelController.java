package mil.sentinel.sentinel_api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mil.sentinel.sentinel_api.dto.request.CreatePersonnelRequest;
import mil.sentinel.sentinel_api.dto.response.PersonnelResponse;
import mil.sentinel.sentinel_api.service.PersonnelService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/personnel")
@RequiredArgsConstructor
public class PersonnelController {

    private final PersonnelService personnelService;

    // GET /api/v1/personnel — any authenticated role can view
    @GetMapping
    public ResponseEntity<List<PersonnelResponse>> getAll() {
        return ResponseEntity.ok(personnelService.getAllPersonnel());
    }

    // GET /api/v1/personnel/{id}
    @GetMapping("/{id}")
    public ResponseEntity<PersonnelResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(personnelService.getPersonnelById(id));
    }

    // POST /api/v1/personnel — only ADMIN or OFFICER can create
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'OFFICER')")
    public ResponseEntity<PersonnelResponse> create(
        @Valid @RequestBody CreatePersonnelRequest request,
        @AuthenticationPrincipal UserDetails userDetails
    ) {
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(personnelService.createPersonnel(request, userDetails.getUsername()));
    }

    // PATCH /api/v1/personnel/{id}/status?status=DEPLOYED
    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'OFFICER')")
    public ResponseEntity<PersonnelResponse> updateStatus(
        @PathVariable Long id,
        @RequestParam String status,
        @AuthenticationPrincipal UserDetails userDetails
    ) {
        return ResponseEntity.ok(
            personnelService.updatePersonnelStatus(id, status, userDetails.getUsername())
        );
    }
}
