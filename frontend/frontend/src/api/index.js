// Centralized API calls for all microservices
export const api = {
  login: async (data) => fetch('/api/auth/login', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(data) }),
  signup: async (data) => fetch('/api/auth/signup', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(data) }),
  getLeaderboard: async () => fetch('/api/leaderboard').then(res => res.json()),
  // Add more endpoints as needed
};
