import { useState } from "react";
import { estimateTask } from "../api/api";

const EstimateForm = ({ taskId }) => {
  const [days, setDays] = useState("");

  const submit = async () => {
    await estimateTask(taskId, parseFloat(days));
    window.location.reload();
  };

  return (
    <div style={styles.formGroup}>
      <label>Estimated Days</label>
      <input
        type="number"
        step="0.01"
        style={styles.input}
        onChange={e => setDays(e.target.value)}
      />
      <button style={styles.button} onClick={submit}>
        Estimate
      </button>
    </div>
  );
};

const styles = {
  formGroup: {
    display: "flex",
    flexDirection: "column",
    marginBottom: "12px",
    gap: "8px"
  },
  input: {
    padding: "10px",
    borderRadius: "6px",
    border: "1px solid #d1d5db"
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

export default EstimateForm;
