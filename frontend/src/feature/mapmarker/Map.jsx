//frontend\src\feature\mapmarker\MarkerList.jsx
import React from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { setViewport, selectMarker } from './mapSlice';

import { MapContainer, TileLayer, Marker, Popup } from 'react-leaflet';
import L from 'leaflet';

import 'leaflet/dist/leaflet.css';
import './Map.css';



delete L.Icon.Default.prototype._getIconUrl;
L.Icon.Default.mergeOptions({
  iconRetinaUrl: 'https://cdnjs.cloudflare.com/ajax/libs/leaflet/1.7.1/images/marker-icon-2x.png',
  iconUrl: 'https://cdnjs.cloudflare.com/ajax/libs/leaflet/1.7.1/images/marker-icon.png',
  shadowUrl: 'https://cdnjs.cloudflare.com/ajax/libs/leaflet/1.7.1/images/marker-shadow.png',
});

export const Map = () => {
  const dispatch = useDispatch();
  const { viewport, selectedMarker } = useSelector((state) => state.map);
  const markers = useSelector((state) => state.markers.items);

  const handleViewportChange = (newViewport) => {
    dispatch(setViewport({
      center: newViewport.center,
      zoom: newViewport.zoom,
    }));
  };

  return (
    <MapContainer
      {...viewport}
      className="map-container"
      whenCreated={(map) => {
        map.on('moveend', () => {
          handleViewportChange({
            center: [map.getCenter().lat, map.getCenter().lng],
            zoom: map.getZoom()
          });
        });
      }}
    >
      <TileLayer
        url="https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png"
        attribution='&copy; <a href="https://www.openstreetmap.org/copyright">OpenStreetMap</a> contributors'
      />
      {markers.map((marker) => (
        <Marker 
          key={marker.id} 
          position={[marker.latitude, marker.longitude]}
          eventHandlers={{
            click: () => dispatch(selectMarker(marker.id)),
          }}
        >
          <Popup>
            <h3>{marker.name}</h3>
            <p>Coordinates: {marker.latitude.toFixed(4)}, {marker.longitude.toFixed(4)}</p>
          </Popup>
        </Marker>
      ))}
    </MapContainer>
  );
};