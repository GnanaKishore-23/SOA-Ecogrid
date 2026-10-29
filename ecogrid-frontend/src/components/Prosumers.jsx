import React, { useState, useEffect } from 'react';
import API from '../api/axios';

const Prosumers = () => {
  const [prosumers, setProsumers] = useState([]);
  const [form, setForm] = useState({
    name: '',
    energyType: 'SOLAR',
    surplusCapacityKw: '',
    locationGridZone: 'ZONE-A'
  });
  const [msg, setMsg] = useState('');

  const fetchProsumers = async () => {
    try {
      const res = await API.get('/api/prosumers');
      setProsumers(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  useEffect(() => {
    fetchProsumers();
  }, []);

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await API.post('/api/prosumers', form);
      setMsg('Prosumer created successfully!');
      setForm({ name: '', energyType: 'SOLAR', surplusCapacityKw: '', locationGridZone: 'ZONE-A' });
      fetchProsumers();
    } catch (err) {
      setMsg('Failed to create prosumer.');
    }
  };

  return (
    <div className="module-grid">
      <div className="card-container">
        <h3>Register New Prosumer</h3>
        {msg && <div className="info-msg">{msg}</div>}
        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>Name</label>
            <input type="text" value={form.name} onChange={(e) => setForm({ ...form, name: e.target.value })} required />
          </div>
          <div className="form-group">
            <label>Energy Type</label>
            <select value={form.energyType} onChange={(e) => setForm({ ...form, energyType: e.target.value })}>
              <option value="SOLAR">SOLAR</option>
              <option value="WIND">WIND</option>
              <option value="HYDRO">HYDRO</option>
            </select>
          </div>
          <div className="form-group">
            <label>Surplus Capacity (kW)</label>
            <input type="number" step="0.1" value={form.surplusCapacityKw} onChange={(e) => setForm({ ...form, surplusCapacityKw: e.target.value })} required />
          </div>
          <div className="form-group">
            <label>Grid Zone</label>
            <input type="text" value={form.locationGridZone} onChange={(e) => setForm({ ...form, locationGridZone: e.target.value })} required />
          </div>
          <button type="submit" className="primary-btn">Submit Prosumer</button>
        </form>
      </div>

      <div className="card-container">
        <h3>Active Prosumers</h3>
        <table>
          <thead>
            <tr><th>ID</th><th>Name</th><th>Type</th><th>Capacity (kW)</th><th>Zone</th></tr>
          </thead>
          <tbody>
            {prosumers.map((p) => (
              <tr key={p.id}>
                <td>{p.id}</td><td>{p.name}</td><td>{p.energyType}</td><td>{p.surplusCapacityKw}</td><td>{p.locationGridZone}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
};

export default Prosumers;