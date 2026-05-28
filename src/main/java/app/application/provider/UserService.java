package app.application.provider;

import app.application.model.CreateUserCommand;
import app.application.model.DeleteUserCommand;
import app.application.model.FindUserByIdCommand;
import app.application.model.UpdateUserCommand;
import app.domain.User;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public interface UserService {
    User createUser(CreateUserCommand createUserCommand);
    User deleteUser(DeleteUserCommand deleteUserCommand);
    User updateUser(UpdateUserCommand updateUserCommand);
    User findUserById(FindUserByIdCommand findUserByIdCommand);
    List<User> findAllUsers();
}
