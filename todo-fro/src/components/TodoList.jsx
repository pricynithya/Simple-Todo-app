import React from "react";
import axios from "axios";

function TodoList({ todos, onRefresh }) {
  const handleDelete = async (id) => {
    try {
      await axios.delete(`http://localhost:8080/api/todos/${id}`);
      onRefresh();
    } catch (error) {
      console.error("Failed to delete todo:", error);
    }
  };

  const handleStatusChange = async (todo, newStatus) => {
    try {
      await axios.put(`http://localhost:8080/api/todos/${todo.id}`, {
        ...todo,
        status: newStatus
      });
      onRefresh();
      if (newStatus === "DONE") {
        alert("🎉 Yahooo!! You completed your task. Great job!");
      } else {
        alert("💡 Keep going! Completing this task will boost your productivity today.");
      }
    } catch (error) {
      console.error("Failed to update todo:", error);
    }
  };
  console.log('todos array in TodoList:', todos);


  return (
    <ul className="todo-list">
      {todos.map(todo => (
        // AFTER
       <li key={todo.id} className="todo-item">
  <span>Todo: {todo.text}</span>
  <select
    value={todo.status}
    onChange={(e) => handleStatusChange(todo, e.target.value)}
    className="status-select"
  >
    <option value="NOT_DONE">⏳ Not done</option>
    <option value="DONE">✅ Done</option>
  </select>
  <button
    style={{ marginLeft: "10px" }}
    onClick={() => handleDelete(todo.id)}
  >
    Delete
  </button>
</li>


      ))}
    </ul>
  );
}
export default TodoList;
