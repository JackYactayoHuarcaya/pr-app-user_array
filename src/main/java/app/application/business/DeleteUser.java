package app.application.business;

import app.application.model.DeleteUserCommand;
import app.application.provider.UserService;
import app.domain.User;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class DeleteUser {
    @Inject
    UserService userService;
    public User execute(DeleteUserCommand deleteUserCommand){
        return userService.deleteUser(deleteUserCommand);
    }
}
