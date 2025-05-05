//frontend\src\feature\mapmarker\MarkerList.jsx
import React, {useState} from 'react';
import { useSelector, useDispatch } from 'react-redux';
import { useNavigate } from "react-router";
import { selectMarker } from './mapSlice';
import { deleteMarker, updateMarker, createMarker } from './markerListSlice';
import './MarkerList.css';
import 'bootstrap/dist/css/bootstrap.min.css';
import 'bootstrap/dist/js/bootstrap.bundle.min';
import { MarkerCard } from './MarkerCard';
import { MarkerDetailsPanel } from './MarkerDetailsPanel';
import { ConfirmDeleteModal } from './ConfirmDeleteModal';
import { EditMarkerModal } from './EditMarkerModal';
import { FiltersPanel } from './FiltersPanel';

export const MarkerList = () => {
  const [selectedType, setSelectedType] = useState('');
  const [priceRange, setPriceRange] = useState({ min: '', max: '' });
  const [editingMarker, setEditingMarker] = useState(null);
  const [showDeleteModal, setShowDeleteModal] = useState(false);
  const [showAddModal, setShowAddModal] = useState(false);
  const [markerToDelete, setMarkerToDelete] = useState(null);
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const { title, mapId } = useSelector((state) => state.map);
  const { items: markers } = useSelector((state) => state.markers);
  const selectedMarker = useSelector((state) => state.map.selectedMarker);
  const [filters, setFilters] = useState({
    type: '',
    min: null,
    max: null,
    iconId: null,
    minLat: null,
    maxLat: null,
    minLng: null,
    maxLng: null,
    attributes: ''
  });

  const activeMarker = markers.find(m => m.id === selectedMarker);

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

  const handleCreate = async (data) => {
      try {
        const created = await dispatch(createMarker({ mapId, markerData: data })).unwrap();
        dispatch(selectMarker(created.id));
        setShowAddModal(false);
      } catch (error) {
        console.error('Create failed:', error);
      }
  }

  return (
    <div className="marker-list__container">
      <div className="marker-list__header">
        <h2>{title}</h2>

        <div className="header-controls">
          <button className="btn btn-success btn-sm" onClick={() => setShowAddModal(true)}>
            Add new marker
          </button>
          <button className="btn btn-outline-info btn-sm" onClick={() => navigate(`/app/maps/${mapId}/links`)}>
            MapLinks
          </button>
          <FiltersPanel
            mapId={mapId}
            filters={filters}
            setFilters={setFilters}
          />
        </div>
        
      </div>
      {markers.length === 0 ? (
        <div className="marker-list__empty-state"><i>No markers found</i></div>
      ) : (
        <>
        <div className="marker-list__content-wrapper">
          <div className="marker-list__grid-wrapper">
            <div className="marker-list__grid">
              {markers.map((marker) => (
                <MarkerCard key={marker.id} marker={marker} selectedMarker={selectedMarker}/>
              ))}
            </div>
          </div>
        </div>

          {activeMarker && (
            <MarkerDetailsPanel
              activeMarker={activeMarker}
              onClose={() => dispatch(selectMarker(null))}
              onEdit={setEditingMarker}
              onDelete={handleDelete}
            />
          )}

          <ConfirmDeleteModal
            show={showDeleteModal}
            onHide={() => setShowDeleteModal(false)}
            onConfirm={confirmDelete}
          />

          {editingMarker && (
            <EditMarkerModal
              marker={editingMarker}
              mode="edit"
              onClose={() => setEditingMarker(null)}
              onSave={handleUpdate}
            />
          )}

          {showAddModal && (
            <EditMarkerModal
              marker={{ mapId }}
              mode="create"
              onClose={() => setShowAddModal(false)}
              onSave={handleCreate}
            />
          )}

        </>
      )}
    </div>
  );
};