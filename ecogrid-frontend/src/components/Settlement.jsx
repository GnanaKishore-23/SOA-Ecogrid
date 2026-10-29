import React, { useState, useEffect } from 'react';
import API from '../api/axios';

const Settlement = () => {
  const [clearData, setClearData] = useState({ orderId: '', totalAmount: '' });
  const [ledger, setLedger] = useState([]);
  const [msg, setMsg] = useState('');

  const fetchLedger = async () => {
    try {
      const res = await API.get('/api/settlement/ledger');
      setLedger(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  useEffect(() => {
    fetchLedger();
  }, []);

  const handleClear = async (e) => {
    e.preventDefault();
    try {
      await API.post('/api/settlement/clear', clearData);
      setMsg('Settlement cleared successfully!');
      setClearData({ orderId: '', totalAmount: '' });
      fetchLedger();
    } catch (err) {
      setMsg('Failed to clear settlement.');
    }
  };

  return (
    <div className="module-grid">
      <div className="card-container">
        <h3>💳 Financial Clearing</h3>
        {msg && <div className="info-msg">{msg}</div>}
        <form onSubmit={handleClear}>
          <div className="form-group">
            <label>Order ID</label>
            <input type="number" value={clearData.orderId} onChange={(e) => setClearData({ ...clearData, orderId: e.target.value })} required />
          </div>
          <div className="form-group">
            <label>Total Amount ($)</label>
            <input type="number" step="0.001" value={clearData.totalAmount} onChange={(e) => setClearData({ ...clearData, totalAmount: e.target.value })} required />
          </div>
          <button type="submit" className="primary-btn">Execute Settlement</button>
        </form>
      </div>

      <div className="card-container">
        <h3>📊 Settlement Ledger</h3>
        <table>
          <thead>
            <tr><th>Settlement ID</th><th>Order ID</th><th>Total Amount ($)</th><th>Timestamp</th></tr>
          </thead>
          <tbody>
            {ledger.map((item, idx) => (
              <tr key={idx}>
                <td>{item.id || idx + 1}</td>
                <td>{item.orderId}</td>
                <td>${item.totalAmount}</td>
                <td>{item.timestamp || 'N/A'}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
};

export default Settlement;