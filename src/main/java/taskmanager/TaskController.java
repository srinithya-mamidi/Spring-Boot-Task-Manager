
package taskmanager;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final List<Task> tasks = new CopyOnWriteArrayList<>();
    private final AtomicLong ids = new AtomicLong(1);

    public TaskController() {
        tasks.add(new Task(ids.getAndIncrement(), "Learn Spring Boot", "TODO"));
    }

    // Get all tasks
    @GetMapping
    public List<Task> all() {
        return tasks;
    }

    // Get task by ID
    @GetMapping("/{id}")
    public ResponseEntity<Task> one(@PathVariable Long id) {

        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Create a new task
    @PostMapping
    public ResponseEntity<Task> create(@RequestBody Task task) {

        task.setId(ids.getAndIncrement());

        tasks.add(task);

        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }
    // Update an existing task
@PutMapping("/{id}")
public ResponseEntity<Task> update(@PathVariable Long id,
                                   @RequestBody Task task) {

    for (Task t : tasks) {
        if (t.getId().equals(id)) {
            t.setTitle(task.getTitle());
            t.setStatus(task.getStatus());
            return ResponseEntity.ok(t);
        }
    }

    return ResponseEntity.notFound().build();
}
// Delete an existing task
@DeleteMapping("/{id}")
public ResponseEntity<Void> delete(@PathVariable Long id) {

    boolean removed = tasks.removeIf(t -> t.getId().equals(id));

    return removed ? ResponseEntity.noContent().build()
                   : ResponseEntity.notFound().build();
}
}
