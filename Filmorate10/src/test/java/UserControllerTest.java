

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class UserControllerTest {

    private final UserController userController = new UserController();

    @Test
    void testCreateUserWithEmptyEmail() {
        User user = new User();
        user.setEmail("");
        user.setLogin("login");
        user.setBirthday(LocalDate.of(1990, 1, 1));
        assertThrows(ValidationException.class, () -> userController.create(user));
    }

    @Test
    void testCreateUserWithInvalidEmail() {
        User user = new User();
        user.setEmail("invalid-email");
        user.setLogin("login");
        user.setBirthday(LocalDate.of(1990, 1, 1));
        assertThrows(ValidationException.class, () -> userController.create(user));
    }

    @Test
    void testCreateUserWithEmptyLogin() {
        User user = new User();
        user.setEmail("test@email.com");
        user.setLogin("");
        user.setBirthday(LocalDate.of(1990, 1, 1));
        assertThrows(ValidationException.class, () -> userController.create(user));
    }

    @Test
    void testCreateUserWithLoginContainingSpaces() {
        User user = new User();
        user.setEmail("test@email.com");
        user.setLogin("lo gin");
        user.setBirthday(LocalDate.of(1990, 1, 1));
        assertThrows(ValidationException.class, () -> userController.create(user));
    }

    @Test
    void testCreateUserWithFutureBirthday() {
        User user = new User();
        user.setEmail("test@email.com");
        user.setLogin("login");
        user.setBirthday(LocalDate.now().plusDays(1));
        assertThrows(ValidationException.class, () -> userController.create(user));
    }

    @Test
    void testCreateUserWithEmptyName() {
        User user = new User();
        user.setEmail("test@email.com");
        user.setLogin("login");
        user.setName("");
        user.setBirthday(LocalDate.of(1990, 1, 1));
        userController.create(user);
        assertEquals("login", user.getName());
    }

    @Test
    void testCreateValidUser() {
        User user = new User();
        user.setEmail("test@email.com");
        user.setLogin("login");
        user.setName("name");
        user.setBirthday(LocalDate.of(1990, 1, 1));
        assertDoesNotThrow(() -> userController.create(user));
        assertEquals(1, userController.findAll().size());
    }
}
