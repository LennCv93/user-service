package pe.tecsup.project.lms.user_service.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.tecsup.project.lms.user_service.infrastructure.persistence.entity.UserEntity;

public interface UserJpaRepository extends JpaRepository<UserEntity, Long>{}
