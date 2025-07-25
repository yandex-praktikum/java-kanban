package test.java.ru.practicum.manager;

import org.junit.jupiter.api.Test;
import ru.practicum.manager.InMemoryHistoryManager;
import ru.practicum.manager.InMemoryTaskManager;
import ru.practicum.manager.Managers;

import static org.junit.jupiter.api.Assertions.*;

class ManagersTest {

    @Test
    void getDefaultShouldInitializeInMemoryTaskManager() {
        assertInstanceOf(InMemoryTaskManager.class, Managers.getDefault());
    }

    @Test
    void getDefaultHistoryShouldInitializeInMemoryHistoryManager() {
        assertInstanceOf(InMemoryHistoryManager.class, Managers.getDefaultHistory());
    }
}