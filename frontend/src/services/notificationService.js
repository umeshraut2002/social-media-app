import api from './api';

export const getNotifications = async () => (await api.get('/notifications')).data;
export const markNotificationRead = async (notificationId) => api.patch(`/notifications/${notificationId}/read`);
