package service;

import model.User;

import java.util.List;

public interface UserService {
    public List<User> ListeDesUtilisateurs();
    public User updateUser(long id, User user);
    public User getUserByid(long id);
    public User createUser(User user);
    public void deleteUser(long id);
}
