package com.example.todo.Controller;

import com.example.todo.Model.Todo;
import com.example.todo.Service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Todo> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Todo add(@RequestBody String text) {
        return service.add(text);
    }

  @PutMapping("/{id}")
public Todo updateTodoStatus(@PathVariable int id, @RequestBody Todo body) {
    // body contains status coming from React ("DONE" or "NOT_DONE")
    return service.updateStatus(id, body.getStatus());
}

   @DeleteMapping("/{id}")
public String deleteTodo(@PathVariable int id) {
    service.deleteTodo(id);
    return "todo deleted";
}


}
