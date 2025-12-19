import { useState } from "react";
import { createTask } from "../api/api";

const CreateTask = () => {
  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");
  const [engineerId, setEngineerId] = useState("");

  const submit = async () => {
    await createTask({ title, description, engineerId });
    window.location.reload();
  };

  return (
    <div style={styles.card}>
      <h3 style={styles.heading}>Create New Task</h3>

      <div style={styles.formGroup}>
        <label>Task Title</label>
        <input
          style={styles.input}
          placeholder="Enter task title"
          onChange={e => setTitle(e.target.value)}
        />
      </div>

      <div style={styles.formGroup}>
        <label>Engineer Username</label>
        <input
          style={styles.input}
          placeholder="Assign engineer"
          onChange={e => setEngineerId(e.target.value)}
        />
      </div>

      <div style={styles.formGroup}>
        <label>Description</label>
        <textarea
          style={styles.textarea}
          placeholder="Task description"
          onChange={e => setDescription(e.target.value)}
        />
      </div>

      <button style={styles.button} onClick={submit}>
        Create Task
      </button>
    </div>
  );
};

const styles = {
  card: {
    background: "#ffffff",
    padding: "20px",
    borderRadius: "10px",
    marginBottom: "24px",
    boxShadow: "0 4px 10px rgba(0,0,0,0.08)",
    maxWidth: "600px"
  },
  heading: {
    marginBottom: "16px"
  },
  formGroup: {
    display: "flex",
    flexDirection: "column",
    marginBottom: "14px"
  },
  input: {
    padding: "10px",
    borderRadius: "6px",
    border: "1px solid #d1d5db"
  },
  textarea: {
    padding: "10px",
    borderRadius: "6px",
    border: "1px solid #d1d5db",
    minHeight: "80px"
  },
  button: {
    marginTop: "10px",
    padding: "10px",
    borderRadius: "6px",
    border: "none",
    backgroundColor: "#2563eb",
    color: "white",
    fontWeight: "500"
  }
};

export default CreateTask;
