package ru.ru.yandex.filmorate.storage;


import ru.ru.yandex.filmorate.model.Genre;
import java.util.Collection;
import java.util.Optional;

public interface GenreStorage {
    Collection<Genre> findAll();
    Optional<Genre> findById(int id);
}
