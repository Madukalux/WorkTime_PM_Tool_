import TaskList from "../components/TaskList";

const EngineerDashboard = () => {
  return (
    <div style={styles.container}>
      <h1 style={styles.heading}>Engineer Dashboard</h1>
      <TaskList showEstimate={true} showCalculate={false} />
    </div>
  );
};

const styles = {
  container: {
    display: "flex",
    flexDirection: "column",
    gap: "24px"
  },
  heading: {
    marginBottom: "16px"
  }
};

export default EngineerDashboard;
