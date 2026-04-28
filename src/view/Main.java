package view;

import controller.UserController;
import model.User;
import repository.UserRepository;
import repository.UserRepositoryImpl;
import service.UserService;
import service.UserServiceImpl;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        UserRepository userRepository = new UserRepositoryImpl();
        UserService userService = new UserServiceImpl(userRepository);
        UserController userController = new UserController(userService);

        // creation des utilisateurs
        User user = userController. createUser(new User(123L, "Ouakam", "Ouakam@frank237.com"));
        System.out.println("User creer avec succes" +user.getId());

        User user1 = userController.createUser(new User(125L, "Batchou", "Batchou@val225.com"));
        System.out.println("User creer avec succes" +user1.getId());

        User user2 = userController.createUser(new User(129L, "Boris", "Boris@van237.com"));
        System.out.println("User creer avec succes" +user2.getId());
        // Afficher les utilisateurs

        List<User> users = userController.ListeUtilisateur();
        for (User use : users)
            System.out.println(use.toString());


    }
}