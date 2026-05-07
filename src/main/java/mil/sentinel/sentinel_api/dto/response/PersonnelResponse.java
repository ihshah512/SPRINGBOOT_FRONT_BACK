package mil.sentinel.sentinel_api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonnelResponse {

    private Long id;
    private String serviceNumber;
    private String firstName;
    private String lastName;
    private String rank;
    private String branch;
    private String status;
    private String clearanceLevel;
}
