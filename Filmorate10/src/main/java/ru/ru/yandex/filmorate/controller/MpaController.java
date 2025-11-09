package ru.ru.yandex.filmorate.controller;



import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.ru.yandex.filmorate.model.Mpa;
import ru.ru.yandex.filmorate.service.MpaService;
import java.util.Collection;

@RestController
@RequestMapping("/mpa")
@RequiredArgsConstructor
public class MpaController {
    private final MpaService mpaService;

    @GetMapping
    public Collection<Mpa> findAll() {
        return mpaService.findAll();
    }

    @GetMapping("/{id}")
    public Mpa findById(@PathVariable int id) {
        return mpaService.findById(id);
    }
}