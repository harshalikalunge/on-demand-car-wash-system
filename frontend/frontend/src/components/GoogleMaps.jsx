import React from 'react';

export default function GoogleMaps({ address }) {
  // For demo, just show a static map iframe
  const mapSrc = `https://www.google.com/maps?q=${encodeURIComponent(address || 'New York')}&output=embed`;
  return (
    <div className="card rounded p-6">
      <h2 style={{margin:0}}>Location</h2>
      <div className="mt-4">
        <iframe
          title="Google Maps"
          src={mapSrc}
          width="100%"
          height="300"
          style={{border:0}}
          allowFullScreen=""
          loading="lazy"
        ></iframe>
      </div>
    </div>
  );
}
