package pe.com.creditya.api;

import jakarta.validation.Valid;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import pe.com.creditya.api.config.RequestValidator;
import pe.com.creditya.api.dtos.UserRequest;
import pe.com.creditya.api.mapper.UserMapper;
import pe.com.creditya.model.user.User;
import pe.com.creditya.usecase.user.UserUseCase;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {
    private final UserUseCase userUseCase;
    private final RequestValidator requestValidator;
    private final UserMapper userMapper;

    public Mono<ServerResponse> listenSaveUser(ServerRequest serverRequest) {

        return serverRequest.bodyToMono(UserRequest.class)
                .flatMap(requestValidator::validate)
                .map(userMapper::toUser)
                .flatMap(userUseCase::saveUser)
                .map(userMapper::toUserResponse)
                .flatMap(savedUser -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(savedUser));
    }

}
