
package taskmanager;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    // Get all tasks
    public List<Task> all() {
        return repo.findAll();
    }

    // Get task by ID
    public Task get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    // Create task
    public Task create(Task task) {
        task.setId(null);
        return repo.save(task);
    }

    // Update task
    public Task update(Long id, Task task) {
        Task existing = get(id);

        existing.setTitle(task.getTitle());
        existing.setStatus(task.getStatus());

        return repo.save(existing);
    }

    // Delete task
    public void delete(Long id) {
        repo.delete(get(id));
    }
}
