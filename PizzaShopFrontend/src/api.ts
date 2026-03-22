import type { Customer, Pizza } from './types';

const API = '';

async function parseError(res: Response): Promise<string> {
  try {
    const data = (await res.json()) as { error?: string; details?: string[] };
    if (data.details?.length) {
      return data.details.join('; ');
    }
    return data.error ?? res.statusText;
  } catch {
    return res.statusText;
  }
}

export async function register(body: {
  name: string;
  email: string;
  password: string;
  mobile: string;
}): Promise<Customer> {
  const res = await fetch(`${API}/api/auth/register`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(body),
  });
  if (!res.ok) {
    throw new Error(await parseError(res));
  }
  return res.json() as Promise<Customer>;
}

export async function login(body: { email: string; password: string }): Promise<Customer> {
  const res = await fetch(`${API}/api/auth/login`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(body),
  });
  if (!res.ok) {
    throw new Error(await parseError(res));
  }
  return res.json() as Promise<Customer>;
}

export async function fetchMenu(): Promise<Pizza[]> {
  const res = await fetch(`${API}/api/menu`);
  if (!res.ok) {
    throw new Error(await parseError(res));
  }
  return res.json() as Promise<Pizza[]>;
}

export async function placeOrder(cid: number, mid: number): Promise<void> {
  const res = await fetch(`${API}/api/orders`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ cid, mid }),
  });
  if (!res.ok) {
    throw new Error(await parseError(res));
  }
}

export async function fetchHistory(customerId: number): Promise<Pizza[]> {
  const res = await fetch(`${API}/api/orders/history/${customerId}`);
  if (!res.ok) {
    throw new Error(await parseError(res));
  }
  return res.json() as Promise<Pizza[]>;
}
