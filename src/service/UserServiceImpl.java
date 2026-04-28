package service;

import model.User;
import repository.UserRepository;
import repository.UserRepositoryImpl;

import java.util.List;

public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public List<User> ListeDesUtilisateurs() {
        return userRepository.getAllUser();
    }

    public User updateUser(long id, User user) {
        return userRepository.updateUser(user, id);
    }

    public User getUserByid(long id) {
        return userRepository.getUserByid(id);
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public void deleteUser(long id) {
        userRepository.deleteUserByid(id);
    }
}