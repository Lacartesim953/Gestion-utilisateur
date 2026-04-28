package repository;

import model.User;

import java.util.*;

public class UserRepositoryImpl implements UserRepository{

    // Notre base de donnees fictive avec la methode Map
    private Map<Long, User> base_de_donnees = new HashMap<>();

    // Sauvegarder l'utilisateur
    public User save(User user) {
        base_de_donnees.put(user.getId(), user);
        return user;
    }

    @Override
    // Rechercher un utilisateur par son id
    public Optional<User> findById(long id) {
        return Optional.ofNullable(base_de_donnees.get(id));
    }

    // Afficher tous les utilisateurs
    public List<User> getAllUser() {
        return base_de_donnees.values().stream().toList();
    }

    // Modifier un utilisateur
    public User updateUser(User user, long id) {
        if(base_de_donnees.containsKey(id)){
            base_de_donnees.put(id, user);
        }
        return user;
    }

    // Afficher un utilisateur à partir de son id
    public User getUserByid(long id) {
        return base_de_donnees.get(id);
    }

    // Supprimer un utilisateur
    public void deleteUserByid(long id) {
        base_de_donnees.remove(id);
    }
}
