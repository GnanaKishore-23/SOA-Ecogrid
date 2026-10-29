import axios from 'axios';

const API = axios.create({
  baseURL: 'http://localhost:8080',
});

// Intercepts every outgoing request and attaches the JWT Bearer token
API.interceptors.request.use((config) => {
  const token = localStorage.getItem('token');
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

export default API;