import { useState } from 'react';
import { login as loginApi } from '../api';

export default function Login({ onLogin }) {
  const [username, setUsername] = useState('admin');
  const [password, setPassword] = useState('Admin@Sentinel123');
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  async function handleSubmit(e) {
    e?.preventDefault();
    setError('');
    setLoading(true);
    try {
      const res = await loginApi(username.trim(), password);
      if (!res.ok) {
        const body = await res.json().catch(() => ({}));
        setError('> ' + (body.message || 'AUTHENTICATION FAILED'));
        return;
      }
      const data = await res.json();
      onLogin(data.token, data.username);
    } catch {
      setError('> CANNOT REACH SERVER - IS THE BACKEND RUNNING?');
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="login-screen">
      <form className="login-box" onSubmit={handleSubmit}>
        <div className="logo">SENTINEL</div>
        <div className="logo-sub">PERSONNEL COMMAND INTERFACE</div>

        <label className="field-label">OPERATOR ID</label>
        <input
          type="text"
          value={username}
          onChange={(e) => setUsername(e.target.value)}
          placeholder="username"
          autoComplete="off"
        />

        <label className="field-label">ACCESS CODE</label>
        <input
          type="password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          placeholder="••••••••••"
        />

        <button className="btn" type="submit" disabled={loading}>
          {loading ? '> AUTHENTICATING...' : '> AUTHENTICATE'}
        </button>
        <div className="login-error">{error}</div>
      </form>
    </div>
  );
}
