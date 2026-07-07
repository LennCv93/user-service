package pe.tecsup.project.lms.user_service.application.usecases;

import pe.tecsup.project.lms.user_service.domain.model.User;

public interface FindUserByIdUseCase {

    User execute(Long id);
}
