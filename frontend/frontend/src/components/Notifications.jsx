import React from 'react';

// Dummy notifications
const notifications = [
  { id: 1, message: 'Washer accepted your request.' },
  { id: 2, message: 'Service started.' },
  { id: 3, message: 'Receipt received.' },
];

export default function Notifications() {
  return (
    <div className="card rounded p-6">
      <h2 style={{margin:0}}>Notifications</h2>
      <ul className="mt-4">
        {notifications.map(n => (
          <li key={n.id}>{n.message}</li>
        ))}
      </ul>
    </div>
  );
}
