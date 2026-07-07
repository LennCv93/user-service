package pe.tecsup.project.lms.user_service.infrastructure.web.dto.response;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
@Builder
public class UserResponse {
    public Long id;
    public String email;
    public String firstName;
    public String lastName;
    public LocalDateTime createdAt;
    public LocalDateTime updatedAt;
}
