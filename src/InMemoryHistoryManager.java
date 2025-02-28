package service;

import model.Task;

import java.util.LinkedList;
import java.util.List;

public class InMemoryHistoryManager implements HistoryManager {
    private static final int HISTORY_TASKS_SIZE = 10;
    private LinkedList<Task> historyTasks = new LinkedList<>();

    @Override
    public List<Task> getHistory() {
        return historyTasks;
    }

    @Override
    public void add(Task task) {
        if (task == null) {
            return;
        }
        remove(task.getId());
        linkLast(task);
        nodeMap.put(task.getId(), last);
    }
  
  
}
