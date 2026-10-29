import React, { useState } from 'react';
import API from '../api/axios';

const Telemetry = () => {
  const [telemetry, setTelemetry] = useState({ prosumerId: '', generatedKwh: '', consumedKwh: '' });
  const [msg, setMsg] = useState('');

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await API.post('/api/telemetry', telemetry);
      setMsg('Telemetry reading logged successfully!');
      setTelemetry({ prosumerId: '', generatedKwh: '', consumedKwh: '' });
    } catch (err) {
      setMsg('Error logging telemetry data.');
    }
  };

  return (
    <div className="card-container">
      <h3>📡 Smart Meter Telemetry Log</h3>
      {msg && <div className="info-msg">{msg}</div>}
      <form onSubmit={handleSubmit}>
        <div className="form-group">
          <label>Prosumer ID</label>
          <input type="number" value={telemetry.prosumerId} onChange={(e) => setTelemetry({ ...telemetry, prosumerId: e.target.value })} required />
        </div>
        <div className="form-group">
          <label>Generated kWh</label>
          <input type="number" step="0.1" value={telemetry.generatedKwh} onChange={(e) => setTelemetry({ ...telemetry, generatedKwh: e.target.value })} required />
        </div>
        <div className="form-group">
          <label>Consumed kWh</label>
          <input type="number" step="0.1" value={telemetry.consumedKwh} onChange={(e) => setTelemetry({ ...telemetry, consumedKwh: e.target.value })} required />
        </div>
        <button type="submit" className="primary-btn">Post Telemetry Reading</button>
      </form>
    </div>
  );
};

export default Telemetry;