// User dashboard API helpers
export async function placeOrder(order, token) {
  return fetch('/api/orders', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json', ...(token ? { Authorization: `Bearer ${token}` } : {}) },
    body: JSON.stringify(order)
  }).then(res => res.json());
}

export async function getOrders(userId, token) {
  return fetch(`/api/orders?userId=${userId}`, {
    headers: { ...(token ? { Authorization: `Bearer ${token}` } : {}) }
  }).then(res => res.json());
}

export async function payOrder(orderId, token) {
  return fetch('/api/payments', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json', ...(token ? { Authorization: `Bearer ${token}` } : {}) },
    body: JSON.stringify({ orderId })
  }).then(res => res.json());
}

export async function getReceipt(orderId, token) {
  return fetch(`/api/payments/receipts/${orderId}`, {
    headers: { ...(token ? { Authorization: `Bearer ${token}` } : {}) }
  }).then(res => res.json());
}
