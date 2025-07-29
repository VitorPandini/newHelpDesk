package br.com.vitorpandini.userserviceapi.controller.impl;

import br.com.vitorpandini.userserviceapi.controller.UserController;
import br.com.vitorpandini.userserviceapi.entity.User;
import br.com.vitorpandini.userserviceapi.service.UserService;
import lombok.RequiredArgsConstructor;
import models.responses.UserResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserControllerImpl implements UserController {

    private final UserService service;

    @Override
    public ResponseEntity<UserResponse> findById(String id) {
        return ResponseEntity.ok().body(service.findById(id));
    }


}
