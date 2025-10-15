import React from 'react';
// Use a direct image URL for <img>, not import
const trophy = 'https://cdn-icons-png.flaticon.com/512/1828/1828884.png';

// Dummy data for leaderboard
const leaders = [
  { name: 'Alex P.', waterSaved: 120 },
  { name: 'Priya K.', waterSaved: 110 },
  { name: 'Marco D.', waterSaved: 100 },
];

export default function Leaderboard() {
  return (
    <div className="card rounded p-6" style={{maxWidth:500, margin:'40px auto', textAlign:'center'}}>
      <img src={trophy} alt="Trophy" style={{width:64, marginBottom:16}} />
      <h2 style={{margin:0, color:'#2563eb'}}>Leaderboard</h2>
      <p className="mt-2" style={{color:'#6b7280'}}>Top users who saved maximum water gallons by washing cars.</p>
      <table className="mt-4" style={{width:'100%', borderCollapse:'collapse'}}>
        <thead>
          <tr style={{background:'#eef2ff'}}><th>Name</th><th>Water Saved (Gallons)</th></tr>
        </thead>
        <tbody>
          {leaders.map((leader, idx) => (
            <tr key={idx} style={{background: idx%2 ? '#f7f8fb' : '#fff'}}>
              <td style={{padding:'8px 0'}}>{leader.name}</td>
              <td style={{padding:'8px 0', fontWeight:700, color:'#22c55e'}}>{leader.waterSaved}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
