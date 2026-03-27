import { useEffect, useState } from 'react';
import { getInbox, getConversation, sendMessage } from '../services/messageService';
import { searchUsers } from '../services/userService';

export default function ChatPage() {
  const [inbox, setInbox] = useState([]);
  const [active, setActive] = useState(null);
  const [content, setContent] = useState('');
  const [query, setQuery] = useState('');
  const [results, setResults] = useState([]);

  useEffect(() => {
    getInbox().then((data) => {
      setInbox(data);
      if (data[0]) setActive(data[0]);
    });
  }, []);

  useEffect(() => {
    const timeout = setTimeout(() => {
      if (!query.trim()) {
        setResults([]);
        return;
      }
      searchUsers(query).then(setResults);
    }, 250);
    return () => clearTimeout(timeout);
  }, [query]);

  const openConversation = async (userId) => {
    const conversation = await getConversation(userId);
    setActive(conversation);
  };

  const selectUser = async (user) => {
    try {
      const conversation = await getConversation(user.id);
      setActive(conversation);
    } catch {
      setActive({ participant: user, messages: [] });
    }
    setQuery('');
    setResults([]);
  };

  const submitMessage = async (event) => {
    event.preventDefault();
    if (!active || !content.trim()) return;
    await sendMessage({ receiverId: active.participant.id, content });
    const refreshed = await getConversation(active.participant.id);
    setActive(refreshed);
    setInbox((current) => current.some((item) => item.participant.id === refreshed.participant.id)
      ? current.map((item) => item.participant.id === refreshed.participant.id ? refreshed : item)
      : [refreshed, ...current]);
    setContent('');
  };

  return (
    <section className="grid gap-6 lg:grid-cols-[320px,1fr]">
      <div className="glass-panel rounded-3xl p-5">
        <h2 className="text-xl font-semibold text-slate-900">Chats</h2>
        <input className="input mt-4" value={query} onChange={(e) => setQuery(e.target.value)} placeholder="Search a user to start chatting" />
        {!!results.length && (
          <div className="mt-3 space-y-2 rounded-2xl bg-slate-50 p-3">
            {results.map((user) => (
              <button key={user.id} onClick={() => selectUser(user)} className="block w-full rounded-2xl px-3 py-2 text-left text-sm text-slate-700 hover:bg-white">
                {user.fullName} <span className="text-slate-400">@{user.username}</span>
              </button>
            ))}
          </div>
        )}
        <div className="mt-4 space-y-3">
          {inbox.map((thread) => (
            <button key={thread.participant.id} onClick={() => openConversation(thread.participant.id)} className="block w-full rounded-2xl bg-slate-50 p-4 text-left">
              <p className="font-semibold text-slate-900">{thread.participant.fullName}</p>
              <p className="text-sm text-slate-500">@{thread.participant.username}</p>
            </button>
          ))}
          {!inbox.length && <p className="text-sm text-slate-500">No conversations yet. Search for a user above to start one.</p>}
        </div>
      </div>
      <div className="glass-panel flex min-h-[70vh] flex-col rounded-3xl p-5">
        <h3 className="text-xl font-semibold text-slate-900">{active ? active.participant.fullName : 'Select a conversation'}</h3>
        <div className="mt-5 flex-1 space-y-3 overflow-auto">
          {active?.messages?.map((message) => (
            <div key={message.id} className="rounded-2xl bg-slate-50 p-3 text-sm text-slate-700">
              <p><strong>@{message.sender.username}</strong> {message.content}</p>
              <p className="mt-1 text-xs text-slate-400">{new Date(message.createdAt).toLocaleString()}</p>
            </div>
          ))}
          {active && !active.messages?.length && <p className="text-sm text-slate-500">No messages yet. Say hello.</p>}
        </div>
        <form onSubmit={submitMessage} className="mt-4 flex gap-3">
          <input className="input" value={content} onChange={(e) => setContent(e.target.value)} placeholder="Send a message" />
          <button className="btn-primary">Send</button>
        </form>
      </div>
    </section>
  );
}
