import { useEffect, useState } from 'react';
import PostCard from '../components/PostCard';
import { getFeed } from '../services/postService';

export default function HomePage() {
  const [feed, setFeed] = useState([]);
  const [page, setPage] = useState(0);

  useEffect(() => {
    getFeed(page, 10).then((data) => setFeed(data.content));
  }, [page]);

  return (
    <section className="space-y-5">
      <div className="glass-panel rounded-3xl p-6">
        <p className="text-xs uppercase tracking-[0.35em] text-slate-400">Timeline</p>
        <h2 className="mt-2 text-2xl font-semibold text-slate-900">Your feed</h2>
        <p className="mt-2 text-sm text-slate-500">Fresh posts from you and the people you follow.</p>
      </div>
      <div className="space-y-5">
        {feed.map((post) => (
          <PostCard
            key={post.id}
            post={post}
            onChange={(updated) => setFeed((current) => current.map((item) => item.id === updated.id ? updated : item))}
            onDelete={(postId) => setFeed((current) => current.filter((item) => item.id !== postId))}
          />
        ))}
      </div>
      <div className="flex gap-3">
        <button onClick={() => setPage((current) => Math.max(current - 1, 0))} className="btn-secondary">Previous</button>
        <button onClick={() => setPage((current) => current + 1)} className="btn-primary">Next</button>
      </div>
    </section>
  );
}
