package br.com.vitorpandini.userserviceapi.controller.impl;

import br.com.vitorpandini.userserviceapi.creator.CreatorUtils;
import br.com.vitorpandini.userserviceapi.entity.User;
import br.com.vitorpandini.userserviceapi.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.HttpClientErrorException;

import static org.junit.jupiter.api.Assertions.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class UserControllerImplTest {


    @Autowired
    private MockMvc mock;

    @Autowired
    private UserRepository repository;


    @Test
    void testFindByIdWithSuccess() throws Exception {
        final var userSave =repository.save(CreatorUtils.generateMock(User.class));


        mock.perform(get("api/users/{id}",userSave.getId())).andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(userSave.getId()))
                .andExpect(jsonPath("$.name").value(userSave.getName()))
                .andExpect(jsonPath("$.email").value(userSave.getEmail()))
                .andExpect(jsonPath("$.password").value(userSave.getPassword()))
                .andExpect(jsonPath("$.profile").isArray());


        repository.deleteById(userSave.getId());
    }


    @Test
    void testFindByIdWithIdNotFound() throws Exception {
        mock.perform(get("api/users/{id}",1L)).andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("User not found"))
                .andExpect(jsonPath("$.status").value(HttpStatus.NOT_FOUND.value()))
                .andExpect(jsonPath("$.timestamp").isNotEmpty());
    }

}