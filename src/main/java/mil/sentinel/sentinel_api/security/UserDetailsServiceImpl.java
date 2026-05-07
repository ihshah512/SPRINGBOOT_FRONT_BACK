package mil.sentinel.sentinel_api.security;

// ── Spring Security ───────────────────────────────────────────
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

// ── Spring Framework ──────────────────────────────────────────
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// ── Lombok ────────────────────────────────────────────────────
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

// ── Your Domain ───────────────────────────────────────────────
import mil.sentinel.sentinel_api.domain.Role;
import mil.sentinel.sentinel_api.domain.User;

// ── Your Repository ───────────────────────────────────────────
import mil.sentinel.sentinel_api.repository.UserRepository;

// ── Java Standard Library ─────────────────────────────────────
import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
    // ↑ Spring Security calls loadUserByUsername() automatically
    //   whenever it needs to verify a user during authentication

    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        log.debug("Loading user by username: {}", username);

        // Find user in DB — throw if not found
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> {
                log.error("User not found with username: {}", username);
                return new UsernameNotFoundException("User not found: " + username);
            });

        // Build and return Spring Security's UserDetails object
        return org.springframework.security.core.userdetails.User
            .builder()
            .username(user.getUsername())
            .password(user.getPassword())         // ← Already BCrypt hashed in DB
            .authorities(mapRolesToAuthorities(user.getRoles()))
            .accountExpired(false)
            .accountLocked(!user.isEnabled())
            .credentialsExpired(false)
            .disabled(!user.isEnabled())
            .build();
    }

    // Converts your Role entities → Spring Security GrantedAuthority objects
    private Collection<? extends GrantedAuthority> mapRolesToAuthorities(Set<Role> roles) {
        return roles.stream()
            .map(role -> new SimpleGrantedAuthority(role.getName()))
            // ↑ role.getName() returns "ROLE_ADMIN", "ROLE_OFFICER" etc.
            // Spring Security reads these when @PreAuthorize checks run
            .collect(Collectors.toSet());
    }
}
