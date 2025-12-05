import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.*;

/**
 * Simple console ToDo application.
 * Save this file as TodoApp.java
 */
public class TodoApp {
    // A small class to represent a single todo item
    static class Todo implements Serializable {
        private static final long serialVersionUID = 1L;
        private String text;
        private boolean done;

        public Todo(String text) {
            this.text = text;
            this.done = false;
        }

        public String getText() { return text; }
        public boolean isDone() { return done; }

        public void setDone(boolean done) { this.done = done; }

        @Override
        public String toString() {
            return (done ? "[x] " : "[ ] ") + text;
        }
        
    }
 
    private List<Todo> todos;
    private Scanner scanner;
    private final String DATA_FILE = "todos.dat";

    public TodoApp() {
        todos = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    // Start the app loop
    public void start() {
        loadTodos();
        while (true) {
            showMenu();
            String choice = scanner.nextLine().trim();
            if (choice.equals("1")) addTodo();
            else if (choice.equals("2")) listTodos();
            else if (choice.equals("3")) markDone();
            else if (choice.equals("4")) deleteTodo();
            else if (choice.equals("5")) { saveTodos(); System.out.println("Goodbye!"); break; }
            else System.out.println("Invalid choice. Try again.");
        }
        System.out.println("Reached X, value = " );
    }

    private void showMenu() {
        System.out.println("\n=== TODO APP ===");
        System.out.println("1) Add todo");
        System.out.println("2) List todos");
        System.out.println("3) Mark todo done");
        System.out.println("4) Delete todo");
        System.out.println("5) Save & Exit");
        System.out.print("Choose: ");
    }

    private void addTodo() {
        System.out.print("Enter todo text: ");
        String text = scanner.nextLine().trim();
        if (text.isEmpty()) {
            System.out.println("Cannot add empty todo.");
            return;
        }
        todos.add(new Todo(text));
        System.out.println("Added.");
         System.out.println("addTask() called with: " + text);
    }

    private void listTodos() {
        if (todos.isEmpty()) {
            System.out.println("No todos yet!");
            return;
        }
        System.out.println("\nYour todos:");
        for (int i = 0; i < todos.size(); i++) {
            System.out.println((i + 1) + ". " + todos.get(i).toString());
        }
    }

    private void markDone() {
        listTodos();
        if (todos.isEmpty()) return;
        System.out.print("Enter number to mark done: ");
        String line = scanner.nextLine().trim();
        try {
            int idx = Integer.parseInt(line) - 1;
            if (idx < 0 || idx >= todos.size()) {
                System.out.println("Invalid number.");
                return;
            }
            todos.get(idx).setDone(true);
            System.out.println("Marked done.");
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    private void deleteTodo() {
        listTodos();
        if (todos.isEmpty()) return;
        System.out.print("Enter number to delete: ");
        String line = scanner.nextLine().trim();
        try {
            int idx = Integer.parseInt(line) - 1;
            if (idx < 0 || idx >= todos.size()) {
                System.out.println("Invalid number.");
                return;
            }
            todos.remove(idx);
            System.out.println("Deleted.");
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    // Save todos to a file (simple serialization)
    private void saveTodos() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            out.writeObject(todos);
            System.out.println("Saved " + todos.size() + " todos.");
        } catch (IOException e) {
            System.out.println("Failed to save: " + e.getMessage());
        }
    }

    // Load todos from file
    @SuppressWarnings("unchecked")
    private void loadTodos() {
        File f = new File(DATA_FILE);
        if (!f.exists()) {
            return; // nothing to load
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) {
            Object obj = in.readObject();
            if (obj instanceof List) {
                todos = (List<Todo>) obj;
                System.out.println("Loaded " + todos.size() + " todos.");
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Failed to load todos: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        TodoApp app = new TodoApp();
        app.start();
    }
}
