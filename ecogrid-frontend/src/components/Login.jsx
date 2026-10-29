import React, { useState } from 'react';
import API from '../api/axios';
import { useNavigate } from 'react-router-dom';

const Login = ({ setToken }) => {
  const [isRegister, setIsRegister] = useState(false);
  const [formData, setFormData] = useState({
    username: '',
    email: '',
    password: '',
    fullName: '',
    phone: '',
    gridZone: 'ZONE-A'
  });
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setSuccess('');

    if (isRegister) {
      try {
        await API.post('/api/auth/register', formData);
        setSuccess('Account created! User stored in ecogrid_auth database.');
        setIsRegister(false);
      } catch (err) {
        console.error("Registration Error Details:", err);
        // Extract exact backend error or response message
        const serverDetail = err.response?.data?.error 
          || err.response?.data?.message 
          || (err.response?.status ? `HTTP ${err.response.status}: ${err.response.statusText}` : err.message);
        setError(`Registration failed: ${serverDetail}`);
      }
    } else {
      try {
        const res = await API.post('/api/auth/login', {
          username: formData.username,
          password: formData.password
        });
        const token = res.data.token;
        localStorage.setItem('token', token);
        localStorage.setItem('user', JSON.stringify(res.data.user));
        setToken(token);
        navigate('/prosumers');
      } catch (err) {
        setError('Invalid credentials or authentication failure.');
      }
    }
  };

  return (
    <div className="card-container" style={{ maxWidth: '480px', margin: '2rem auto' }}>
      <h2>{isRegister ? '📝 Register EcoGrid User' : '🔑 EcoGrid Login'}</h2>
      
      {error && <div className="error-msg">{error}</div>}
      {success && <div className="info-msg">{success}</div>}

      <form onSubmit={handleSubmit}>
        <div className="form-group">
          <label>Username</label>
          <input 
            type="text" 
            value={formData.username} 
            onChange={(e) => setFormData({ ...formData, username: e.target.value })} 
            required 
          />
        </div>

        {isRegister && (
          <>
            <div className="form-group">
              <label>Full Name</label>
              <input 
                type="text" 
                value={formData.fullName} 
                onChange={(e) => setFormData({ ...formData, fullName: e.target.value })} 
                required 
              />
            </div>
            <div className="form-group">
              <label>Email</label>
              <input 
                type="email" 
                value={formData.email} 
                onChange={(e) => setFormData({ ...formData, email: e.target.value })} 
                required 
              />
            </div>
            <div className="form-group">
              <label>Phone Number</label>
              <input 
                type="text" 
                value={formData.phone} 
                onChange={(e) => setFormData({ ...formData, phone: e.target.value })} 
                required 
              />
            </div>
            <div className="form-group">
              <label>Grid Zone</label>
              <input 
                type="text" 
                value={formData.gridZone} 
                onChange={(e) => setFormData({ ...formData, gridZone: e.target.value })} 
                required 
              />
            </div>
          </>
        )}

        <div className="form-group">
          <label>Password</label>
          <input 
            type="password" 
            value={formData.password} 
            onChange={(e) => setFormData({ ...formData, password: e.target.value })} 
            required 
          />
        </div>

        <button type="submit" className="primary-btn">
          {isRegister ? 'Register & Store in DB' : 'Authenticate'}
        </button>
      </form>

      <div style={{ marginTop: '1rem', textAlign: 'center' }}>
        <button 
          type="button" 
          onClick={() => { setIsRegister(!isRegister); setError(''); setSuccess(''); }}
          style={{ background: 'none', border: 'none', color: '#10b981', cursor: 'pointer', fontWeight: 'bold' }}
        >
          {isRegister ? 'Already have an account? Log In' : "Don't have an account? Register Here"}
        </button>
      </div>
    </div>
  );
};

export default Login;