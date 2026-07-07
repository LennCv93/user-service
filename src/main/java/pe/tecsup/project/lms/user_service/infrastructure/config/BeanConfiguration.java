package pe.tecsup.project.lms.user_service.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pe.tecsup.project.lms.user_service.application.CreateUserUseCaseImpl;
import pe.tecsup.project.lms.user_service.application.FindUserByIdUseCaseImpl;
import pe.tecsup.project.lms.user_service.application.usecases.CreateUserUseCase;
import pe.tecsup.project.lms.user_service.application.usecases.FindUserByIdUseCase;
import pe.tecsup.project.lms.user_service.domain.repository.UserRepository;

@Configuration
public class BeanConfiguration {

    @Bean
    public CreateUserUseCase createUserUseCase(UserRepository userRepository) {

        return new CreateUserUseCaseImpl(userRepository);
    }

    @Bean
    public FindUserByIdUseCase findUserByIdUseCase(UserRepository userRepository) {
        return new FindUserByIdUseCaseImpl(userRepository);
    }
}
