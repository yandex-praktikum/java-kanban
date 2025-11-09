package ru.ru.yandex.filmorate.storage;



import ru.ru.yandex.filmorate.model.User;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface UserStorage {
    Collection<User> findAll();
    User create(User user);
    Optional<User> update(User user);
    Optional<User> findUserById(int id);
    void addFriend(int userId, int friendId);
    void removeFriend(int userId, int friendId);
    List<User> getFriends(int userId);
    List<User> getCommonFriends(int userId, int otherId);
}