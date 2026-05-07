package mil.sentinel.sentinel_api.repository;

// ── Spring Data ───────────────────────────────────────────────
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// ── Your Domain ───────────────────────────────────────────────
import mil.sentinel.sentinel_api.domain.User;

// ── Java Standard Library ─────────────────────────────────────
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by username — used by UserDetailsServiceImpl during login
    Optional<User> findByUsername(String username);

    // Check if username already taken — used by DataInitializerService
    boolean existsByUsername(String username);

    // Check if email already taken — used during registration
    boolean existsByEmail(String email);
}
