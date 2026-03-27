import { NavLink } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

const links = [
  { to: '/', label: 'Home' },
  { to: '/explore', label: 'Explore' },
  { to: '/upload', label: 'Upload' },
  { to: '/chat', label: 'Chat' },
];

export default function Sidebar() {
  const { user } = useAuth();

  return (
    <aside className="glass-panel hidden w-72 flex-col rounded-3xl p-6 lg:flex">
      <div className="mb-8">
        <p className="text-xs uppercase tracking-[0.35em] text-rose-400">Social Snap</p>
        <h1 className="mt-2 text-3xl font-bold text-slate-900">Share what moves you.</h1>
      </div>

      <nav className="space-y-2">
        {links.map((link) => (
          <NavLink
            key={link.to}
            to={link.to}
            className={({ isActive }) =>
              `block rounded-2xl px-4 py-3 text-sm font-medium transition ${isActive ? 'bg-slate-900 text-white' : 'text-slate-600 hover:bg-slate-100'}`
            }
          >
            {link.label}
          </NavLink>
        ))}
        {user && (
          <NavLink
            to={`/profile/${user.id}`}
            className={({ isActive }) =>
              `block rounded-2xl px-4 py-3 text-sm font-medium transition ${isActive ? 'bg-slate-900 text-white' : 'text-slate-600 hover:bg-slate-100'}`
            }
          >
            Profile
          </NavLink>
        )}
      </nav>
    </aside>
  );
}
