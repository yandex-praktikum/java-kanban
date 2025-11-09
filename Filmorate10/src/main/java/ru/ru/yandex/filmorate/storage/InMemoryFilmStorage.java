package ru.ru.yandex.filmorate.storage;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.ru.yandex.filmorate.model.Film;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
@Slf4j
public class InMemoryFilmStorage implements FilmStorage {
    private final Map<Integer, Film> films = new HashMap<>();
    private int nextId = 1;

    @Override
    public Collection<Film> findAll() {
        return films.values();
    }

    @Override
    public Film create(Film film) {
        film.setId(nextId++);
        films.put(film.getId(), film);
        log.info("Фильм добавлен: {}", film);
        return film;
    }

    @Override
    public Optional<Film> update(Film film) {
        if (!films.containsKey(film.getId())) {
            log.warn("Фильм с ID {} не найден, обновление невозможно.", film.getId());
            return Optional.empty(); // Возвращаем Optional.empty() если фильм не найден
        }
        films.put(film.getId(), film);
        log.info("Фильм обновлен: {}", film);
        return Optional.of(film); // Возвращаем Optional.of(film) если фильм обновлен
    }



    @Override
    public Optional<Film> findFilmById(int id) {
        return Optional.ofNullable(films.get(id));
    }
}

