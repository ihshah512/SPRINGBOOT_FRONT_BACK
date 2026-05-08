import { useCallback, useEffect, useRef, useState } from 'react';
import Login from './components/Login';
import Dashboard from './components/Dashboard';
import Personnel from './components/Personnel';
import AuditInfo from './components/AuditInfo';
import AddPersonnelModal from './components/AddPersonnelModal';
import Toast from './components/Toast';
import { apiFetch } from './api';

const TABS = [
  { id: 'dashboard', label: 'DASHBOARD' },
  { id: 'personnel', label: 'PERSONNEL' },
  { id: 'audit',     label: 'AUDIT LOG' },
];

export default function App() {
  const [auth, setAuth] = useState({ token: null, username: null });
  const [tab, setTab] = useState('dashboard');
  const [personnel, setPersonnel] = useState([]);
  const [loading, setLoading] = useState(false);
  const [modalOpen, setModalOpen] = useState(false);
  const [toast, setToast] = useState({ message: '', type: '', visible: false });
  const toastTimer = useRef(null);

  const showToast = useCallback((message, type = 'success') => {
    setToast({ message, type, visible: true });
    clearTimeout(toastTimer.current);
    toastTimer.current = setTimeout(
      () => setToast((t) => ({ ...t, visible: false })),
      3500
    );
  }, []);

  const logout = useCallback(() => {
    setAuth({ token: null, username: null });
    setPersonnel([]);
    setTab('dashboard');
  }, []);

  const fetchPersonnel = useCallback(async () => {
    if (!auth.token) return;
    setLoading(true);
    try {
      const res = await apiFetch(auth.token, 'GET', '/api/v1/personnel');
      if (res.status === 401) { logout(); return; }
      if (!res.ok) {
        showToast('Failed to load personnel data', 'error');
        return;
      }
      const data = await res.json();
      setPersonnel(data);
    } catch {
      showToast('Network error loading personnel', 'error');
    } finally {
      setLoading(false);
    }
  }, [auth.token, logout, showToast]);

  useEffect(() => {
    if (auth.token) fetchPersonnel();
  }, [auth.token, fetchPersonnel]);

  async function handleUpdateStatus(id, status) {
    try {
      const res = await apiFetch(
        auth.token,
        'PATCH',
        `/api/v1/personnel/${id}/status?status=${encodeURIComponent(status)}`
      );
      if (res.status === 401) { logout(); return; }
      if (res.ok) {
        showToast(`STATUS UPDATED → ${status}`);
        fetchPersonnel();
      } else {
        showToast('Failed to update status', 'error');
      }
    } catch {
      showToast('Network error updating status', 'error');
    }
  }

  async function handleSubmitPersonnel(payload, validationError) {
    if (validationError) {
      showToast(validationError, 'error');
      return;
    }
    try {
      const res = await apiFetch(auth.token, 'POST', '/api/v1/personnel', payload);
      if (res.status === 401) { logout(); return; }
      if (res.ok) {
        showToast('PERSONNEL RECORD CREATED');
        setModalOpen(false);
        fetchPersonnel();
      } else {
        const err = await res.json().catch(() => ({}));
        showToast('ERROR: ' + (err.message || res.status), 'error');
      }
    } catch {
      showToast('Network error creating record', 'error');
    }
  }

  if (!auth.token) {
    return (
      <>
        <Login onLogin={(token, username) => setAuth({ token, username })} />
        <Toast {...toast} />
      </>
    );
  }

  return (
    <div className="app-screen">
      <div className="topbar">
        <div className="topbar-logo">SENTINEL</div>
        <div className="topbar-user">
          OPERATOR: <span className="username">{auth.username?.toUpperCase()}</span>
          &nbsp;|&nbsp;
          <span className="disconnect" onClick={logout}>[ DISCONNECT ]</span>
        </div>
      </div>

      <div className="nav">
        {TABS.map((t) => (
          <div
            key={t.id}
            className={`nav-tab ${tab === t.id ? 'active' : ''}`}
            onClick={() => setTab(t.id)}
          >
            {t.label}
          </div>
        ))}
      </div>

      <div className="content">
        {tab === 'dashboard' && (
          <Dashboard data={personnel} loading={loading} onRefresh={fetchPersonnel} />
        )}
        {tab === 'personnel' && (
          <Personnel
            data={personnel}
            loading={loading}
            onRefresh={fetchPersonnel}
            onAdd={() => setModalOpen(true)}
            onUpdateStatus={handleUpdateStatus}
          />
        )}
        {tab === 'audit' && (
          <AuditInfo
            onInfoClick={() => showToast('Audit log is recorded server-side in PostgreSQL. Query audit_log table.')}
          />
        )}
      </div>

      {modalOpen && (
        <AddPersonnelModal
          onClose={() => setModalOpen(false)}
          onSubmit={handleSubmitPersonnel}
        />
      )}

      <Toast {...toast} />
    </div>
  );
}
