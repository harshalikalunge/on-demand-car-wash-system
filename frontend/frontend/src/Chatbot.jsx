import { useEffect, useRef, useState } from 'react'

const SUGGESTIONS = [
  'How do I book a wash?',
  'What packages do you offer?',
  'How do I pay?',
  'How do I contact support?',
]

export default function Chatbot() {
  const [open, setOpen] = useState(false)
  const [input, setInput] = useState('')
  const [messages, setMessages] = useState([
    { role: 'bot', text: 'Hi! I can help with bookings, pricing, and payments.' }
  ])
  const endRef = useRef(null)

  useEffect(()=>{ endRef.current?.scrollIntoView({ behavior: 'smooth' }) }, [messages, open])

  const send = (text) => {
    const q = (text || input).trim()
    if (!q) return
    setMessages(m => [...m, { role:'user', text:q }])
    setInput('')
    let reply = 'Let me connect you to support.'
    if (/book/i.test(q)) reply = 'Go to Book page, fill car model & location, then submit.'
    else if (/package|pricing|price/i.test(q)) reply = 'We offer Express ($15), Interior ($29), Premium ($49).'
    else if (/pay|payment/i.test(q)) reply = 'You can pay securely; receipts are at Payments page.'
    else if (/support|contact/i.test(q)) reply = 'Reach us at support@carwash.example or via this chat.'
    setTimeout(()=> setMessages(m => [...m, { role:'bot', text: reply }]), 400)
  }

  return (
    <>
      <div style={{position:'fixed', right:20, bottom:20, zIndex:50}}>
        {open && (
          <div className="glass rounded p-4 shadow" style={{ width: 320, height: 440, display:'flex', flexDirection:'column' }}>
            <div className="flex items-center justify-between">
              <strong>CarWash Assistant</strong>
              <button className="button-outline" onClick={()=>setOpen(false)} aria-label="Close chat">Close</button>
            </div>
            <div className="mt-4" style={{flex:1, overflowY:'auto', paddingRight:4}}>
              {messages.map((m,i)=> (
                <div key={i} className="mt-2" style={{textAlign: m.role==='user'?'right':'left'}}>
                  <span className="p-4 rounded" style={{display:'inline-block', background: m.role==='user'?'#eef2ff':'#ffffffcc', border:'1px solid #e5e7eb'}}>{m.text}</span>
                </div>
              ))}
              <div ref={endRef} />
            </div>
            <div className="mt-2">
              <input className="input" placeholder="Type a message..." value={input} onChange={e=>setInput(e.target.value)} onKeyDown={e=> e.key==='Enter' && send()} />
              <div className="mt-2 flex items-center gap-2">
                <button className="button" onClick={()=>send()}>Send</button>
                {SUGGESTIONS.map(s=> (
                  <button key={s} className="button-outline" onClick={()=>send(s)}>{s}</button>
                ))}
              </div>
            </div>
          </div>
        )}
        {!open && (
          <button className="chat-fab" onClick={()=>setOpen(true)} aria-label="Open chat">
            <img src="/chatbot.svg" alt="Chatbot" className="chat-icon" />
          </button>
        )}
      </div>
    </>
  )
}


