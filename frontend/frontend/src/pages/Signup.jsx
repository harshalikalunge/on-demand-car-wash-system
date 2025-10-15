import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';

export default function Signup() {
  const [username, setUsername] = useState('');
  const [email, setEmail] = useState('');
  const [phone, setPhone] = useState('');
  const [password, setPassword] = useState('');
  const [role, setRole] = useState('CUSTOMER');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const navigate = useNavigate();

  const validate = () => {
    if (!username || username.length < 3) return 'Username must be at least 3 characters.';
    if (!email || !/^[^@]+@[^@]+\.[^@]+$/.test(email)) return 'Invalid email.';
    if (!phone || !/^\+?[0-9]{10,15}$/.test(phone)) return 'Phone must be 10-15 digits.';
    if (!password || password.length < 6) return 'Password must be at least 6 characters.';
    if (!role) return 'Role is required.';
    return '';
  };

  const handleSignup = async (e) => {
    e.preventDefault();
    setError('');
    const validationError = validate();
    if (validationError) { setError(validationError); return; }
    setLoading(true);
    try {
      const res = await fetch('/api/users', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, email, phone, password, role })
      });
      if (res.ok) {
        alert('Signup successful!');
        navigate('/login');
      } else {
        const text = await res.text();
        let message = 'Signup failed.';
        try { message = JSON.parse(text).message || message; } catch {}
        setError(message);
      }
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container" style={{maxWidth:420, margin:'40px auto'}}>
      <h2 style={{color:'#2563eb'}}>Sign Up</h2>
      <form onSubmit={handleSignup} className="card rounded p-6 mt-4" style={{boxShadow:'0 4px 24px rgba(0,0,0,0.08)'}}>
        <input className="input" placeholder="Username" value={username} onChange={e => setUsername(e.target.value)} />
        <input className="input mt-2" type="email" placeholder="Email" value={email} onChange={e => setEmail(e.target.value)} />
        <input className="input mt-2" placeholder="Phone (+1234567890)" value={phone} onChange={e => setPhone(e.target.value)} />
        <input className="input mt-2" type="password" placeholder="Password" value={password} onChange={e => setPassword(e.target.value)} />
        <select className="input mt-2" value={role} onChange={e => setRole(e.target.value)}>
          <option value="CUSTOMER">Customer</option>
          <option value="WASHER">Washer</option>
          <option value="ADMIN">Admin</option>
        </select>
        {error && <div className="mt-2" style={{color:'#b91c1c', fontWeight:500}}>{error}</div>}
        <button className="button mt-4" disabled={loading}>{loading ? 'Signing up...' : 'Sign Up'}</button>
      </form>
    </div>
  );
}
