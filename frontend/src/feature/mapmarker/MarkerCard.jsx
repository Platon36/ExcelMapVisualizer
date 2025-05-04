import React from 'react';
import { useDispatch } from 'react-redux';
import { selectMarker } from './mapSlice';
import './MarkerCard.css';
import {markerIcons} from '../../assets/markerIcons';

export const MarkerCard = ({ marker, selectedMarker }) => {
const dispatch = useDispatch();

const handleMarkerClick = () => {
dispatch(selectMarker(selectedMarker === marker.id ? null : marker.id));
};

return (
    <div
                key={marker.id}
                className={`marker-list__card ${
                  selectedMarker === marker.id ? 'marker-list__card--active' : ''
                }`}
                onClick={() => handleMarkerClick(marker.id)}
              >
                <div className="marker-list__header">
                  <span className="marker-list__icon">
                    {markerIcons[marker.iconId] || markerIcons.default}
                    {marker.type}
                  </span>
                  <span className="marker-list__title">{marker.name}</span>
                </div>
                <div className="marker-list__details">
                  <div className="marker-list__detail-item">
                    <span>📍</span>
                    {marker.latitude.toFixed(2)}, {marker.longitude.toFixed(2)}
                  </div>
                  <div className="marker-list__price">
                    {marker.price} ₽
                  </div>
                </div>
              </div>
    )
};