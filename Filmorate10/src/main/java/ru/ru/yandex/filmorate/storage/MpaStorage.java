package ru.ru.yandex.filmorate.storage;

import ru.ru.yandex.filmorate.model.Mpa;
import java.util.Collection;
import java.util.Optional;

public interface MpaStorage {
    Collection<Mpa> findAll();
    Optional<Mpa> findById(int id);
}
