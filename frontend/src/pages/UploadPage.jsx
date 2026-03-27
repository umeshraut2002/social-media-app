import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { createPost } from '../services/postService';

export default function UploadPage() {
  const navigate = useNavigate();
  const [caption, setCaption] = useState('');
  const [image, setImage] = useState(null);

  const handleSubmit = async (event) => {
    event.preventDefault();
    const payload = new FormData();
    payload.append('caption', caption);
    payload.append('image', image);
    await createPost(payload);
    navigate('/');
  };

  return (
    <section className="glass-panel rounded-3xl p-6">
      <p className="text-xs uppercase tracking-[0.35em] text-slate-400">Create</p>
      <h2 className="mt-2 text-2xl font-semibold text-slate-900">Upload a new post</h2>
      <form onSubmit={handleSubmit} className="mt-6 space-y-4">
        <textarea className="input min-h-32" value={caption} onChange={(e) => setCaption(e.target.value)} placeholder="Write a caption" />
        <input type="file" accept="image/*" onChange={(e) => setImage(e.target.files[0])} className="input" required />
        <button className="btn-primary">Publish post</button>
      </form>
    </section>
  );
}
