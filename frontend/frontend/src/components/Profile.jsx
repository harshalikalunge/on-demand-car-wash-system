import React from 'react';

// Dummy profile data
const profile = {
  name: 'Alex P.',
  email: 'alex@example.com',
  phone: '1234567890',
  role: 'CUSTOMER',
};

export default function Profile() {
  return (
    <div className="card rounded p-6">
      <h2 style={{margin:0}}>Profile</h2>
      <div className="mt-4">
        <div><strong>Name:</strong> {profile.name}</div>
        <div><strong>Email:</strong> {profile.email}</div>
        <div><strong>Phone:</strong> {profile.phone}</div>
        <div><strong>Role:</strong> {profile.role}</div>
      </div>
      <button className="button mt-4">Edit Profile</button>
    </div>
  );
}
