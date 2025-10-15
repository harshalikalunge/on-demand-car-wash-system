export function getToken() {
  return localStorage.getItem('auth_token') || '';
}

export function setToken(token) {
  localStorage.setItem('auth_token', token || '');
}

export function clearToken() {
  localStorage.removeItem('auth_token');
  localStorage.removeItem('auth_role');
  localStorage.removeItem('auth_username');
}

export function getRole() {
  return localStorage.getItem('auth_role') || '';
}

export function setRole(role) {
  localStorage.setItem('auth_role', role || '');
}

export function getUsername() {
  return localStorage.getItem('auth_username') || '';
}

export function setUsername(u) {
  localStorage.setItem('auth_username', u || '');
}

export async function loginRequest({ username, password }) {
  const res = await fetch('/api/auth/login', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ username, password })
  });
  if (!res.ok) {
    throw new Error('Invalid credentials');
  }
  const data = await res.json();
  return data; // expects { token }
}

export async function registerRequest({ username, email, phone, password, role }) {
  const res = await fetch('/api/users', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ username, email, phone, password, role })
  })
  const text = await res.text()
  if (!res.ok) {
    // Surface backend validation errors if any
    let message = 'Registration failed'
    try { const err = JSON.parse(text); message = err.message || message } catch {}
    throw new Error(message)
  }
  try { return JSON.parse(text) } catch { return {} }
}

// JWT helpers
function decodeSegment(segment) {
  try {
    const pad = '='.repeat((4 - (segment.length % 4)) % 4)
    const base64 = (segment + pad).replace(/-/g, '+').replace(/_/g, '/')
    const json = atob(base64)
    return JSON.parse(json)
  } catch {
    return {}
  }
}

export function deriveRoleFromJwt(token) {
  if (!token || token.split('.').length < 2) return ''
  const payload = decodeSegment(token.split('.')[1])
  // Common claim keys for role
  let role = payload.role || payload.roles?.[0] || payload.authorities?.[0] || payload.scope || ''
  if (typeof role === 'string') {
    // Normalize Spring roles like ROLE_ADMIN → ADMIN
    if (role.startsWith('ROLE_')) role = role.substring(5)
    return role.toUpperCase()
  }
  return ''
}


