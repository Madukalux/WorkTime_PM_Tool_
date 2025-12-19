import { useState } from "react";
import { login } from "../api/api";
import { useNavigate } from "react-router-dom";
import "./Login.css";

const Login = () => {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const navigate = useNavigate();

  const handleLogin = async () => {
    try {
      const res = await login({ username, password });
      localStorage.setItem("user", JSON.stringify(res.data));

      if (res.data.role === "PM") navigate("/pm");
      else navigate("/engineer");
    } catch {
      alert("Invalid credentials");
    }
  };

  return (
    <div className="login-page">
      {/* Left panel */}
      <div className="login-left">
        <h1>Working Time Estimator</h1>
        <p>
          Plan, estimate, and manage engineering work accurately using
          company-defined working hours and holidays.
        </p>
      </div>

      {/* Right panel */}
      <div className="login-right">
        <div className="login-box">
          <h2>Sign In</h2>

          <input
            placeholder="Username"
            onChange={(e) => setUsername(e.target.value)}
          />

          <input
            type="password"
            placeholder="Password"
            onChange={(e) => setPassword(e.target.value)}
          />

          <button onClick={handleLogin}>Login</button>
        </div>
      </div>
    </div>
  );
};

export default Login;
