package ru.ru.yandex.filmorate.storage;


import ru.ru.yandex.filmorate.model.Film;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface FilmStorage {
    Collection<Film> findAll();
    Film create(Film film);
    Optional<Film> update(Film film);
    Optional<Film> findFilmById(int id);
    void addLike(int filmId, int userId);
    void removeLike(int filmId, int userId);
    List<Film> getPopularFilms(int count);
}
