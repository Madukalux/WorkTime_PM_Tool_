import { useState } from "react";
import { calculateEndDate } from "../api/api";

const CalculateEndDateForm = ({ taskId }) => {
  const [start, setStart] = useState("");

  const submit = async () => {
    await calculateEndDate(taskId, start);
    window.location.reload();
  };

  return (
    <div style={styles.formGroup}>
      <label>Start Date & Time</label>
      <input
        type="datetime-local"
        style={styles.input}
        onChange={e => setStart(e.target.value)}
      />
      <button style={styles.button} onClick={submit}>
        Calculate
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

export default CalculateEndDateForm;
