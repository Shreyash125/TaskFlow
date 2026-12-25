
package todo_backend.service;

import todo_backend.entity.Todo;
import todo_backend.exception.TodoNotFoundException;
import todo_backend.repository.TodoRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoService {

    private final TodoRepository todoRepository;

    // Constructor Injection
    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    // Create Todo
    public Todo createTodo(Todo todo) {
        return todoRepository.save(todo);
    }

    // Get All Todos
    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    // Get Todo By ID
    public Todo getTodoById(Long id) {

        Optional<Todo> optionalTodo = todoRepository.findById(id);

        if (optionalTodo.isPresent()) {
            return optionalTodo.get();
        }

        throw new TodoNotFoundException(
                "Todo not found with ID: " + id
        );
    }

    // Update Todo
    public Todo updateTodo(Long id, Todo updatedTodo) {

        Todo existingTodo = getTodoById(id);

        existingTodo.setTitle(updatedTodo.getTitle());
        existingTodo.setDescription(updatedTodo.getDescription());
        existingTodo.setCompleted(updatedTodo.isCompleted());

        return todoRepository.save(existingTodo);
    }

    // Delete Todo
    public void deleteTodo(Long id) {

        Todo existingTodo = getTodoById(id);

        todoRepository.delete(existingTodo);
    }
}
