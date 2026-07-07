package pe.tecsup.project.lms.user_service.infrastructure.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.tecsup.project.lms.user_service.application.usecases.CreateUserUseCase;
import pe.tecsup.project.lms.user_service.application.usecases.FindUserByIdUseCase;
import pe.tecsup.project.lms.user_service.domain.model.User;
import pe.tecsup.project.lms.user_service.infrastructure.web.dto.request.UserRequest;
import pe.tecsup.project.lms.user_service.infrastructure.web.dto.response.UserResponse;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    public final CreateUserUseCase createUserUseCase;
    public final FindUserByIdUseCase findUserByIdUseCase;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest request) {

        User user = createUserUseCase.execute(
                request.email,
                request.firstName,
                request.lastName);

        return ResponseEntity.ok(
                UserResponse.builder()
                        .id(user.id)
                        .email(user.email)
                        .firstName(user.firstName)
                        .lastName(user.lastName)
                        .createdAt(user.createdAt)
                        .updatedAt(user.updatedAt).build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> findUser(@PathVariable Long id) {
        User user = findUserByIdUseCase.execute(id);

        return ResponseEntity.ok(
                UserResponse.builder()
                        .id(user.id)
                        .email(user.email)
                        .firstName(user.firstName)
                        .lastName(user.lastName)
                        .createdAt(user.createdAt)
                        .updatedAt(user.updatedAt).build()
        );
    }
}
