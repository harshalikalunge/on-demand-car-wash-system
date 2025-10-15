import React from 'react';

// Dummy car data
const cars = [
  { id: 1, model: 'Honda Civic', image: '', active: true },
  { id: 2, model: 'Toyota Camry', image: '', active: false },
];

export default function CarManagement() {
  return (
    <div className="card rounded p-6">
      <h2 style={{margin:0}}>Car Management</h2>
      <table className="mt-4" style={{width:'100%'}}>
        <thead>
          <tr><th>Model</th><th>Status</th><th>Actions</th></tr>
        </thead>
        <tbody>
          {cars.map(car => (
            <tr key={car.id}>
              <td>{car.model}</td>
              <td>{car.active ? 'Active' : 'Inactive'}</td>
              <td>
                <button className="button-outline">Edit</button>
                <button className="button-outline ml-2">{car.active ? 'Deactivate' : 'Activate'}</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
      <button className="button mt-4">Add Car</button>
    </div>
  );
}
