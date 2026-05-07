package mil.sentinel.sentinel_api.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
// FIXED: Added missing imports for User, Role, RoleRepository
import mil.sentinel.sentinel_api.domain.Role;
import mil.sentinel.sentinel_api.domain.User;
import mil.sentinel.sentinel_api.repository.RoleRepository;
import mil.sentinel.sentinel_api.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@Slf4j
public class DataInitializerService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;  // FIXED: RoleRepository now exists

    public DataInitializerService(UserRepository userRepository,
                                  PasswordEncoder passwordEncoder,
                                  RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
    }

    @PostConstruct
    public void initializeDefaultData() {
        log.info("Initializing SENTINEL default data...");

        createRoleIfNotExists("ROLE_ADMIN");
        createRoleIfNotExists("ROLE_OFFICER");
        createRoleIfNotExists("ROLE_ANALYST");
        createRoleIfNotExists("ROLE_VIEWER");

        if (!userRepository.existsByUsername("admin")) {
            Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                    .orElseThrow(() -> new RuntimeException("ROLE_ADMIN not found after creation"));
            User admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("Admin@Sentinel123"))
                .email("admin@sentinel.mil")
                .enabled(true)
                .roles(Set.of(adminRole))
                .build();
            userRepository.save(admin);
            log.info("Default admin user created");
        }
    }

    @PreDestroy
    public void cleanup() {
        log.info("DataInitializerService shutting down — cleanup complete");
    }

    // FIXED: This method was called but never defined in the original file
    private void createRoleIfNotExists(String roleName) {
        if (!roleRepository.existsByName(roleName)) {
            roleRepository.save(Role.builder().name(roleName).build());
            log.info("Created role: {}", roleName);
        }
    }
}
