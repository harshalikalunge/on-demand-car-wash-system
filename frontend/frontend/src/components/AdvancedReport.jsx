import React from 'react';

// Dummy report data
const reports = [
  { id: 1, type: 'Sales', value: '$1200', date: '2025-10-01' },
  { id: 2, type: 'Users', value: '150', date: '2025-10-01' },
  { id: 3, type: 'Locations', value: '12', date: '2025-10-01' },
];

export default function AdvancedReport() {
  return (
    <div className="card rounded p-6">
      <h2 style={{margin:0}}>Advanced Report Management</h2>
      <table className="mt-4" style={{width:'100%'}}>
        <thead>
          <tr><th>Type</th><th>Value</th><th>Date</th></tr>
        </thead>
        <tbody>
          {reports.map(report => (
            <tr key={report.id}>
              <td>{report.type}</td>
              <td>{report.value}</td>
              <td>{report.date}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
