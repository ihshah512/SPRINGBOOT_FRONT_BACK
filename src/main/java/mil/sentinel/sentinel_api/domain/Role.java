package mil.sentinel.sentinel_api.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "roles")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;   // "ROLE_ADMIN", "ROLE_OFFICER", "ROLE_ANALYST", "ROLE_VIEWER"
}
