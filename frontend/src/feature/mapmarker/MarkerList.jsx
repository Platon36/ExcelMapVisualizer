import React from 'react';
import './MarkerList.css';
import { useSelector } from 'react-redux';

export const MarkerList = ()  => {
  const { items: markers, status, error } = useSelector((state) => state.markers);
  console.log('Маркеры в компоненте:', markers);
  if (status === 'loading') return <div>Loading markers...</div>;
  if (error) return <div>Error: {error}</div>;

  return (
    <div className="marker-list">
      <h2>Markers List</h2>
      {markers.length === 0 ? (
        <div className="empty-state">No markers found</div>
      ) : 
      (
        <ul>
          {markers.map((marker) => (
            <li key={marker.id} className="marker-item">
              <h3>{marker.name}</h3>
              <p>Lat: {marker.latitude.toFixed(4)}</p>
              <p>Lng: {marker.longitude.toFixed(4)}</p>
            </li>
          ))}
        </ul>
      )}
    </div>
  );
};