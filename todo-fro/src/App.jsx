import React, { useState, useEffect } from "react";
import axios from "axios";
import TodoList from "./components/TodoList.jsx";
import AddTodo from "./components/AddTodo.jsx";
import "./App.css";

function App() {
  const [todos, setTodos] = useState([]);

  // Fetch todos from backend
  const fetchTodos = async () => {
    try {
      const response = await axios.get("http://localhost:8080/api/todos");
      setTodos(response.data);
    } catch (error) {
      console.error("Failed to fetch todos:", error);
    }
  };

  useEffect(() => {
    fetchTodos();
  }, []);

  // Refresh todos after any mutation
  const refreshTodos = () => fetchTodos();

  return (
    <div className="app">
      <h1 className="title">My Stylish ToDo App</h1>
      <AddTodo onRefresh={refreshTodos} />
      <TodoList todos={todos} onRefresh={refreshTodos} />
    </div>
  );
}
export default App;
