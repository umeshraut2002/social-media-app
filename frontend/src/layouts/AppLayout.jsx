import { NavLink, Outlet } from 'react-router-dom';
import { useState } from 'react';
import Sidebar from '../components/Sidebar';
import Navbar from '../components/Navbar';
import NotificationPanel from '../components/NotificationPanel';
import { useAuth } from '../context/AuthContext';

const mobileLinks = [
  { to: '/', label: 'Home' },
  { to: '/explore', label: 'Explore' },
  { to: '/upload', label: 'Upload' },
  { to: '/chat', label: 'Chat' },
];

export default function AppLayout() {
  const [notificationsOpen, setNotificationsOpen] = useState(false);
  const { user } = useAuth();

  return (
    <div className="min-h-screen px-4 py-6 lg:px-8">
      <div className="mx-auto grid max-w-7xl gap-6 lg:grid-cols-[288px,1fr]">
        <Sidebar />
        <main className="space-y-6">
          <Navbar onToggleNotifications={() => setNotificationsOpen((current) => !current)} />
          <nav className="glass-panel flex flex-wrap gap-2 rounded-3xl p-3 lg:hidden">
            {mobileLinks.map((link) => (
              <NavLink
                key={link.to}
                to={link.to}
                className={({ isActive }) => `rounded-2xl px-4 py-2 text-sm font-medium ${isActive ? 'bg-slate-900 text-white' : 'bg-slate-100 text-slate-600'}`}
              >
                {link.label}
              </NavLink>
            ))}
            {user && (
              <NavLink
                to={`/profile/${user.id}`}
                className={({ isActive }) => `rounded-2xl px-4 py-2 text-sm font-medium ${isActive ? 'bg-slate-900 text-white' : 'bg-slate-100 text-slate-600'}`}
              >
                Profile
              </NavLink>
            )}
          </nav>
          <Outlet />
        </main>
      </div>
      <NotificationPanel open={notificationsOpen} />
    </div>
  );
}
