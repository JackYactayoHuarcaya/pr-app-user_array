package app.infrastructure.mapper;

import app.application.model.DeleteUserCommand;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.UUID;

@Mapper(componentModel = "cdi")
public interface DeleteMapper {
    @Mapping(source = "id",target = "id")
    DeleteUserCommand toCommand (UUID id);
}
