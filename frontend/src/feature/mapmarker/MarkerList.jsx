//frontend\src\feature\mapmarker\MarkerList.jsx
import React, {useState} from 'react';
import { useSelector, useDispatch } from 'react-redux';
import { selectMarker } from './mapSlice';
import { deleteMarker, updateMarker } from './markerListSlice';
import './MarkerList.css';
import 'bootstrap/dist/css/bootstrap.min.css';
import 'bootstrap/dist/js/bootstrap.bundle.min';
import * as bootstrap from 'bootstrap';

const markerIcons = {
  icon_theatre: '🎭',
  icon_cafe: '☕',
  icon_restaurant: '🍷',
  icon_museum: '🏛️',
  icon_park: '🌳',
  icon_cinema: '📽️',
  icon_shop: '🛍️',
  icon_star: '⭐',
  default: '📍',
};

export const MarkerList = () => {
  const [editingMarker, setEditingMarker] = useState(null);
  const [showDeleteModal, setShowDeleteModal] = useState(false);
  const [markerToDelete, setMarkerToDelete] = useState(null);

  const dispatch = useDispatch();
  const { title } = useSelector((state) => state.map);
  const { items: markers } = useSelector((state) => state.markers);
  const selectedMarker = useSelector((state) => state.map.selectedMarker);

  const activeMarker = markers.find(m => m.id === selectedMarker);

  const handleMarkerClick = (markerId) => {
    if (selectedMarker === markerId) {
      dispatch(selectMarker(null));
    } else {
      dispatch(selectMarker(markerId));
    }
  };

  const handleDelete = (markerId) => {
    setMarkerToDelete(markerId);
    setShowDeleteModal(true);
  };
  const confirmDelete = async () => {
    try {
      await dispatch(deleteMarker(markerToDelete));
      dispatch(selectMarker(null));
      setShowDeleteModal(false);
    } catch (error) {
      console.error('Delete failed:', error);
    }
  };
  
  const handleUpdate = async (updatedData) => {
    try {
      const updatedMarker = await dispatch(
        updateMarker({
          id: editingMarker.id,
          markerData: {
            ...updatedData,
            type: updatedData.type,
            iconId: updatedData.iconId
          }
        })
      ).unwrap();
      
      setEditingMarker(null);
      dispatch(selectMarker(updatedMarker.id));
    } catch (error) {
      console.error('Update failed:', error);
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
              <button className="marker-list__details-panel-close" onClick={() => dispatch(selectMarker(null))}>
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
                    <span>Price:   {activeMarker.price} ₽</span>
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
              <button 
                onClick={() => setEditingMarker(activeMarker)}
                className="edit-button"
              >
                <span>✎</span> Edit
              </button>
              <button 
                onClick={() => handleDelete(activeMarker.id)}
                className="delete-button"
              >
                <span>🗑</span> Delete
              </button>
              </div>
              
            </div>
          )}

          <div
            className={`modal fade confirm-delete-modal ${showDeleteModal ? 'show' : ''}`} 
            style={{ display: showDeleteModal ? 'block' : 'none' }}
          >
            <div className="modal-dialog">
              <div className="modal-content">
                <div className="modal-header">
                  <h5 className="modal-title">Confirm marker deletion</h5>
                  <button 
                    type="button" 
                    className="btn-close" 
                    onClick={() => setShowDeleteModal(false)}
                  ></button>
                </div>
                <div className="modal-body">
                  <p>Delete this marker?</p>
                </div>
                <div className="modal-footer">
                  <button 
                    type="button" 
                    className="btn btn-secondary" 
                    onClick={() => setShowDeleteModal(false)}
                  >
                    Cancel
                  </button>
                  <button 
                    type="button" 
                    className="btn btn-danger" 
                    onClick={confirmDelete}
                  >
                    Delete
                  </button>
                </div>
              </div>
            </div>
          </div>

          <div 
            className={`modal-backdrop fade ${showDeleteModal ? 'show' : ''}`} 
            style={{ display: showDeleteModal ? 'block' : 'none' }}
          ></div>

          {editingMarker && (
          <div className="modal show" style={{ display: 'block', backgroundColor: 'rgba(167, 167, 167, 0.5)' }}>
            <div className="modal-dialog">
              <div className="modal-content">
                <div className="modal-header">
                  <h5 className="modal-title">Update marker</h5>
                  <button 
                    type="button" 
                    className="btn-close" 
                    onClick={() => setEditingMarker(null)}
                  ></button>
                </div>
                
                <div className="modal-body">
                  <form onSubmit={(e) => { e.preventDefault(); handleUpdate(editingMarker); }}>
                    
                    <div className="row mb-3">
                      <div className="col-8">
                        <label htmlFor="type" className="form-label">Type</label>
                        <input
                          type="text"
                          className="form-control"
                          id="type"
                          list="type-suggestions"
                          value={editingMarker.type}
                          onChange={(e) => setEditingMarker({...editingMarker, type: e.target.value})}
                          placeholder="Select or type custom type"
                        />
                        <datalist id="type-suggestions">
                          <option value="Cafe"/>
                          <option value="Museum"/>
                          <option value="Park"/>
                          <option value="Cinema"/>
                          <option value="Shop"/>
                          <option value="Other"/>
                        </datalist>
                      </div>
                      
                      <div className="col-3">
                        <label htmlFor="icon" className="form-label">Icon</label>
                        <select
                          className="form-select"
                          id="icon"
                          value={editingMarker.iconId}
                          onChange={(e) => setEditingMarker({...editingMarker, iconId: e.target.value})}
                        >
                          {Object.entries(markerIcons).map(([key, emoji]) => (
                            <option key={key} value={key}>
                              {emoji}
                            </option>
                          ))}
                        </select>
                      </div>
                    </div>

                    <div className="row mb-3">
                      <div className="col">
                        <label htmlFor="latitude" className="form-label">Latitude</label>
                        <input
                          type="number"
                          className="form-control"
                          id="latitude"
                          value={editingMarker.latitude}
                          onChange={(e) => setEditingMarker({...editingMarker, latitude: parseFloat(e.target.value)})}
                          step="0.0001"
                          required
                        />
                      </div>
                      <div className="col">
                        <label htmlFor="longitude" className="form-label">Longitude</label>
                        <input
                          type="number"
                          className="form-control"
                          id="longitude"
                          value={editingMarker.longitude}
                          onChange={(e) => setEditingMarker({...editingMarker, longitude: parseFloat(e.target.value)})}
                          step="0.0001"
                          required
                        />
                      </div>
                    </div>

                    <div className="mb-3">
                      <label htmlFor="price" className="form-label">Price, ₽</label>
                      <input
                        type="number"
                        className="form-control"
                        id="price"
                        value={editingMarker.price}
                        onChange={(e) => setEditingMarker({...editingMarker, price: parseFloat(e.target.value) || 0})}
                        min="0"
                        step="1"
                        required
                      />
                    </div>

                    <div className="mb-3">
                    <label htmlFor="attributes" className="form-label d-flex align-items-center gap-1">
                      Additional info
                    </label>
                    <input
                        type="text"
                        className="form-control"
                        id="attributes"
                        value={editingMarker.attributes}
                        onChange={(e) => setEditingMarker({...editingMarker, attributes: e.target.value})}
                      />
                    </div>

                    <div className="d-flex justify-content-end gap-2">
                      <button 
                        type="button" 
                        className="btn btn-secondary" 
                        onClick={() => setEditingMarker(null)}
                      >
                        Cancel
                      </button>
                      <button type="submit"
                        className="btn btn-primary"
                      >
                        Save
                      </button>
                    </div>
                  </form>

                </div>
              </div>
            </div>
          </div>
)}
        </>
      )}
    </div>
  );
};