package app.infrastructure.expose.web;

import app.application.business.CreateUser;
import app.application.business.DeleteUser;
import app.application.business.FindAllUsers;
import app.application.business.UpdateUser;
import app.application.model.CreateUserCommand;
import app.application.model.DeleteUserCommand;
import app.application.model.UpdateUserCommand;
import app.domain.User;
import app.infrastructure.mapper.DeleteMapper;
import app.infrastructure.mapper.UpdateMapper;
import app.infrastructure.model.UpdateBody;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.UUID;

@Slf4j
@Path("")
@ApplicationScoped
public class UserServiceApi {
    @Inject
    FindAllUsers  findAllUsers;

    @Inject
    CreateUser createUser;

    @Inject
    UpdateUser updateUser;

    @Inject
    UpdateMapper updateMapper;

    @Inject
    DeleteUser  deleteUser;

    @Inject
    DeleteMapper  deleteMapper;

    @POST
    public User createUserS(CreateUserCommand createUserCommand) {
        return createUser.execute(createUserCommand);
    }

    @PUT
    @Path("/{id}")
    public User updateUserS(@PathParam("id") UUID id, UpdateBody updateBody) {
        UpdateUserCommand updateUserCommand = updateMapper.toCommand(id,updateBody);
        return  updateUser.execute(updateUserCommand);
    }

    @GET
    public List<User> getUserS() {
       return findAllUsers.execute();
    }

    @DELETE
    @Path("/{id}")
    public User deleteUserS(@PathParam("id") UUID id) {
        DeleteUserCommand deleteUserCommand = deleteMapper.toCommand(id);
        log.info(String.valueOf(deleteUserCommand));
        return deleteUser.execute(deleteUserCommand);
    }
}
