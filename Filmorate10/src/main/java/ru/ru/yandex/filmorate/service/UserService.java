package ru.ru.yandex.filmorate.service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.ru.yandex.filmorate.exception.NotFoundException;
import ru.ru.yandex.filmorate.model.User;
import ru.ru.yandex.filmorate.storage.UserStorage;
import java.util.Collection;
import java.util.List;

@Service
@Slf4j
public class UserService {
    private final UserStorage userStorage;

    @Autowired
    public UserService(UserStorage userStorage) {
        this.userStorage = userStorage;
    }

    public User create(User user) {
        return userStorage.create(user);
    }

    public User update(User user) {
        return userStorage.update(user).orElseThrow(() -> new NotFoundException("Пользователь не найден."));
    }

    public Collection<User> findAll() {
        return userStorage.findAll();
    }

    public User findById(int id) {
        return userStorage.findUserById(id).orElseThrow(() -> new NotFoundException("Пользователь не найден."));
    }

    public void addFriend(int userId, int friendId) {
        // Проверяем существование
        userStorage.findUserById(userId).orElseThrow(() -> new NotFoundException("Пользователь не найден."));
        userStorage.findUserById(friendId).orElseThrow(() -> new NotFoundException("Друг не найден."));

        userStorage.addFriend(userId, friendId);
        log.info("Пользователь {} добавил в друзья {}", userId, friendId);
    }

    public void removeFriend(int userId, int friendId) {
        // Проверяем существование
        userStorage.findUserById(userId).orElseThrow(() -> new NotFoundException("Пользователь не найден."));
        userStorage.findUserById(friendId).orElseThrow(() -> new NotFoundException("Друг не найден."));

        userStorage.removeFriend(userId, friendId);
        log.info("Пользователь {} удалил из друзей {}", userId, friendId);
    }

    public List<User> getFriends(int userId) {
        userStorage.findUserById(userId).orElseThrow(() -> new NotFoundException("Пользователь не найден."));
        return userStorage.getFriends(userId);
    }

    public List<User> getCommonFriends(int userId, int otherId) {
        userStorage.findUserById(userId).orElseThrow(() -> new NotFoundException("Пользователь не найден."));
        userStorage.findUserById(otherId).orElseThrow(() -> new NotFoundException("Другой пользователь не найден."));

        return userStorage.getCommonFriends(userId, otherId);
    }
}