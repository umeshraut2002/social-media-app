import { deletePost, likePost, unlikePost } from '../services/postService';
import { useAuth } from '../context/AuthContext';
import CommentSection from './CommentSection';

const assetHost = (import.meta.env.VITE_API_URL || 'http://localhost:8080/api').replace('/api', '');

export default function PostCard({ post, onChange, onDelete }) {
  const { user } = useAuth();

  const toggleLike = async () => {
    const updated = post.liked ? await unlikePost(post.id) : await likePost(post.id);
    onChange(updated);
  };

  const remove = async () => {
    await deletePost(post.id);
    onDelete(post.id);
  };

  return (
    <article className="glass-panel overflow-hidden rounded-3xl">
      <div className="flex items-center justify-between px-5 py-4">
        <div>
          <p className="text-sm font-semibold text-slate-900">@{post.user.username}</p>
          <p className="text-xs text-slate-400">{new Date(post.createdAt).toLocaleString()}</p>
        </div>
        {post.user.id === user?.id && <button onClick={remove} className="text-sm text-rose-500">Delete</button>}
      </div>
      <img src={`${assetHost}${post.imageUrl}`} alt={post.caption} className="h-[420px] w-full object-cover" />
      <div className="px-5 py-4">
        <div className="mb-3 flex items-center gap-3">
          <button onClick={toggleLike} className={`rounded-2xl px-4 py-2 text-sm font-medium ${post.liked ? 'bg-rose-500 text-white' : 'bg-slate-100 text-slate-700'}`}>
            {post.liked ? 'Unlike' : 'Like'}
          </button>
          <span className="text-sm text-slate-500">{post.likesCount} likes</span>
        </div>
        <p className="text-sm text-slate-700"><strong>@{post.user.username}</strong> {post.caption}</p>
        <CommentSection post={post} onChange={onChange} />
      </div>
    </article>
  );
}
