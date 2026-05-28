package app.application.business;

import app.application.model.FindUserByIdCommand;
import app.application.provider.UserService;
import app.domain.User;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class FindUserById {
    @Inject
    private UserService userService;
    public User execute(FindUserByIdCommand findUserByIdCommand) {
       return userService.findUserById(findUserByIdCommand);
    }
}
