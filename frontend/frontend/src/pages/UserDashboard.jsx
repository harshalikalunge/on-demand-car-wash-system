import React from 'react';
import Leaderboard from '../components/Leaderboard.jsx';

export default function UserDashboard() {
  return (
    <div className="container" style={{maxWidth:900, margin:'40px auto'}}>
      <div className="card rounded p-6" style={{marginBottom:32, animation:'fadeInUp 0.6s'}}>
        <h2 style={{color:'#2563eb'}}>Place an Order</h2>
        <form style={{display:'grid', gridTemplateColumns:'1fr 1fr', gap:24}}>
          <input className="input" placeholder="Car Model" />
          <input className="input" placeholder="Location" />
          <select className="input">
            <option>Express Exterior</option>
            <option>Full Interior</option>
            <option>Premium Detail</option>
          </select>
          <input className="input" placeholder="Add-ons (optional)" />
          <input className="input" type="datetime-local" />
          <button className="button" style={{gridColumn:'span 2'}}>Book Now</button>
        </form>
      </div>
      <div className="card rounded p-6" style={{marginBottom:32, animation:'fadeInUp 0.8s'}}>
        <h2 style={{color:'#22c55e'}}>Order History</h2>
        <table style={{width:'100%', borderCollapse:'collapse'}}>
          <thead><tr style={{background:'#eef2ff'}}><th>ID</th><th>Package</th><th>Status</th><th>Receipt</th></tr></thead>
          <tbody>
            <tr><td>1024</td><td>Premium Detail</td><td style={{color:'#2563eb'}}>Accepted</td><td><button className="button-outline">View</button></td></tr>
            <tr><td>1023</td><td>Full Interior</td><td style={{color:'#22c55e'}}>Completed</td><td><button className="button-outline">View</button></td></tr>
          </tbody>
        </table>
      </div>
      <Leaderboard />
      <style>{`@keyframes fadeInUp { from { opacity:0; transform:translateY(30px);} to { opacity:1; transform:none; } }`}</style>
    </div>
  );
}
