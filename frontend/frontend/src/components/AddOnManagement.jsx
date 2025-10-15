import React from 'react';

// Dummy add-on data
const addOns = [
  { id: 1, name: 'Tire Shine', active: true },
  { id: 2, name: 'Interior Polish', active: true },
  { id: 3, name: 'Wax', active: false },
];

export default function AddOnManagement() {
  return (
    <div className="card rounded p-6">
      <h2 style={{margin:0}}>Add-On Management</h2>
      <table className="mt-4" style={{width:'100%'}}>
        <thead>
          <tr><th>Name</th><th>Status</th><th>Actions</th></tr>
        </thead>
        <tbody>
          {addOns.map(addOn => (
            <tr key={addOn.id}>
              <td>{addOn.name}</td>
              <td>{addOn.active ? 'Active' : 'Inactive'}</td>
              <td>
                <button className="button-outline">Edit</button>
                <button className="button-outline ml-2">{addOn.active ? 'Deactivate' : 'Activate'}</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
      <button className="button mt-4">Add Add-On</button>
    </div>
  );
}
