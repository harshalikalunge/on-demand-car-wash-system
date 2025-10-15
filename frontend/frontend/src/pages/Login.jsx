import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';

export default function Login() {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const navigate = useNavigate();

  const handleLogin = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);
    try {
      const res = await fetch('/api/auth/login', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, password })
      });
      const data = await res.json();
      if (res.ok && data.token && data.role) {
        // Save token if needed
        localStorage.setItem('auth_token', data.token);
        // Redirect based on role
        if (data.role === 'ADMIN') navigate('/admin');
        else if (data.role === 'WASHER') navigate('/washer');
        else navigate('/user');
      } else {
        setError(data.message || 'Login failed.');
      }
    } catch {
      setError('Login failed.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container" style={{maxWidth:420, margin:'40px auto'}}>
      <h2 style={{color:'#2563eb'}}>Login</h2>
      <form onSubmit={handleLogin} className="card rounded p-6 mt-4" style={{boxShadow:'0 4px 24px rgba(0,0,0,0.08)'}}>
        <input className="input" placeholder="Username" value={username} onChange={e => setUsername(e.target.value)} />
        <input className="input mt-2" type="password" placeholder="Password" value={password} onChange={e => setPassword(e.target.value)} />
        {error && <div className="mt-2" style={{color:'#b91c1c', fontWeight:500}}>{error}</div>}
        <button className="button mt-4" disabled={loading}>{loading ? 'Logging in...' : 'Login'}</button>
      </form>
    </div>
  );
}
