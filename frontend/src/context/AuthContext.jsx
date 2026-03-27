import { createContext, useContext, useEffect, useMemo, useState } from 'react';
import { login as loginRequest, register as registerRequest } from '../services/authService';
import { getCurrentProfile } from '../services/userService';
import { clearAuth, loadAuth, saveAuth } from '../utils/storage';

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const initial = loadAuth();
  const [token, setToken] = useState(initial.token);
  const [user, setUser] = useState(initial.user);
  const [loading, setLoading] = useState(Boolean(initial.token && !initial.user));

  useEffect(() => {
    if (!token) return;
    if (user) return;
    getCurrentProfile()
      .then((profile) => setUser(profile))
      .catch(() => logout())
      .finally(() => setLoading(false));
  }, [token, user]);

  const persist = (authResponse) => {
    setToken(authResponse.token);
    setUser(authResponse.user);
    saveAuth({ token: authResponse.token, user: authResponse.user });
  };

  const login = async (payload) => {
    const response = await loginRequest(payload);
    persist(response);
    return response;
  };

  const register = async (payload) => {
    const response = await registerRequest(payload);
    persist(response);
    return response;
  };

  const logout = () => {
    setToken('');
    setUser(null);
    setLoading(false);
    clearAuth();
  };

  const refreshProfile = async () => {
    const profile = await getCurrentProfile();
    setUser(profile);
    saveAuth({ token, user: profile });
    return profile;
  };

  const value = useMemo(() => ({ token, user, loading, login, register, logout, refreshProfile, setUser }), [token, user, loading]);

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  return useContext(AuthContext);
}
