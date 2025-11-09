package ru.ru.yandex.filmorate.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.ru.yandex.filmorate.exception.NotFoundException;
import ru.ru.yandex.filmorate.model.Genre;
import ru.ru.yandex.filmorate.storage.GenreStorage;
import java.util.Collection;

@Service
@RequiredArgsConstructor
public class GenreService {
    private final GenreStorage genreStorage;

    public Collection<Genre> findAll() {
        return genreStorage.findAll();
    }

    public Genre findById(int id) {
        return genreStorage.findById(id)
                .orElseThrow(() -> new NotFoundException("Жанр с id=" + id + " не найден."));
    }
}