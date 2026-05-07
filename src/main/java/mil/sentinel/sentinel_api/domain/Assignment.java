package mil.sentinel.sentinel_api.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "assignments")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ← Many assignments can point to ONE personnel
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "personnel_id", nullable = false)  // ← FK column name in DB
    private Personnel personnel;

    // ← Many assignments can point to ONE mission
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mission_id", nullable = false)
    private Mission mission;

    @Column(name = "assigned_role")
    private String assignedRole;       // "Team Lead", "Analyst", "Support"

    @Enumerated(EnumType.STRING)
    private AssignmentStatus status;

    @Column(name = "assigned_date")
    private LocalDate assignedDate;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    public enum AssignmentStatus {
        ACTIVE, COMPLETED, WITHDRAWN
    }
}
