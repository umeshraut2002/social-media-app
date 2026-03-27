import api from './api';

export const getInbox = async () => (await api.get('/messages')).data;
export const getConversation = async (userId) => (await api.get(`/messages/${userId}`)).data;
export const sendMessage = async (payload) => (await api.post('/messages', payload)).data;
