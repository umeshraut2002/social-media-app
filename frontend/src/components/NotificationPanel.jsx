import { useEffect, useState } from 'react';
import { getNotifications, markNotificationRead } from '../services/notificationService';

export default function NotificationPanel({ open }) {
  const [notifications, setNotifications] = useState([]);

  useEffect(() => {
    if (!open) return;
    getNotifications().then(setNotifications);
  }, [open]);

  const markRead = async (notificationId) => {
    await markNotificationRead(notificationId);
    setNotifications((current) => current.map((item) => item.id === notificationId ? { ...item, read: true } : item));
  };

  if (!open) return null;

  return (
    <aside className="glass-panel fixed right-6 top-24 z-30 w-full max-w-sm rounded-3xl p-5">
      <h3 className="text-lg font-semibold text-slate-900">Notifications</h3>
      <div className="mt-4 space-y-3">
        {notifications.map((notification) => (
          <button key={notification.id} onClick={() => markRead(notification.id)} className="block w-full rounded-2xl bg-slate-50 p-4 text-left">
            <p className="text-sm font-medium text-slate-900">{notification.message}</p>
            <p className="mt-1 text-xs text-slate-400">{new Date(notification.createdAt).toLocaleString()}</p>
            {!notification.read && <span className="mt-2 inline-block rounded-full bg-rose-100 px-2 py-1 text-xs text-rose-600">Unread</span>}
          </button>
        ))}
        {!notifications.length && <p className="text-sm text-slate-500">Your activity inbox is quiet for now.</p>}
      </div>
    </aside>
  );
}
