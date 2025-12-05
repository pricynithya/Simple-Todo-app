package com.example.todo.Model;

public class Todo {
    private int id;
    private String text;
    private boolean done;

    public Todo(int id, String text) {
        this.id = id;
        this.text = text;
        this.done = false;
    }

    public int getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    // Expose a status string for the frontend
    public String getStatus() {
        return done ? "DONE" : "NOT_DONE";
    }

    public void setStatus(String status) {
        this.done = "DONE".equalsIgnoreCase(status);
    }

    public void markDone() {
        this.done = true;
    }
    
}
