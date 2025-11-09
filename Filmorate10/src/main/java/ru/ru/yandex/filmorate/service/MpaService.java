package ru.ru.yandex.filmorate.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.ru.yandex.filmorate.exception.NotFoundException;
import ru.ru.yandex.filmorate.model.Mpa;
import ru.ru.yandex.filmorate.storage.MpaStorage;
import java.util.Collection;

@Service
@RequiredArgsConstructor
public class MpaService {
    private final MpaStorage mpaStorage;

    public Collection<Mpa> findAll() {
        return mpaStorage.findAll();
    }

    public Mpa findById(int id) {
        return mpaStorage.findById(id)
                .orElseThrow(() -> new NotFoundException("Рейтинг MPA с id=" + id + " не найден."));
    }
}
