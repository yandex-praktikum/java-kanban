package ru.ru.yandex.filmorate.service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.ru.yandex.filmorate.exception.NotFoundException;
import ru.ru.yandex.filmorate.model.Film;
import ru.ru.yandex.filmorate.storage.FilmStorage;
import ru.ru.yandex.filmorate.storage.UserStorage;
import java.util.Collection;
import java.util.List;

@Service
@Slf4j
public class FilmService {
    private final FilmStorage filmStorage;
    private final UserStorage userStorage;

    @Autowired
    public FilmService(FilmStorage filmStorage, UserStorage userStorage) {
        this.filmStorage = filmStorage;
        this.userStorage = userStorage;
    }

    public Film create(Film film) {
        return filmStorage.create(film);
    }

    public Film update(Film film) {
        return filmStorage.update(film).orElseThrow(() -> new NotFoundException("Фильм не найден."));
    }

    public Collection<Film> findAll() {
        return filmStorage.findAll();
    }

    public Film findById(int id) {
        return filmStorage.findFilmById(id).orElseThrow(() -> new NotFoundException("Фильм не найден."));
    }

    public void addLike(int filmId, int userId) {
        // Проверяем существование
        filmStorage.findFilmById(filmId).orElseThrow(() -> new NotFoundException("Фильм не найден."));
        userStorage.findUserById(userId).orElseThrow(() -> new NotFoundException("Пользователь не найден."));

        filmStorage.addLike(filmId, userId);
        log.info("Пользователь {} поставил лайк фильму {}", userId, filmId);
    }

    public void removeLike(int filmId, int userId) {
        // Проверяем существование
        filmStorage.findFilmById(filmId).orElseThrow(() -> new NotFoundException("Фильм не найден."));
        userStorage.findUserById(userId).orElseThrow(() -> new NotFoundException("Пользователь не найден."));

        filmStorage.removeLike(filmId, userId);
        log.info("Пользователь {} удалил лайк с фильма {}", userId, filmId);
    }

    public List<Film> getPopularFilms(int count) {
        return filmStorage.getPopularFilms(count);
    }
}


