package mil.sentinel.sentinel_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreatePersonnelRequest {

    @NotBlank(message = "Service number is required")
    @Size(min = 5, max = 20, message = "Service number must be 5-20 characters")
    private String serviceNumber;

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @NotBlank(message = "Rank is required")
    private String rank;

    @NotBlank(message = "Branch is required")
    private String branch;

    @NotBlank(message = "Clearance level is required")
    private String clearanceLevel;

    @NotNull(message = "Date enlisted is required")
    private LocalDate dateEnlisted;
}
