package todo_backend.controller;

import todo_backend.entity.Todo;
import todo_backend.service.TodoService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = {
        "http://localhost:5173",
        "http://127.0.0.1:5173",
        "http://localhost:3000"
})
@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    // Create Todo
    @PostMapping
    public ResponseEntity<Todo> createTodo(
            @Valid @RequestBody Todo todo) {

        Todo savedTodo = todoService.createTodo(todo);

        return new ResponseEntity<>(savedTodo, HttpStatus.CREATED);
    }
    // Get All Todos
    @GetMapping
    public ResponseEntity<List<Todo>> getAllTodos() {

        return ResponseEntity.ok(todoService.getAllTodos());
    }

    // Get Todo By ID
    @GetMapping("/{id}")
    public ResponseEntity<Todo> getTodoById(
            @PathVariable Long id) {

        return ResponseEntity.ok(todoService.getTodoById(id));
    }

    // Update Todo
    @PutMapping("/{id}")
    public ResponseEntity<Todo> updateTodo(
            @PathVariable Long id,
            @Valid @RequestBody Todo todo) {

        Todo updatedTodo = todoService.updateTodo(id, todo);

        return ResponseEntity.ok(updatedTodo);
    }

    // Delete Todo
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(
            @PathVariable Long id) {

        todoService.deleteTodo(id);

        return ResponseEntity.noContent().build();
    }
}
