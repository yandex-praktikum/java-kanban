package ru.ru.yandex.filmorate.storage;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.ru.yandex.filmorate.model.User;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
@Slf4j
public class InMemoryUserStorage implements UserStorage {
    private final Map<Integer, User> users = new HashMap<>();
    private int nextId = 1;

    @Override
    public Collection<User> findAll() {
        return users.values();
    }

    @Override
    public User create(User user) {
        user.setId(nextId++);
        users.put(user.getId(), user);
        log.info("Пользователь добавлен: {}", user);
        return user;
    }

    @Override
    public Optional<User> update(User user) {
        if (!users.containsKey(user.getId())) {
            log.warn("Пользователь с ID {} не найден, обновление невозможно.", user.getId());
            return Optional.empty();
        }
        users.put(user.getId(), user);
        log.info("Пользователь обновлен: {}", user);
        return Optional.of(user);
    }


    @Override
    public Optional<User> findUserById(int id) {
        return Optional.ofNullable(users.get(id));
    }
}
