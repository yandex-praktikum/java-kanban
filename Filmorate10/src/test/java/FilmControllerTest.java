

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class FilmControllerTest {

    private final FilmController filmController = new FilmController();

    @Test
    void testCreateFilmWithEmptyName() {
        Film film = new Film();
        film.setName("");
        film.setDescription("Описание");
        film.setReleaseDate(LocalDate.of(2000, 1, 1));
        film.setDuration(120);
        assertThrows(ValidationException.class, () -> filmController.create(film));
    }

    @Test
    void testCreateFilmWithLongDescription() {
        Film film = new Film();
        film.setName("Название");
        film.setDescription("a".repeat(201));
        film.setReleaseDate(LocalDate.of(2000, 1, 1));
        film.setDuration(120);
        assertThrows(ValidationException.class, () -> filmController.create(film));
    }

    @Test
    void testCreateFilmWithEarlyReleaseDate() {
        Film film = new Film();
        film.setName("Название");
        film.setDescription("Описание");
        film.setReleaseDate(LocalDate.of(1895, 12, 27));
        film.setDuration(120);
        assertThrows(ValidationException.class, () -> filmController.create(film));
    }

    @Test
    void testCreateFilmWithNegativeDuration() {
        Film film = new Film();
        film.setName("Название");
        film.setDescription("Описание");
        film.setReleaseDate(LocalDate.of(2000, 1, 1));
        film.setDuration(-1);
        assertThrows(ValidationException.class, () -> filmController.create(film));
    }

    @Test
    void testCreateValidFilm() {
        Film film = new Film();
        film.setName("Название");
        film.setDescription("Описание");
        film.setReleaseDate(LocalDate.of(2000, 1, 1));
        film.setDuration(120);
        assertDoesNotThrow(() -> filmController.create(film));
        assertEquals(1, filmController.findAll().size());
    }
}