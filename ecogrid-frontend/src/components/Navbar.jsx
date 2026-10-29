import React from 'react';
import { Link, useNavigate } from 'react-router-dom';

const Navbar = ({ token, setToken }) => {
  const navigate = useNavigate();

  const handleLogout = () => {
    localStorage.removeItem('token');
    setToken(null);
    navigate('/login');
  };

  return (
    <nav className="navbar">
      <div className="nav-brand">⚡ EcoGrid Platform</div>
      {token && (
        <div className="nav-links">
          <Link to="/prosumers">Prosumers</Link>
          <Link to="/telemetry">Telemetry</Link>
          <Link to="/matching">P2P Matching</Link>
          <Link to="/settlement">Settlement</Link>
          <button className="logout-btn" onClick={handleLogout}>Logout</button>
        </div>
      )}
    </nav>
  );
};

export default Navbar;