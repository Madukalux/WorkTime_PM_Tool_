import CreateTask from "../components/CreateTask";
import TaskList from "../components/TaskList";
import "./PMDashboard.css";

const PMDashboard = () => {
  return (
    <div className="pm-page">
      {/* Header */}
      <header className="pm-header">
        <h1>PM Dashboard</h1>
        <span>Working Time Estimator</span>
      </header>

      {/* Content */}
      <div className="pm-content">
        <div className="pm-card">
          <h2>Create Task</h2>
          <CreateTask />
        </div>

        <div className="pm-card">
          <h2>Tasks</h2>
          <TaskList showEstimate={false} showCalculate={true} />
        </div>
      </div>
    </div>
  );
};

export default PMDashboard;
