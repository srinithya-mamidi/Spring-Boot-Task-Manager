
package taskmanager;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    // Get all tasks
    @GetMapping
    public List<Task> all() {
        return service.all();
    }

    // Get task by ID
    @GetMapping("/{id}")
    public Task one(@PathVariable Long id) {
        return service.get(id);
    }

    // Create a new task
    @PostMapping
    public ResponseEntity<Task> create(
            @Valid @RequestBody Task task) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.create(task));
    }

    // Update an existing task
    @PutMapping("/{id}")
    public Task update(
            @PathVariable Long id,
            @Valid @RequestBody Task task) {

        return service.update(id, task);
    }

    // Delete an existing task
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }
}
