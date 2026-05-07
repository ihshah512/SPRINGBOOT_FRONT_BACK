package mil.sentinel.sentinel_api.domain;

import jakarta.persistence.*;         // JPA annotations
import lombok.*;                       // Removes boilerplate
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity                               // ← Tells Hibernate: "This class = a database table"
@Table(name = "personnel")            // ← Explicit table name
@Data                                 // ← Lombok: auto-generates getters, setters, toString, equals
@Builder                              // ← Lombok: lets you use builder pattern
@NoArgsConstructor                    // ← Lombok: required by JPA (no-arg constructor)
@AllArgsConstructor                   // ← Lombok: constructor with all fields
public class Personnel {

    @Id                               // ← This field is the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ← DB auto-increments the ID
    private Long id;

    @Column(name = "service_number", unique = true, nullable = false, length = 20)
    private String serviceNumber;     // e.g., "US-123456789"

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Enumerated(EnumType.STRING)      // ← Stores enum as String in DB (not a number)
    @Column(nullable = false)
    private Rank rank;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Branch branch;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PersonnelStatus status;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "date_enlisted")
    private LocalDate dateEnlisted;

    @Column(name = "security_clearance_level")
    @Enumerated(EnumType.STRING)
    private ClearanceLevel clearanceLevel;

    @Column(name = "created_at", updatable = false)  // ← Can't be updated once set
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // ← JPA lifecycle hooks: Spring calls these automatically
    @PrePersist   // Runs before INSERT
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate    // Runs before UPDATE
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // Enums defined INSIDE the class (inner enums)
    public enum Rank {
        E1, E2, E3, E4, E5, E6, E7, E8, E9,
        O1, O2, O3, O4, O5, O6, O7, O8, O9, O10
    }

    public enum Branch {
        ARMY, NAVY, AIR_FORCE, MARINES, COAST_GUARD, SPACE_FORCE
    }

    public enum PersonnelStatus {
        ACTIVE, DEPLOYED, ON_LEAVE, DISCHARGED, RETIRED
    }

    public enum ClearanceLevel {
        UNCLASSIFIED, CONFIDENTIAL, SECRET, TOP_SECRET, TS_SCI
    }
}
