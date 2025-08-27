package co.com.pragma.usecase.registeruser;

import co.com.pragma.model.user.User;
import co.com.pragma.model.user.gateways.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RegisterUserUseCaseTest {

    @Mock
    private UserRepository userRepository;

    private RegisterUserUseCase registerUserUseCase;

    @BeforeEach
    void setUp() {
        registerUserUseCase = new RegisterUserUseCase(userRepository);
    }

    @Test
    void saveUser_ValidUser_Success() {
         
        User user = User.builder()
                .firstName("John")
                .lastName("Doe")
                .email("john.doe@example.com")
                .baseSalary(5000000.0)
                .birthDate(LocalDate.of(1990, 1, 1))
                .address("123 Main St")
                .phone("+1234567890")
                .build();

        User savedUser = user.toBuilder().id(1L).build();

        when(userRepository.findByEmail(user.getEmail())).thenReturn(Mono.empty());
        when(userRepository.saveUser(user)).thenReturn(Mono.just(savedUser));

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectNext(savedUser)
                .verifyComplete();
    }

    @Test
    void saveUser_NullFirstName_ThrowsException() {
         
        User user = User.builder()
                .firstName(null)
                .lastName("Doe")
                .email("john.doe@example.com")
                .baseSalary(5000000.0)
                .build();

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    void saveUser_EmptyFirstName_ThrowsException() {
         
        User user = User.builder()
                .firstName("")
                .lastName("Doe")
                .email("john.doe@example.com")
                .baseSalary(5000000.0)
                .build();

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    void saveUser_WhitespaceFirstName_ThrowsException() {
         
        User user = User.builder()
                .firstName("   ")
                .lastName("Doe")
                .email("john.doe@example.com")
                .baseSalary(5000000.0)
                .build();

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    void saveUser_NullLastName_ThrowsException() {
         
        User user = User.builder()
                .firstName("John")
                .lastName(null)
                .email("john.doe@example.com")
                .baseSalary(5000000.0)
                .build();

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    void saveUser_EmptyLastName_ThrowsException() {
         
        User user = User.builder()
                .firstName("John")
                .lastName("")
                .email("john.doe@example.com")
                .baseSalary(5000000.0)
                .build();

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    void saveUser_WhitespaceLastName_ThrowsException() {
         
        User user = User.builder()
                .firstName("John")
                .lastName("   ")
                .email("john.doe@example.com")
                .baseSalary(5000000.0)
                .build();

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    void saveUser_NullEmail_ThrowsException() {
         
        User user = User.builder()
                .firstName("John")
                .lastName("Doe")
                .email(null)
                .baseSalary(5000000.0)
                .build();

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    void saveUser_EmptyEmail_ThrowsException() {
         
        User user = User.builder()
                .firstName("John")
                .lastName("Doe")
                .email("")
                .baseSalary(5000000.0)
                .build();

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    void saveUser_WhitespaceEmail_ThrowsException() {
         
        User user = User.builder()
                .firstName("John")
                .lastName("Doe")
                .email("   ")
                .baseSalary(5000000.0)
                .build();

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    void saveUser_InvalidEmailFormat_ThrowsException() {
         
        User user = User.builder()
                .firstName("John")
                .lastName("Doe")
                .email("invalid-email")
                .baseSalary(5000000.0)
                .build();

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    void saveUser_InvalidEmailWithSpaces_ThrowsException() {
         
        User user = User.builder()
                .firstName("John")
                .lastName("Doe")
                .email("john doe@example.com")
                .baseSalary(5000000.0)
                .build();

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    void saveUser_ValidEmailFormats_Success() {
         
        String[] validEmails = {
                "test@example.com",
                "test.email@example.com",
                "test+email@example.com",
                "test-email@example.com",
                "test.email@subdomain.example.com"
        };

        for (String email : validEmails) {
            User user = User.builder()
                    .firstName("John")
                    .lastName("Doe")
                    .email(email)
                    .baseSalary(5000000.0)
                    .build();

            User savedUser = user.toBuilder().id(1L).build();

            when(userRepository.findByEmail(email)).thenReturn(Mono.empty());
            when(userRepository.saveUser(user)).thenReturn(Mono.just(savedUser));

             
            StepVerifier.create(registerUserUseCase.saveUser(user))
                    .expectNext(savedUser)
                    .verifyComplete();
        }
    }

    @Test
    void saveUser_NullBaseSalary_ThrowsException() {
         
        User user = User.builder()
                .firstName("John")
                .lastName("Doe")
                .email("john.doe@example.com")
                .baseSalary(null)
                .build();

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    void saveUser_ZeroBaseSalary_ThrowsException() {
         
        User user = User.builder()
                .firstName("John")
                .lastName("Doe")
                .email("john.doe@example.com")
                .baseSalary(0.0)
                .build();

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    void saveUser_NegativeBaseSalary_ThrowsException() {
         
        User user = User.builder()
                .firstName("John")
                .lastName("Doe")
                .email("john.doe@example.com")
                .baseSalary(-1000.0)
                .build();

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    void saveUser_BaseSalaryExceedsMaximum_ThrowsException() {
         
        User user = User.builder()
                .firstName("John")
                .lastName("Doe")
                .email("john.doe@example.com")
                .baseSalary(15000001.0)
                .build();

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    void saveUser_BaseSalaryAtMaximum_Success() {
         
        User user = User.builder()
                .firstName("John")
                .lastName("Doe")
                .email("john.doe@example.com")
                .baseSalary(15000000.0)
                .build();

        User savedUser = user.toBuilder().id(1L).build();

        when(userRepository.findByEmail(user.getEmail())).thenReturn(Mono.empty());
        when(userRepository.saveUser(user)).thenReturn(Mono.just(savedUser));

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectNext(savedUser)
                .verifyComplete();
    }

    @Test
    void saveUser_UserAlreadyExists_ThrowsException() {
         
        User user = User.builder()
                .firstName("John")
                .lastName("Doe")
                .email("john.doe@example.com")
                .baseSalary(5000000.0)
                .build();

        User existingUser = user.toBuilder().id(1L).build();

        when(userRepository.findByEmail(user.getEmail())).thenReturn(Mono.just(existingUser));

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(IllegalStateException.class)
                .verify();
    }

    @Test
    void saveUser_RepositoryError_PropagatesError() {
         
        User user = User.builder()
                .firstName("John")
                .lastName("Doe")
                .email("john.doe@example.com")
                .baseSalary(5000000.0)
                .build();

        RuntimeException repositoryError = new RuntimeException("Database connection failed");
        when(userRepository.findByEmail(user.getEmail())).thenReturn(Mono.error(repositoryError));

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(RuntimeException.class)
                .verify();
    }

    @Test
    void saveUser_SaveUserRepositoryError_PropagatesError() {
         
        User user = User.builder()
                .firstName("John")
                .lastName("Doe")
                .email("john.doe@example.com")
                .baseSalary(5000000.0)
                .build();

        RuntimeException repositoryError = new RuntimeException("Save operation failed");
        when(userRepository.findByEmail(user.getEmail())).thenReturn(Mono.empty());
        when(userRepository.saveUser(user)).thenReturn(Mono.error(repositoryError));

         
        StepVerifier.create(registerUserUseCase.saveUser(user))
                .expectError(RuntimeException.class)
                .verify();
    }
}
