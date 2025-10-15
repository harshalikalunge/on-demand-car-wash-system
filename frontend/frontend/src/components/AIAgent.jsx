import React, { useState } from 'react';

export default function AIAgent() {
  const [query, setQuery] = useState('');
  const [response, setResponse] = useState('');
  const [loading, setLoading] = useState(false);

  const askAgent = async () => {
    setLoading(true);
    try {
      // Replace with your backend endpoint
      const res = await fetch(`/api/ai-agent?query=${encodeURIComponent(query)}`);
      const data = await res.json();
      setResponse(data.answer || 'No info available.');
    } catch {
      setResponse('Error fetching info.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="card rounded p-4 mt-6" style={{maxWidth:400, margin:'0 auto'}}>
      <h3 style={{margin:0}}>Ask our AI Agent</h3>
      <input className="input mt-2" value={query} onChange={e=>setQuery(e.target.value)} placeholder="Ask about the website..." />
      <button className="button mt-2" onClick={askAgent} disabled={loading}>{loading ? 'Thinking...' : 'Ask'}</button>
      {response && <div className="mt-2" style={{color:'#2563eb'}}>{response}</div>}
    </div>
  );
}
