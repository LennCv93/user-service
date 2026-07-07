package pe.tecsup.project.lms.user_service.application.usecases;

import pe.tecsup.project.lms.user_service.domain.model.User;

public interface CreateUserUseCase {

    User execute(String email, String firstName, String lastName);
}
