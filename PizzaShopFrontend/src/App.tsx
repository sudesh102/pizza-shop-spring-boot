import { useCallback, useEffect, useState } from 'react';
import './App.css';
import * as api from './api';
import type { Customer, Pizza } from './types';

const STORAGE_KEY = 'pizzashop_customer';

function loadStoredCustomer(): Customer | null {
  try {
    const raw = sessionStorage.getItem(STORAGE_KEY);
    if (!raw) {
      return null;
    }
    return JSON.parse(raw) as Customer;
  } catch {
    return null;
  }
}

function saveCustomer(c: Customer | null) {
  if (c) {
    sessionStorage.setItem(STORAGE_KEY, JSON.stringify(c));
  } else {
    sessionStorage.removeItem(STORAGE_KEY);
  }
}

export default function App() {
  const [customer, setCustomer] = useState<Customer | null>(null);
  const [authTab, setAuthTab] = useState<'login' | 'register'>('login');

  const [loginEmail, setLoginEmail] = useState('');
  const [loginPass, setLoginPass] = useState('');

  const [regName, setRegName] = useState('');
  const [regEmail, setRegEmail] = useState('');
  const [regPass, setRegPass] = useState('');
  const [regMobile, setRegMobile] = useState('');

  const [menu, setMenu] = useState<Pizza[]>([]);
  const [history, setHistory] = useState<Pizza[]>([]);
  const [orderMid, setOrderMid] = useState('');

  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState<{ type: 'error' | 'success'; text: string } | null>(null);

  useEffect(() => {
    setCustomer(loadStoredCustomer());
  }, []);

  const showError = useCallback((text: string) => {
    setMessage({ type: 'error', text });
  }, []);

  const showSuccess = useCallback((text: string) => {
    setMessage({ type: 'success', text });
  }, []);

  const handleLogin = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setMessage(null);
    try {
      const c = await api.login({ email: loginEmail, password: loginPass });
      setCustomer(c);
      saveCustomer(c);
      showSuccess(`Welcome back, ${c.name}.`);
    } catch (err) {
      showError(err instanceof Error ? err.message : 'Login failed');
    } finally {
      setLoading(false);
    }
  };

  const handleRegister = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setMessage(null);
    try {
      const c = await api.register({
        name: regName,
        email: regEmail,
        password: regPass,
        mobile: regMobile,
      });
      setCustomer(c);
      saveCustomer(c);
      showSuccess(`Account created. Hello, ${c.name}.`);
    } catch (err) {
      showError(err instanceof Error ? err.message : 'Registration failed');
    } finally {
      setLoading(false);
    }
  };

  const logout = () => {
    setCustomer(null);
    saveCustomer(null);
    setMenu([]);
    setHistory([]);
    setMessage(null);
  };

  const loadMenu = async (silent?: boolean) => {
    setLoading(true);
    if (!silent) {
      setMessage(null);
    }
    try {
      setMenu(await api.fetchMenu());
      if (!silent) {
        showSuccess('Menu loaded.');
      }
    } catch (err) {
      showError(err instanceof Error ? err.message : 'Could not load menu');
    } finally {
      setLoading(false);
    }
  };

  const loadHistory = async () => {
    if (!customer) {
      return;
    }
    setLoading(true);
    setMessage(null);
    try {
      setHistory(await api.fetchHistory(customer.cid));
      showSuccess('Order history loaded.');
    } catch (err) {
      showError(err instanceof Error ? err.message : 'Could not load history');
    } finally {
      setLoading(false);
    }
  };

  const submitOrder = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!customer) {
      return;
    }
    const mid = Number(orderMid);
    if (!Number.isInteger(mid) || mid <= 0) {
      showError('Enter a valid menu id (positive number).');
      return;
    }
    setLoading(true);
    setMessage(null);
    try {
      await api.placeOrder(customer.cid, mid);
      showSuccess(`Ordered menu item #${mid}.`);
      setOrderMid('');
    } catch (err) {
      showError(err instanceof Error ? err.message : 'Order failed');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    if (!customer) {
      return;
    }
    void loadMenu(true);
    // eslint-disable-next-line react-hooks/exhaustive-deps -- initial menu when session appears
  }, [customer?.cid]);

  return (
    <div className="app">
      <header className="hero">
        <h1>Pizza Shop</h1>
        <p>Spring Boot API + React (dev proxy to backend)</p>
      </header>

      {!customer ? (
        <div className="card">
          <div className="tabs">
            <button type="button" className={authTab === 'login' ? 'active' : ''} onClick={() => setAuthTab('login')}>
              Login
            </button>
            <button
              type="button"
              className={authTab === 'register' ? 'active' : ''}
              onClick={() => setAuthTab('register')}
            >
              Register
            </button>
          </div>

          {message && <div className={`msg ${message.type}`}>{message.text}</div>}

          {authTab === 'login' ? (
            <form className="form-grid" onSubmit={handleLogin}>
              <label>
                Email
                <input
                  type="email"
                  autoComplete="username"
                  value={loginEmail}
                  onChange={(e) => setLoginEmail(e.target.value)}
                  required
                />
              </label>
              <label>
                Password
                <input
                  type="password"
                  autoComplete="current-password"
                  value={loginPass}
                  onChange={(e) => setLoginPass(e.target.value)}
                  required
                />
              </label>
              <button className="btn-primary" type="submit" disabled={loading}>
                {loading ? 'Signing in…' : 'Sign in'}
              </button>
            </form>
          ) : (
            <form className="form-grid" onSubmit={handleRegister}>
              <label>
                Name
                <input value={regName} onChange={(e) => setRegName(e.target.value)} required />
              </label>
              <label>
                Email
                <input type="email" value={regEmail} onChange={(e) => setRegEmail(e.target.value)} required />
              </label>
              <label>
                Password
                <input type="password" value={regPass} onChange={(e) => setRegPass(e.target.value)} required />
              </label>
              <label>
                Mobile
                <input value={regMobile} onChange={(e) => setRegMobile(e.target.value)} required />
              </label>
              <button className="btn-primary" type="submit" disabled={loading}>
                {loading ? 'Creating account…' : 'Create account'}
              </button>
            </form>
          )}
        </div>
      ) : (
        <>
          <div className="toolbar">
            <div>
              <h2>Hello, {customer.name}</h2>
              <div className="who">
                {customer.email} · cid {customer.cid}
              </div>
            </div>
            <button type="button" className="btn-ghost" onClick={logout}>
              Log out
            </button>
          </div>

          {message && <div className={`msg ${message.type}`}>{message.text}</div>}

          <div className="card" style={{ marginBottom: '1.25rem' }}>
            <h3 className="section-title">Menu</h3>
            <button type="button" className="btn-primary" onClick={() => void loadMenu()} disabled={loading}>
              Refresh menu
            </button>
            {menu.length === 0 ? (
              <p className="empty" style={{ marginTop: '1rem' }}>
                No items yet. Click refresh if the table is empty in the database.
              </p>
            ) : (
              <table className="menu-table" style={{ marginTop: '1rem' }}>
                <thead>
                  <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th className="desc">Description</th>
                    <th>Price</th>
                  </tr>
                </thead>
                <tbody>
                  {menu.map((p) => (
                    <tr key={p.mid}>
                      <td>{p.mid}</td>
                      <td>{p.name}</td>
                      <td className="desc">{p.description}</td>
                      <td className="price">${p.price.toFixed(2)}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
            )}

            <form className="order-row" onSubmit={submitOrder}>
              <label>
                Place order (menu id)
                <input
                  type="number"
                  min={1}
                  step={1}
                  value={orderMid}
                  onChange={(e) => setOrderMid(e.target.value)}
                  placeholder="e.g. 1"
                />
              </label>
              <button className="btn-primary" type="submit" disabled={loading}>
                Order
              </button>
            </form>
          </div>

          <div className="card">
            <h3 className="section-title">Order history</h3>
            <button type="button" className="btn-primary" onClick={() => void loadHistory()} disabled={loading}>
              Load history
            </button>
            {history.length === 0 ? (
              <p className="empty" style={{ marginTop: '1rem' }}>
                No history loaded yet.
              </p>
            ) : (
              <ul className="history-list" style={{ marginTop: '1rem' }}>
                {history.map((p) => (
                  <li key={`${p.mid}-${p.name}`}>
                    <span>
                      #{p.mid} {p.name}
                    </span>
                    <span className="price">${p.price.toFixed(2)}</span>
                  </li>
                ))}
              </ul>
            )}
          </div>
        </>
      )}
    </div>
  );
}
