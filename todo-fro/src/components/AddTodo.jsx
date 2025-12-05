import React, { useState } from "react";
import axios from "axios";

function AddTodo({ onRefresh }) {
  const [input, setInput] = useState("");

  const handleAdd = async () => {
    if (input.trim() === "") return;
    try {
      // Save to backend
      await axios.post("http://localhost:8080/api/todos", {
        text: input
      });
      // Refresh list from backend
      onRefresh();
      setInput(""); // clear input field
    } catch (error) {
      console.error("Failed to add todo:", error);
    }
  };

  return (
    <div className="add-todo">
      <input
        type="text"
        value={input}
        placeholder="Enter todo"
        onChange={(e) => setInput(e.target.value)}
      />
      <button onClick={handleAdd}>Add</button>
    </div>
  );
}
export default AddTodo;
