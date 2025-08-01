package br.com.vitorpandini.userserviceapi.service;

import br.com.vitorpandini.userserviceapi.entity.User;
import br.com.vitorpandini.userserviceapi.mapper.UserMapper;
import br.com.vitorpandini.userserviceapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import models.exceptions.ResourceNotFoundException;
import models.requests.CreateUserRequest;
import models.responses.UserResponse;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    private final UserMapper mapper;



    public UserResponse findById(String id){
        //return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return mapper.fromEntityToResponse(repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Object not exists ID: " + id +" TYPE: " + UserResponse.class.getSimpleName())));
    }

    public void save(CreateUserRequest request) {
        verifyIfEmailExists(request.email(),null);
        repository.save(mapper.fromRequest(request));
    }

    private void verifyIfEmailExists(final String email,final String id) {
        repository.findByEmail(email).filter(user -> user.getId().equals(id)).ifPresent(user -> {throw new DataIntegrityViolationException("Email: "+email+" already exists");});
    }
}
