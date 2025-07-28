package br.com.vitorpandini.userserviceapi.service;

import br.com.vitorpandini.userserviceapi.entity.User;
import br.com.vitorpandini.userserviceapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;



    public User findById(String id){
        //return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return repository.findById(id).orElse(null);
    }
}
