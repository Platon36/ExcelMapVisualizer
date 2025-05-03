//frontend\src\feature\mapmarker\MarkerList.jsx
import React from 'react';
import { useSelector, useDispatch } from 'react-redux';
import { selectMarker } from './mapSlice';
import './MarkerList.css';

const markerIcons = {
  icon_cafe: '🥯',
  icon_museum: '🏛️',
  icon_park: '🌳',
  icon_cinema: '📽️',
  icon_shop: '🛍️',
  default: '📍',
};

export const MarkerList = () => {
  const dispatch = useDispatch();
  const { title } = useSelector((state) => state.map);
  const { items: markers } = useSelector((state) => state.markers);
  const selectedMarker = useSelector((state) => state.map.selectedMarker);

  const activeMarker = markers.find(m => m.id === selectedMarker);

  const handleMarkerClick = (markerId) => {
    if (selectedMarker === markerId) {
      dispatch(selectMarker(null)); // сбрасывания при повторном клике
    } else {
      dispatch(selectMarker(markerId));
    }
  };

  return (
    <div className="marker-list__container">
      <h2>{title}</h2>
      {markers.length === 0 ? (
        <div className="marker-list__empty-state">No markers found</div>
      ) : (
        <>
        <div className="marker-list__content-wrapper">
        <div className="marker-list__grid-wrapper">
          <div className="marker-list__grid">
            {markers.map((marker) => (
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
            ))}
          </div>
          </div>
          </div>

          {activeMarker && (
            <div className="marker-list__details-panel">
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
                    <span>Цена:   {activeMarker.price} ₽</span>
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
            </div>
          )}

        </>
      )}
    </div>
  );
};