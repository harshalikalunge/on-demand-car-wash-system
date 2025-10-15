import React from 'react';

// Dummy reviews
const reviews = [
  { user: 'Alex P.', rating: 5, comment: 'Super convenient! Booked in seconds.' },
  { user: 'Priya K.', rating: 4, comment: 'Arrived on time, great attention to detail.' },
  { user: 'Marco D.', rating: 5, comment: 'Loved the premium detail package.' },
];

export default function Reviews() {
  return (
    <div className="card rounded p-6">
      <h2 style={{margin:0}}>Reviews & Ratings</h2>
      <ul className="mt-4">
        {reviews.map((r, idx) => (
          <li key={idx}>
            <strong>{r.user}</strong> - {r.rating}★<br />
            <span>{r.comment}</span>
          </li>
        ))}
      </ul>
    </div>
  );
}
