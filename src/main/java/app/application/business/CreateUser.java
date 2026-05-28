package app.application.business;

import app.application.model.CreateUserCommand;
import app.application.provider.UserService;
import app.domain.User;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CreateUser {
    @Inject
    UserService userService;

    public User execute(CreateUserCommand createUserCommand) {
        return userService.createUser(createUserCommand);
    }
}
