package app.application.business;

import app.application.model.UpdateUserCommand;
import app.application.provider.UserService;
import app.domain.User;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class UpdateUser {
    @Inject
    private UserService userService;
    public User execute(UpdateUserCommand updateUserCommand) {
        return userService.updateUser(updateUserCommand);
    }
}
