package com.example.todo;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {

    private final TodoRepository repository;

    public TodoController(TodoRepository repository) {
        this.repository = repository;
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Todo create(@Valid @RequestBody Todo todo) {
        return repository.save(todo);
    }

    // READ ALL
    @GetMapping
    public List<Todo> findAll() {
        return repository.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Todo findById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public Todo update(@PathVariable Long id, @Valid @RequestBody Todo updated) {
        return repository.findById(id)
                .map(todo -> {
                    todo.setTitle(updated.getTitle());
                    return repository.save(todo);
                })
                .orElseThrow(() -> new TodoNotFoundException(id));
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new TodoNotFoundException(id);
        }
        repository.deleteById(id);
    }
}

