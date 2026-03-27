import { useState } from 'react';
import { addComment, deleteComment } from '../services/postService';
import { useAuth } from '../context/AuthContext';

export default function CommentSection({ post, onChange }) {
  const { user } = useAuth();
  const [content, setContent] = useState('');
  const [submitting, setSubmitting] = useState(false);

  const submitComment = async (event) => {
    event.preventDefault();
    if (!content.trim()) return;
    setSubmitting(true);
    try {
      const newComment = await addComment(post.id, { content });
      onChange({ ...post, comments: [...post.comments, newComment] });
      setContent('');
    } finally {
      setSubmitting(false);
    }
  };

  const handleDelete = async (commentId) => {
    await deleteComment(commentId);
    onChange({ ...post, comments: post.comments.filter((comment) => comment.id !== commentId) });
  };

  return (
    <div className="mt-4 space-y-3 border-t border-slate-100 pt-4">
      <div className="space-y-2">
        {post.comments.map((comment) => (
          <div key={comment.id} className="rounded-2xl bg-slate-50 px-3 py-2 text-sm text-slate-700">
            <div className="flex items-center justify-between gap-3">
              <span><strong>@{comment.user.username}</strong> {comment.content}</span>
              {(comment.user.id === user?.id || post.user.id === user?.id) && (
                <button onClick={() => handleDelete(comment.id)} className="text-xs text-rose-500">Delete</button>
              )}
            </div>
          </div>
        ))}
      </div>
      <form onSubmit={submitComment} className="flex gap-2">
        <input
          value={content}
          onChange={(event) => setContent(event.target.value)}
          className="input"
          placeholder="Add a comment"
        />
        <button disabled={submitting} className="btn-primary">Send</button>
      </form>
    </div>
  );
}
