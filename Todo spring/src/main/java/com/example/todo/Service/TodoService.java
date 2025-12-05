package com.example.todo.Service;

import com.example.todo.Model.Todo;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class TodoService {

    private List<Todo> todos = new ArrayList<>();
    private int currentId = 1;

    public List<Todo> getAll() {
        return todos;
    }

    public Todo add(String text) {
        Todo todo = new Todo(currentId++, text);
        todos.add(todo);
        return todo;
    }

    public Todo markDone(int id) {
        for (Todo t : todos) {
            if (t.getId() == id) {
                t.markDone();
                return t;
            }
        }
        return null;
    }
    public void deleteTodo(int id) {
    todos.removeIf(todo -> todo.getId() == id);
}
public Todo updateStatus(int id, String status) {
    for (Todo t : todos) {
        if (t.getId() == id) {
            t.setStatus(status);  // uses setStatus in Todo model
            return t;
        }
    }
    return null;
}


}
