package pe.tecsup.project.lms.user_service.infrastructure.persistence.adapter;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.tecsup.project.lms.user_service.domain.model.User;
import pe.tecsup.project.lms.user_service.domain.repository.UserRepository;
import pe.tecsup.project.lms.user_service.infrastructure.persistence.entity.UserEntity;
import pe.tecsup.project.lms.user_service.infrastructure.persistence.mapper.UserMapper;
import pe.tecsup.project.lms.user_service.infrastructure.persistence.repository.UserJpaRepository;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepository {

    public final UserJpaRepository userJpaRepository;

    @Override
    public User save(User user) {
        UserEntity entity = userJpaRepository.save(UserMapper.toEntity(user));

        return UserMapper.toDomain(entity);
    }

    @Override
    public User findById(Long id) {
        Optional<UserEntity> entity = userJpaRepository.findById(id);

        if (entity.isEmpty()) throw new IllegalArgumentException("User " + id + "not found");

        return UserMapper.toDomain(entity.get());
    }
}
