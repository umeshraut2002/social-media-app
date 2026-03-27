import { Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

export default function Navbar({ onToggleNotifications }) {
  const { user, logout } = useAuth();

  return (
    <header className="glass-panel sticky top-0 z-20 flex items-center justify-between rounded-3xl px-5 py-4">
      <div>
        <p className="text-xs uppercase tracking-[0.35em] text-slate-400">Mini Instagram Clone</p>
        <h2 className="text-xl font-semibold text-slate-900">Welcome back, {user?.fullName?.split(' ')[0]}</h2>
      </div>
      <div className="flex items-center gap-3">
        <button onClick={onToggleNotifications} className="btn-secondary">Notifications</button>
        <Link to={`/profile/${user?.id}`} className="flex items-center gap-3 rounded-2xl bg-slate-900 px-3 py-2 text-white">
          <img
            src={user?.profilePictureUrl ? `${import.meta.env.VITE_API_URL?.replace('/api', '')}${user.profilePictureUrl}` : 'https://placehold.co/80x80?text=U'}
            alt={user?.username}
            className="h-10 w-10 rounded-xl object-cover"
          />
          <span className="text-sm font-medium">@{user?.username}</span>
        </Link>
        <button onClick={logout} className="btn-secondary">Logout</button>
      </div>
    </header>
  );
}
