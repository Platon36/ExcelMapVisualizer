import React from 'react';
import './EditMarkerModal.css';
import {markerIcons} from '../../assets/markerIcons';


export const EditMarkerModal = ({ marker, mode = 'edit', onClose, onSave }) => {
    
    const empty = {
        type: '',
        iconId: Object.keys(markerIcons)[0],
        latitude: 0,
        longitude: 0,
        price: 0,
        attributes: '',
      };
    
    const [editingMarker, setEditingMarker] = React.useState(
        mode === 'edit' ? marker : { ...empty, mapId: marker?.mapId }
    );

    const handleSubmit = (e) => {
        e.preventDefault();
        onSave(editingMarker);
    };

    return (
        <div className="modal show" style={{ display: 'block', backgroundColor: 'rgba(167, 167, 167, 0.5)' }}>
            <div className="modal-dialog">
              <div className="modal-content">
                <div className="modal-header">
                  <h5 className="modal-title">
                    {mode === 'edit' ? 'Update marker' : 'Add marker'}
                  </h5>
                  <button 
                    type="button" 
                    className="btn-close" 
                    onClick={onClose}
                  ></button>
                </div>
                
                <div className="modal-body">
                  <form onSubmit={handleSubmit}>
                    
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
                          required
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
                        onClick={onClose}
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
    );
}