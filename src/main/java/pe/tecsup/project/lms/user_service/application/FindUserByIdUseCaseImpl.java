package pe.tecsup.project.lms.user_service.application;

import lombok.RequiredArgsConstructor;
import pe.tecsup.project.lms.user_service.application.usecases.FindUserByIdUseCase;
import pe.tecsup.project.lms.user_service.domain.model.User;
import pe.tecsup.project.lms.user_service.domain.repository.UserRepository;

@RequiredArgsConstructor
public class FindUserByIdUseCaseImpl implements FindUserByIdUseCase {

    private final UserRepository userRepository;

    @Override
    public User execute(Long id) {
        return userRepository.findById(id);
    }
}
