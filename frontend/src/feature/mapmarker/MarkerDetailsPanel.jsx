import React from 'react';
import './MarkerDetailsPanel.css';
import {markerIcons} from '../../assets/markerIcons';

export const MarkerDetailsPanel = ({ activeMarker, onClose, onEdit, onDelete }) => {
  return (
    <div className="marker-list__details-panel">
        <button className="marker-list__details-panel-close" 
            onClick={onClose}>
            &times;
        </button>

        <div className="panel-content-wrapper">
            <div className="main-details">
                <h3>{activeMarker.name}</h3>
                <div className="marker-list__detail-item">
                    {markerIcons[activeMarker.iconId] || markerIcons.default}
                    {activeMarker.type}
                </div>
                <div className="marker-list__detail-item">
                    {activeMarker.latitude.toFixed(4)}  {activeMarker.longitude.toFixed(4)}
                </div>
                <div className="marker-list__detail-item">
                    <span>Price: {activeMarker.price} ₽</span>
                </div>
            </div>

            <div className="attributes-sidebar">
            {activeMarker.attributes
                .split(', ')
                .map((attr, index) => (
                <span key={index} className="attribute-tag">
                    {attr.trim()}
                </span>
                ))}
            </div>
        </div>

        <div className="action-buttons">
            <button onClick={() => onEdit(activeMarker)} className="edit-button">
            <span>✎</span> Edit
            </button>
            <button onClick={() => onDelete(activeMarker.id)} className="delete-button">
            <span>🗑</span> Delete
            </button>
        </div>
    </div>
  );
};