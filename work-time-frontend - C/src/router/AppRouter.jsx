import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom";
import Login from "../pages/Login";
import PMDashboard from "../pages/PMDashboard";
import EngineerDashboard from "../pages/EngineerDashboard";

const AppRouter = () => {
  const user = JSON.parse(localStorage.getItem("user"));

  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Login />} />

        <Route
          path="/pm"
          element={
            user?.role === "PM" ? <PMDashboard /> : <Navigate to="/" />
          }
        />

        <Route
          path="/engineer"
          element={
            user?.role === "ENGINEER" ? <EngineerDashboard /> : <Navigate to="/" />
          }
        />
      </Routes>
    </BrowserRouter>
  );
};

export default AppRouter;
