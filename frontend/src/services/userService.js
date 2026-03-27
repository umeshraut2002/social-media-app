import api from './api';

export const getCurrentProfile = async () => (await api.get('/users/me')).data;
export const getProfile = async (userId) => (await api.get(`/users/${userId}`)).data;
export const updateProfile = async (formData) => (await api.put('/users/me', formData, { headers: { 'Content-Type': 'multipart/form-data' } })).data;
export const followUser = async (userId) => api.post(`/users/${userId}/follow`);
export const unfollowUser = async (userId) => api.post(`/users/${userId}/unfollow`);
export const searchUsers = async (query) => (await api.get(`/users/search?query=${encodeURIComponent(query)}`)).data;
