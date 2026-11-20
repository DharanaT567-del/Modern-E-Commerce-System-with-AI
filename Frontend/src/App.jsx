import { createRoot } from "react-dom/client";
import App from "./App.jsx";
import "./index.css";
import Home from "../Homepage/Home.jsx";

createRoot(document.getElementById("root")).render(
  <>
  <App />
  <Home />
  </>
);