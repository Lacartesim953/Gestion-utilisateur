package controller;

import jdk.dynalink.linker.LinkerServices;
import model.User;
import service.UserService;

import java.util.List;

public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    public List<User> ListeUtilisateur() {
        return userService.ListeDesUtilisateurs();
    }
    public User createUser(User user){
        return userService.createUser(user);
    }
    public User updateUser(long id, User user){
        return userService.updateUser(id, user);
    }
    public void deleteUser(long id){
        userService.deleteUser(id);
    }
}
