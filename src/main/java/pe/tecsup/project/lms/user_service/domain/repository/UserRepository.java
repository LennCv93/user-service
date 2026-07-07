package pe.tecsup.project.lms.user_service.domain.repository;

import pe.tecsup.project.lms.user_service.domain.model.User;

public interface UserRepository {

    User save(User user);

    User findById(Long id);
}
