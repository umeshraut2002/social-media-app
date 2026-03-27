const STORAGE_KEY = 'social-snap-auth';

export const loadAuth = () => {
  const raw = localStorage.getItem(STORAGE_KEY);
  return raw ? JSON.parse(raw) : { token: '', user: null };
};

export const saveAuth = (value) => localStorage.setItem(STORAGE_KEY, JSON.stringify(value));
export const clearAuth = () => localStorage.removeItem(STORAGE_KEY);
