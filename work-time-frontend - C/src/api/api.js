import axios from "axios";

const API = axios.create({
  baseURL: import.meta.env.VITE_API_URL || "http://localhost:8080",
});

// ===== AUTH =====
export const login = (data) => API.post("/auth/login", data);
export const register = (data) => API.post("/auth/register", data);

// ===== TASKS =====
export const getTasks = () => API.get("/tasks");

export const createTask = (data) => API.post("/tasks", data);

export const estimateTask = (id, estimateDays) =>
  API.patch(`/tasks/${id}/estimate`, { estimateDays });

export const calculateEndDate = (id, startDateTime) =>
  API.post(`/tasks/${id}/calculate-end-date`, { startDateTime });

export default API;
