package co.com.pragma.model.user.gateways;

import co.com.pragma.model.user.User;
import reactor.core.publisher.Mono;

public interface UserRepository {
    Mono<User> saveUser(User user);
    Mono<User> findById(Long id);
    Mono<Void> deleteById(Long id);
    Mono<User> findByEmail(String email);
}
