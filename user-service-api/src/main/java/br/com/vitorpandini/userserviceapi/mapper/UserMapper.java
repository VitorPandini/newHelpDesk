package br.com.vitorpandini.userserviceapi.mapper;

import br.com.vitorpandini.userserviceapi.entity.User;
import models.responses.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import static org.mapstruct.NullValueCheckStrategy.ALWAYS;
import static org.mapstruct.NullValuePropertyMappingStrategy.IGNORE;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = IGNORE,
        nullValueCheckStrategy = ALWAYS
)
public interface UserMapper {

    //@Mapping(target="profiles",source = "profile")
    UserResponse fromEntityToResponse(final User entity);
}
