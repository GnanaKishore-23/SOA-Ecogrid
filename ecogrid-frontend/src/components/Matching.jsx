import React, { useState } from 'react';
import API from '../api/axios';

const Matching = () => {
  const [order, setOrder] = useState({ sellerId: '', energyKwh: '', pricePerKwh: '' });
  const [matchData, setMatchData] = useState({ orderId: '', buyerId: '' });
  const [msg, setMsg] = useState('');

  const handleCreateOrder = async (e) => {
    e.preventDefault();
    try {
      const res = await API.post('/api/matching/order', order);
      setMsg(`Trade Order created! Order ID: ${res.data.id || 1}`);
      setOrder({ sellerId: '', energyKwh: '', pricePerKwh: '' });
    } catch (err) {
      setMsg('Failed to post trade order.');
    }
  };

  const handleMatchOrder = async (e) => {
    e.preventDefault();
    try {
      await API.put(`/api/matching/order/${matchData.orderId}/match?buyerId=${matchData.buyerId}`);
      setMsg(`Order #${matchData.orderId} successfully matched with Buyer #${matchData.buyerId}!`);
      setMatchData({ orderId: '', buyerId: '' });
    } catch (err) {
      setMsg('Failed to match order.');
    }
  };

  return (
    <div className="module-grid">
      <div className="card-container">
        <h3>1. Create P2P Energy Order</h3>
        <form onSubmit={handleCreateOrder}>
          <div className="form-group">
            <label>Seller ID</label>
            <input type="number" value={order.sellerId} onChange={(e) => setOrder({ ...order, sellerId: e.target.value })} required />
          </div>
          <div className="form-group">
            <label>Energy (kWh)</label>
            <input type="number" step="0.1" value={order.energyKwh} onChange={(e) => setOrder({ ...order, energyKwh: e.target.value })} required />
          </div>
          <div className="form-group">
            <label>Price / kWh ($)</label>
            <input type="number" step="0.01" value={order.pricePerKwh} onChange={(e) => setOrder({ ...order, pricePerKwh: e.target.value })} required />
          </div>
          <button type="submit" className="primary-btn">Post Order</button>
        </form>
      </div>

      <div className="card-container">
        <h3>2. Match Order with Buyer</h3>
        {msg && <div className="info-msg">{msg}</div>}
        <form onSubmit={handleMatchOrder}>
          <div className="form-group">
            <label>Order ID</label>
            <input type="number" value={matchData.orderId} onChange={(e) => setMatchData({ ...matchData, orderId: e.target.value })} required />
          </div>
          <div className="form-group">
            <label>Buyer ID</label>
            <input type="number" value={matchData.buyerId} onChange={(e) => setMatchData({ ...matchData, buyerId: e.target.value })} required />
          </div>
          <button type="submit" className="primary-btn">Execute Match</button>
        </form>
      </div>
    </div>
  );
};

export default Matching;