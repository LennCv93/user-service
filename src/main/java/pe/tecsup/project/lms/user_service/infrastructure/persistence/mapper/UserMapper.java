package pe.tecsup.project.lms.user_service.infrastructure.persistence.mapper;

import pe.tecsup.project.lms.user_service.domain.model.User;
import pe.tecsup.project.lms.user_service.infrastructure.persistence.entity.UserEntity;

public class UserMapper {

    public static UserEntity toEntity(User user) {
        return UserEntity.builder()
                .email(user.email)
                .firstName(user.firstName)
                .lastName(user.lastName)
                .createdAt(user.createdAt)
                .updatedAt(user.updatedAt)
                .build();
    }

    public static User toDomain(UserEntity entity) {
        return User.builder()
                .id(entity.id)
                .email(entity.email)
                .firstName(entity.firstName)
                .lastName(entity.lastName)
                .createdAt(entity.createdAt)
                .updatedAt(entity.updatedAt)
                .build();
    }
}
