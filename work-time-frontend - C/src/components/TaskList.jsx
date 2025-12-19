import { useEffect, useState } from "react";
import { getTasks } from "../api/api";
import EstimateForm from "./EstimateForm";
import CalculateEndDateForm from "./CalculateEndDateForm";

const TaskList = ({ showEstimate, showCalculate }) => {
  const [tasks, setTasks] = useState([]);
  const user = JSON.parse(localStorage.getItem("user"));

  useEffect(() => {
    getTasks().then(res => {
      if (user.role === "ENGINEER") {
        setTasks(res.data.filter(t => t.engineerId === user.username));
      } else {
        setTasks(res.data);
      }
    });
  }, []);

  return (
    <div style={styles.container}>
      {tasks.map(task => (
        <div key={task.id} style={styles.card}>
          <div style={styles.header}>
            <h4 style={styles.heading}>{task.title}</h4>
            <span style={styles.badge}>{task.engineerId}</span>
          </div>

          <p style={styles.description}>{task.description}</p>

          <div style={styles.meta}>
            <span>Estimate: {task.estimateDays ?? "-"}</span>
            <span>Start: {task.startDateTime ?? "-"}</span>
            <span>End: {task.endDateTime ?? "-"}</span>
          </div>

          <div style={styles.actions}>
            {showEstimate && <EstimateForm taskId={task.id} buttonStyle={styles.button} />}
            {showCalculate && <CalculateEndDateForm taskId={task.id} buttonStyle={styles.button} />}
          </div>
        </div>
      ))}
    </div>
  );
};

const styles = {
  container: {
    display: "flex",
    flexDirection: "column",
    gap: "24px"
  },
  card: {
    background: "#ffffff",
    padding: "20px",
    borderRadius: "10px",
    boxShadow: "0 4px 10px rgba(0,0,0,0.08)",
    maxWidth: "600px"
  },
  header: {
    display: "flex",
    justifyContent: "space-between",
    alignItems: "center",
    marginBottom: "10px"
  },
  heading: {
    margin: 0
  },
  badge: {
    background: "#e0f2fe",
    color: "#0369a1",
    padding: "4px 8px",
    borderRadius: "6px",
    fontSize: "12px"
  },
  description: {
    marginBottom: "14px",
    color: "#374151"
  },
  meta: {
    display: "flex",
    flexDirection: "column",
    gap: "6px",
    fontSize: "14px",
    color: "#6b7280",
    marginBottom: "14px"
  },
  actions: {
    display: "flex",
    gap: "10px"
  },
  button: {
    padding: "10px",
    borderRadius: "6px",
    border: "none",
    backgroundColor: "#2563eb",
    color: "white",
    fontWeight: "500",
    cursor: "pointer"
  }
};

export default TaskList;
