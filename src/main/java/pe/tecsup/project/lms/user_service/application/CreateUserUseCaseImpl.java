package pe.tecsup.project.lms.user_service.application;

import lombok.RequiredArgsConstructor;
import pe.tecsup.project.lms.user_service.application.usecases.CreateUserUseCase;
import pe.tecsup.project.lms.user_service.domain.model.User;
import pe.tecsup.project.lms.user_service.domain.repository.UserRepository;

@RequiredArgsConstructor
public class CreateUserUseCaseImpl implements CreateUserUseCase {

    public final UserRepository userRepository;

    @Override
    public User execute(String email, String firstName, String lastName) {
        User user = User.create(email, firstName, lastName);

        return userRepository.save(user);
    }
}
