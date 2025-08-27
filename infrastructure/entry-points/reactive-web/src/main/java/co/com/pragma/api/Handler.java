package co.com.pragma.api;

import co.com.pragma.api.dto.ApiResponse;
import co.com.pragma.model.user.User;
import co.com.pragma.usecase.registeruser.RegisterUserUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {
private  final RegisterUserUseCase registerUserUseCase;
//private  final UseCase2 useCase2;

    public Mono<ServerResponse> listenGETUseCase(ServerRequest serverRequest) {
        // useCase.logic();
        return ServerResponse.ok().bodyValue("");
    }

    public Mono<ServerResponse> listenGETOtherUseCase(ServerRequest serverRequest) {
        // useCase2.logic();
        return ServerResponse.ok().bodyValue("");
    }

    public Mono<ServerResponse> listenPOSTUseCase(ServerRequest serverRequest) {
        // useCase.logic();
        return ServerResponse.ok().bodyValue("");
    }

    public Mono<ServerResponse> listenPOSTUser(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(User.class)
                .flatMap(registerUserUseCase::saveUser)
                .flatMap(savedUser -> {
                    ApiResponse response = new ApiResponse(true, "Usuario registrado con éxito");
                    return ServerResponse.status(201)
                            .bodyValue(response);
                })
                .onErrorResume(IllegalStateException.class, e -> {
                    ApiResponse response = new ApiResponse(false, e.getMessage());
                    return ServerResponse.status(409)
                            .bodyValue(response);
                })
                .onErrorResume(e -> {
                    ApiResponse response = new ApiResponse(false, "Error inesperado: " + e.getMessage());
                    return ServerResponse.status(500)
                            .bodyValue(response);
                });
    }

}
