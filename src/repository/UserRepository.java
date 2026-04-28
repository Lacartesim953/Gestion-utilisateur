package repository;

import model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    // Sauvegarder un utilisateur
    public User save(User user);

    // Rechercher un utilisateur à partir de son id
     public Optional<User> findById(long id);

    // Lister tous les utilisateurs
    public List<User> getAllUser();

    // Modifier un utilisateur
    public User updateUser(User user, long id);

    // Afficher un utilisateur dont l'id est fourni en paramètre
    public User getUserByid(long id);

    // Supprimer un utilisateur à partir de son id
    public void deleteUserByid(long id);
}
