import React from 'react';

export default function AdminDashboard() {
  return (
    <div className="container" style={{maxWidth:900, margin:'40px auto'}}>
      <div className="card rounded p-6" style={{marginBottom:32, animation:'fadeInUp 0.6s'}}>
        <h2 style={{color:'#2563eb'}}>Orders Overview</h2>
        <table style={{width:'100%', borderCollapse:'collapse'}}>
          <thead><tr style={{background:'#eef2ff'}}><th>ID</th><th>User</th><th>Package</th><th>Status</th></tr></thead>
          <tbody>
            <tr><td>1024</td><td>Alex P.</td><td>Premium Detail</td><td style={{color:'#2563eb'}}>Accepted</td></tr>
            <tr><td>1023</td><td>Priya K.</td><td>Full Interior</td><td style={{color:'#22c55e'}}>Completed</td></tr>
          </tbody>
        </table>
      </div>
      <div className="card rounded p-6" style={{marginBottom:32, animation:'fadeInUp 0.8s'}}>
        <h2 style={{color:'#22c55e'}}>Washer Management</h2>
        <table style={{width:'100%', borderCollapse:'collapse'}}>
          <thead><tr style={{background:'#eef2ff'}}><th>Name</th><th>Ranking</th><th>Actions</th></tr></thead>
          <tbody>
            <tr><td>John W.</td><td>1</td><td><button className="button-outline">Delete</button></td></tr>
            <tr><td>Jane S.</td><td>2</td><td><button className="button-outline">Delete</button></td></tr>
          </tbody>
        </table>
        <button className="button mt-4">Add Washer</button>
      </div>
      <style>{`@keyframes fadeInUp { from { opacity:0; transform:translateY(30px);} to { opacity:1; transform:none; } }`}</style>
    </div>
  );
}
