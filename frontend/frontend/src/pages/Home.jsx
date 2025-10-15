import React from 'react';
import { Link } from 'react-router-dom';
import AIAgent from '../components/AIAgent.jsx';

const heroImg = 'https://images.unsplash.com/photo-1506744038136-46273834b3fb?auto=format&fit=crop&w=800&q=80';
const features = [
  { icon: '🚗', text: 'On-demand car wash at your location' },
  { icon: '💳', text: 'Easy booking and secure payments' },
  { icon: '📱', text: 'Live order tracking and notifications' },
  { icon: '🏆', text: 'Leaderboard, reviews, and ratings' },
];

const carWashSVG = (
  <svg className="car-wash-anim" viewBox="0 0 180 120" fill="none" xmlns="http://www.w3.org/2000/svg">
    <rect x="30" y="60" width="120" height="40" rx="20" fill="#2563eb" />
    <ellipse cx="60" cy="110" rx="18" ry="10" fill="#22c55e" />
    <ellipse cx="120" cy="110" rx="18" ry="10" fill="#22c55e" />
    <rect x="60" y="70" width="60" height="20" rx="8" fill="#fff" />
    <rect x="80" y="50" width="20" height="20" rx="6" fill="#2563eb" />
    <circle cx="90" cy="40" r="8" fill="#22c55e" />
    <rect x="85" y="20" width="10" height="20" rx="5" fill="#b3e5fc" />
    <rect x="95" y="10" width="4" height="10" rx="2" fill="#b3e5fc" />
    <rect x="81" y="10" width="4" height="10" rx="2" fill="#b3e5fc" />
    <rect x="88" y="0" width="4" height="10" rx="2" fill="#b3e5fc" />
  </svg>
);

export default function Home() {
  return (
    <div className="container" style={{maxWidth:900, margin:'40px auto'}}>
      <div style={{position:'relative', borderRadius:24, overflow:'hidden', boxShadow:'0 8px 32px rgba(0,0,0,0.12)', marginBottom:32}}>
        <img src={heroImg} alt="Car Wash" style={{width:'100%', height:320, objectFit:'cover', filter:'brightness(0.85)'}} />
        <div style={{position:'absolute', top:0, left:0, width:'100%', height:'100%', background:'linear-gradient(90deg, #2563ebcc 0%, #22c55ecc 100%)', opacity:0.5}}></div>
        <div style={{position:'absolute', top:0, left:0, width:'100%', height:'100%', display:'flex', flexDirection:'column', justifyContent:'center', alignItems:'center', color:'#fff', textAlign:'center'}}>
          {carWashSVG}
          <h1 style={{fontSize:48, fontWeight:800, marginBottom:8, textShadow:'0 2px 8px #0002'}}>GreenCarWash</h1>
          <p style={{fontSize:22, fontWeight:500, marginBottom:16, textShadow:'0 1px 4px #0002'}}>Premium car care, wherever you are.</p>
          <div style={{display:'flex', gap:16}}>
            <Link className="button" to="/login" style={{animation:'fadeIn 1s'}}>Login</Link>
            <Link className="button-outline" to="/signup" style={{animation:'fadeIn 1.2s'}}>Sign Up</Link>
          </div>
        </div>
      </div>
      <div style={{display:'grid', gridTemplateColumns:'repeat(2,1fr)', gap:32, marginBottom:32}}>
        {features.map((f, i) => (
          <div key={i} className="card rounded p-6" style={{display:'flex', alignItems:'center', gap:20, animation:'fadeInUp 0.6s', animationDelay:`${i*0.2}s`}}>
            <span style={{fontSize:40}}>{f.icon}</span>
            <span style={{fontSize:18, color:'#2563eb', fontWeight:600}}>{f.text}</span>
          </div>
        ))}
      </div>
      <AIAgent />
      <style>{`
        @keyframes fadeInUp { from { opacity:0; transform:translateY(30px);} to { opacity:1; transform:none; } }
        @keyframes fadeIn { from { opacity:0; } to { opacity:1; } }
      `}</style>
    </div>
  );
}
