package pe.tecsup.project.lms.user_service.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    public Long id;
    public String email;
    public String firstName;
    public String lastName;
    public LocalDateTime createdAt;
    public LocalDateTime updatedAt;

    public static User create(String email, String firstName, String lastName) {
        if (email == null || email.isBlank()) throw new IllegalArgumentException("email is required");

        if (firstName == null || firstName.isBlank()) throw new IllegalArgumentException("first name name is required");

        if (lastName == null || lastName.isBlank()) throw new IllegalArgumentException("last name is required");

        User user = new User();
        user.email = email;
        user.firstName = firstName;
        user.lastName = lastName;
        user.createdAt = LocalDateTime.now();
        user.updatedAt = LocalDateTime.now();

        return user;
    }
}
