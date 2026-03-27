import { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import { searchUsers } from '../services/userService';

const assetHost = (import.meta.env.VITE_API_URL || 'http://localhost:8080/api').replace('/api', '');

export default function ExplorePage() {
  const [query, setQuery] = useState('');
  const [results, setResults] = useState([]);

  useEffect(() => {
    const timeout = setTimeout(() => {
      searchUsers(query).then(setResults);
    }, 250);
    return () => clearTimeout(timeout);
  }, [query]);

  return (
    <section className="space-y-6">
      <div className="glass-panel rounded-3xl p-6">
        <p className="text-xs uppercase tracking-[0.35em] text-slate-400">Explore</p>
        <h2 className="mt-2 text-2xl font-semibold text-slate-900">Find people</h2>
        <input className="input mt-5" value={query} onChange={(e) => setQuery(e.target.value)} placeholder="Search by username" />
      </div>
      <div className="grid gap-4 md:grid-cols-2 xl:grid-cols-3">
        {results.map((person) => (
          <Link to={`/profile/${person.id}`} key={person.id} className="glass-panel rounded-3xl p-5">
            <img src={person.profilePictureUrl ? `${assetHost}${person.profilePictureUrl}` : 'https://placehold.co/120x120?text=User'} alt={person.username} className="h-16 w-16 rounded-2xl object-cover" />
            <h3 className="mt-4 text-lg font-semibold text-slate-900">{person.fullName}</h3>
            <p className="text-sm text-slate-500">@{person.username}</p>
            <p className="mt-2 text-sm text-slate-600">{person.bio || 'Fresh profile, say hello.'}</p>
          </Link>
        ))}
      </div>
    </section>
  );
}
