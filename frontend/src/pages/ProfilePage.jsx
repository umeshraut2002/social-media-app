import { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import PostCard from '../components/PostCard';
import { useAuth } from '../context/AuthContext';
import { getProfile, updateProfile, followUser, unfollowUser } from '../services/userService';
import { getUserPosts } from '../services/postService';

const assetHost = (import.meta.env.VITE_API_URL || 'http://localhost:8080/api').replace('/api', '');

export default function ProfilePage() {
  const { userId } = useParams();
  const { user, refreshProfile } = useAuth();
  const [profile, setProfile] = useState(null);
  const [posts, setPosts] = useState([]);
  const [form, setForm] = useState({ fullName: '', bio: '', profilePicture: null });

  useEffect(() => {
    getProfile(userId).then((data) => {
      setProfile(data);
      setForm({ fullName: data.fullName, bio: data.bio || '', profilePicture: null });
    });
    getUserPosts(userId).then(setPosts);
  }, [userId]);

  if (!profile) return null;

  const isOwnProfile = Number(userId) === user?.id;

  const saveProfile = async (event) => {
    event.preventDefault();
    const payload = new FormData();
    payload.append('fullName', form.fullName);
    payload.append('bio', form.bio);
    if (form.profilePicture) payload.append('profilePicture', form.profilePicture);
    const updated = await updateProfile(payload);
    setProfile(updated);
    await refreshProfile();
  };

  const toggleFollow = async () => {
    if (profile.following) {
      await unfollowUser(profile.id);
      setProfile({ ...profile, following: false, followersCount: profile.followersCount - 1 });
    } else {
      await followUser(profile.id);
      setProfile({ ...profile, following: true, followersCount: profile.followersCount + 1 });
    }
  };

  return (
    <section className="space-y-6">
      <div className="glass-panel rounded-3xl p-6">
        <div className="flex flex-col gap-6 md:flex-row md:items-start md:justify-between">
          <div className="flex items-center gap-5">
            <img src={profile.profilePictureUrl ? `${assetHost}${profile.profilePictureUrl}` : 'https://placehold.co/160x160?text=User'} alt={profile.username} className="h-24 w-24 rounded-3xl object-cover" />
            <div>
              <h2 className="text-3xl font-semibold text-slate-900">{profile.fullName}</h2>
              <p className="text-sm text-slate-500">@{profile.username}</p>
              <p className="mt-3 max-w-xl text-sm text-slate-600">{profile.bio || 'No bio yet.'}</p>
              <div className="mt-4 flex flex-wrap gap-4 text-sm text-slate-500">
                <span>{profile.followersCount} followers</span>
                <span>{profile.followingCount} following</span>
              </div>
            </div>
          </div>
          {!isOwnProfile && <button onClick={toggleFollow} className="btn-primary">{profile.following ? 'Unfollow' : 'Follow'}</button>}
        </div>
        <div className="mt-6 grid gap-4 md:grid-cols-2">
          <div className="rounded-2xl bg-slate-50 p-4">
            <h3 className="text-sm font-semibold text-slate-900">Followers</h3>
            <div className="mt-3 space-y-2 text-sm text-slate-600">
              {profile.followers.slice(0, 6).map((item) => <p key={item.id}>@{item.username}</p>)}
              {!profile.followers.length && <p>No followers yet.</p>}
            </div>
          </div>
          <div className="rounded-2xl bg-slate-50 p-4">
            <h3 className="text-sm font-semibold text-slate-900">Following</h3>
            <div className="mt-3 space-y-2 text-sm text-slate-600">
              {profile.followingUsers.slice(0, 6).map((item) => <p key={item.id}>@{item.username}</p>)}
              {!profile.followingUsers.length && <p>Not following anyone yet.</p>}
            </div>
          </div>
        </div>
      </div>

      {isOwnProfile && (
        <form onSubmit={saveProfile} className="glass-panel space-y-4 rounded-3xl p-6">
          <h3 className="text-xl font-semibold text-slate-900">Edit profile</h3>
          <input className="input" value={form.fullName} onChange={(e) => setForm({ ...form, fullName: e.target.value })} placeholder="Full name" />
          <textarea className="input min-h-28" value={form.bio} onChange={(e) => setForm({ ...form, bio: e.target.value })} placeholder="Tell people about yourself" />
          <input type="file" accept="image/*" onChange={(e) => setForm({ ...form, profilePicture: e.target.files[0] })} className="input" />
          <button className="btn-primary">Save changes</button>
        </form>
      )}

      <div className="space-y-5">
        {posts.map((post) => (
          <PostCard
            key={post.id}
            post={post}
            onChange={(updated) => setPosts((current) => current.map((item) => item.id === updated.id ? updated : item))}
            onDelete={(postId) => setPosts((current) => current.filter((item) => item.id !== postId))}
          />
        ))}
      </div>
    </section>
  );
}
