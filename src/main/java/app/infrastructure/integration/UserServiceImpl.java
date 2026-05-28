package app.infrastructure.integration;

import app.application.model.CreateUserCommand;
import app.application.model.DeleteUserCommand;
import app.application.model.FindUserByIdCommand;
import app.application.model.UpdateUserCommand;
import app.application.provider.UserService;
import app.domain.User;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@ApplicationScoped
@Slf4j
public class UserServiceImpl implements UserService {

    private final List<User> users = new ArrayList<>();

    @Override
    public User deleteUser(DeleteUserCommand deleteUserCommand) {
        log.info(deleteUserCommand.toString());
       User user =   users.stream().filter(userFind -> userFind.id.equals(deleteUserCommand.id())).findFirst().orElse(null);
       if (user == null) {
           return null;
       }else{
           users.removeIf(user1 ->  user1.id.equals(deleteUserCommand.id()));
       };
        return user;
    }

    @Override
    public User createUser(CreateUserCommand createUserCommand) {
        User user = new User();
        user.setAge(createUserCommand.age());
        user.setName(createUserCommand.name());
        user.setId(UUID.randomUUID());
        users.add(user);
        return user;
    }

    @Override
    public User findUserById(FindUserByIdCommand findUserByIdCommand) {
        return users.stream().filter(user -> user.id.equals(findUserByIdCommand.id())).findFirst().orElse(null);
    }

    @Override
    public User updateUser(UpdateUserCommand updateUserCommand) {
        User user = users.stream().filter(userFind -> userFind.id.equals(updateUserCommand.id())).findFirst().orElse(null);
        if (user == null) {return null;}
        user.setName(updateUserCommand.name());
        user.setAge(updateUserCommand.age());
        return user;
    }

    @Override
    public List<User> findAllUsers() {
        return users;
    }
}
