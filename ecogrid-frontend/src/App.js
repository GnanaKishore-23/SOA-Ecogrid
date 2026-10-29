import React, { useState } from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import Navbar from './components/Navbar.jsx';
import Login from './components/Login.jsx';
import Prosumers from './components/Prosumers.jsx';
import Telemetry from './components/Telemetry.jsx';
import Matching from './components/Matching.jsx';
import Settlement from './components/Settlement.jsx';
import './App.css';

function App() {
  const [token, setToken] = useState(localStorage.getItem('token'));

  return (
    <Router>
      <div className="app-container">
        <Navbar token={token} setToken={setToken} />
        <div className="main-content">
          <Routes>
            <Route path="/login" element={<Login setToken={setToken} />} />
            <Route path="/prosumers" element={token ? <Prosumers /> : <Navigate to="/login" />} />
            <Route path="/telemetry" element={token ? <Telemetry /> : <Navigate to="/login" />} />
            <Route path="/matching" element={token ? <Matching /> : <Navigate to="/login" />} />
            <Route path="/settlement" element={token ? <Settlement /> : <Navigate to="/login" />} />
            <Route path="*" element={<Navigate to={token ? "/prosumers" : "/login"} />} />
          </Routes>
        </div>
      </div>
    </Router>
  );
}

export default App;