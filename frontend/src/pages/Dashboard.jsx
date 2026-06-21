import { Link, Navigate } from "react-router-dom";
import "./Dashboard.css";

export default function Dashboard() {

  const token = localStorage.getItem("token");

  if (!token) {
    return <Navigate to="/login" />;
  }

  const handleLogout = () => {
    localStorage.removeItem("token");
    window.location.href = "/login";
  };

  return (
    <>
      <nav className="navbar">
        <h2>PlacementOS</h2>

        <div className="nav-links">
          <Link to="/">Dashboard</Link>
          <Link to="/companies">Companies</Link>
          <Link to="/skills">Skills</Link>
          <Link to="/questions">Questions</Link>

          <button className="logout-btn" onClick={handleLogout}>
            Logout
          </button>
        </div>
      </nav>

      <div className="dashboard">
        <h1>PlacementOS</h1>
        <p>Student Placement Tracker</p>

        <div className="cards">
          <Link to="/companies" className="card">
            <h2>Companies</h2>
            <p>Track Applied Companies</p>
          </Link>

          <Link to="/skills" className="card">
            <h2>Skills</h2>
            <p>Manage Skills</p>
          </Link>

          <Link to="/questions" className="card">
            <h2>Questions</h2>
            <p>Interview Preparation</p>
          </Link>
        </div>
      </div>
    </>
  );
}