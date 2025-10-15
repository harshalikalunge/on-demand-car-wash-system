import React from 'react';

// Dummy promo code data
const promoCodes = [
  { id: 1, code: 'SAVE10', active: true },
  { id: 2, code: 'WASH20', active: false },
];

export default function PromoCodeManagement() {
  return (
    <div className="card rounded p-6">
      <h2 style={{margin:0}}>Promo Code Management</h2>
      <table className="mt-4" style={{width:'100%'}}>
        <thead>
          <tr><th>Code</th><th>Status</th><th>Actions</th></tr>
        </thead>
        <tbody>
          {promoCodes.map(promo => (
            <tr key={promo.id}>
              <td>{promo.code}</td>
              <td>{promo.active ? 'Active' : 'Inactive'}</td>
              <td>
                <button className="button-outline">Edit</button>
                <button className="button-outline ml-2">{promo.active ? 'Deactivate' : 'Activate'}</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
      <button className="button mt-4">Add Promo Code</button>
    </div>
  );
}
