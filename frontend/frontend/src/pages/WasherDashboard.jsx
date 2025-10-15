import React from 'react';

export default function WasherDashboard() {
  return (
    <div className="container" style={{maxWidth:900, margin:'40px auto'}}>
      <div className="card rounded p-6" style={{marginBottom:32, animation:'fadeInUp 0.6s'}}>
        <h2 style={{color:'#2563eb'}}>Assigned Orders</h2>
        <table style={{width:'100%', borderCollapse:'collapse'}}>
          <thead><tr style={{background:'#eef2ff'}}><th>ID</th><th>User</th><th>Package</th><th>Status</th><th>Actions</th></tr></thead>
          <tbody>
            <tr><td>1024</td><td>Alex P.</td><td>Premium Detail</td><td style={{color:'#2563eb'}}>Accepted</td><td><button className="button">Complete</button></td></tr>
            <tr><td>1023</td><td>Priya K.</td><td>Full Interior</td><td style={{color:'#22c55e'}}>In Process</td><td><button className="button">Complete</button></td></tr>
          </tbody>
        </table>
      </div>
      <div className="card rounded p-6" style={{marginBottom:32, animation:'fadeInUp 0.8s'}}>
        <h2 style={{color:'#22c55e'}}>Earnings Summary</h2>
        <div style={{fontSize:20, color:'#2563eb', fontWeight:700}}>₹2,500</div>
        <div style={{color:'#888'}}>This month</div>
      </div>
      <style>{`@keyframes fadeInUp { from { opacity:0; transform:translateY(30px);} to { opacity:1; transform:none; } }`}</style>
    </div>
  );
}
