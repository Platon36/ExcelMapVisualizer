//frontend\src\feature\mapmarker\MarkerList.jsx
import React from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { MapContainer, TileLayer, Marker, Popup } from 'react-leaflet';
import L from 'leaflet';
import 'leaflet/dist/leaflet.css';
import icon from '../../assets/marker-icon-blue.png';
import iconGreen from '../../assets/marker-icon-green.png';
import { setViewport, selectMarker } from './mapSlice';
import {markerIcons} from '../../assets/markerIcons';
import './Map.css';



const blueMarkerIcon = new L.Icon({
  iconUrl: icon,
  iconSize: [25, 41],
  iconAnchor: [12, 41],
  popupAnchor: [1, -34],
  shadowSize: [41, 41]
});

const greenMarkerIcon = new L.Icon({
  iconUrl: iconGreen,
  iconSize: [25, 41],
  iconAnchor: [12, 41],
  popupAnchor: [1, -34],
  shadowSize: [41, 41]
});

L.Marker.prototype.options.icon = blueMarkerIcon;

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
          icon = {blueMarkerIcon}
          eventHandlers={{
            click: () => dispatch(selectMarker(marker.id)),
          }}
        >
          <Popup>
            <h3>{markerIcons[marker.iconId] || marker.default}
              {marker.type}
            </h3>
            <p>
              {marker.latitude.toFixed(4)}, {marker.longitude.toFixed(4)}
            </p>
          </Popup>
        </Marker>
      ))}
    </MapContainer>
  );
};