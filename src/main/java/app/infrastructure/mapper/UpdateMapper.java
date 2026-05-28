package app.infrastructure.mapper;

import app.application.model.UpdateUserCommand;
import app.infrastructure.model.UpdateBody;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.UUID;

@Mapper(componentModel = "cdi")
public interface UpdateMapper {
    UpdateUserCommand toCommand(UUID id, UpdateBody updateBody);
}
