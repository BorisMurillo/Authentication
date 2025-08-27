package co.com.pragma.usecase.registeruser;

import co.com.pragma.model.user.gateways.UserRepository;
import co.com.pragma.model.user.User;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.regex.Pattern;

@RequiredArgsConstructor
public class RegisterUserUseCase {
    private final UserRepository userRepository;
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    public Mono<User> saveUser(User user) {

        if (user.getFirstName() == null || user.getFirstName().trim().isEmpty()) {
            return Mono.error(new IllegalArgumentException("El nombre es obligatorio"));
        }
        if (user.getLastName() == null || user.getLastName().trim().isEmpty()) {
            return Mono.error(new IllegalArgumentException("El apellido es obligatorio"));
        }
        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            return Mono.error(new IllegalArgumentException("El correo electrónico es obligatorio"));
        }
        if (user.getBaseSalary() == null || user.getBaseSalary() <= 0) {
            return Mono.error(new IllegalArgumentException("El salario base debe ser mayor a 0"));
        }

        if (!EMAIL_PATTERN.matcher(user.getEmail()).matches()) {
            return Mono.error(new IllegalArgumentException("El correo electrónico no es válido"));
        }
        if (user.getBaseSalary() == null || user.getBaseSalary() <= 0 || user.getBaseSalary() > 15_000_000) {
            return Mono.error(new IllegalArgumentException("El salario base debe estar entre 0 y 15,000,000"));
        }

        return userRepository.findByEmail(user.getEmail())
                .flatMap(existing -> Mono.<User>error(
                        new IllegalStateException("User already exists with email: " + user.getEmail())
                ))
                .switchIfEmpty(
                        Mono.defer(() -> userRepository.saveUser(user))
                );
    }



}
