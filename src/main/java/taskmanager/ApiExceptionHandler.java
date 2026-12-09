
package taskmanager;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    // Handle task not found (404)
    @ExceptionHandler(TaskNotFoundException.class)
    public ResponseEntity<String> notFound(
            TaskNotFoundException ex) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ex.getMessage());
    }

    // Handle invalid task data (400)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> invalid(
            MethodArgumentNotValidException ex) {

        return ResponseEntity
                .badRequest()
                .body("Invalid task data");
    }
}
