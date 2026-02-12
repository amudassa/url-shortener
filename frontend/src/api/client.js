const BASE = '/api/v1';

async function request(path, options) {
  const res = await fetch(`${BASE}${path}`, {
    headers: { 'Content-Type': 'application/json' },
    ...options,
  });

  if (res.status === 204) return undefined;

  const json = await res.json();
  if (!json.ok) {
    throw new Error(json.error?.message || 'An error occurred');
  }
  return json.data;
}

export const api = {
  getLinks: () => request('/links'),
  getLink: (id) => request(`/links/${id}`),
  createLink: (body) =>
    request('/links', { method: 'POST', body: JSON.stringify(body) }),
  updateLink: (id, body) =>
    request(`/links/${id}`, { method: 'PUT', body: JSON.stringify(body) }),
  deleteLink: (id) =>
    request(`/links/${id}`, { method: 'DELETE' }),
  getAnalytics: (id) => request(`/links/${id}/analytics`),
};
