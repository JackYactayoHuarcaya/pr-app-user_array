package app.application.business;

import app.application.provider.UserService;
import app.domain.User;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class FindAllUsers {
    @Inject
    UserService userService;

    public List<User> execute(){
        return userService.findAllUsers();
    }
}
