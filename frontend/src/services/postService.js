import api from './api';

export const getFeed = async (page = 0, size = 10) => (await api.get(`/posts/feed?page=${page}&size=${size}`)).data;
export const createPost = async (formData) => (await api.post('/posts', formData, { headers: { 'Content-Type': 'multipart/form-data' } })).data;
export const likePost = async (postId) => (await api.post(`/posts/${postId}/like`)).data;
export const unlikePost = async (postId) => (await api.post(`/posts/${postId}/unlike`)).data;
export const deletePost = async (postId) => api.delete(`/posts/${postId}`);
export const getUserPosts = async (userId) => (await api.get(`/posts/user/${userId}`)).data;
export const addComment = async (postId, payload) => (await api.post(`/posts/${postId}/comments`, payload)).data;
export const deleteComment = async (commentId) => api.delete(`/comments/${commentId}`);
