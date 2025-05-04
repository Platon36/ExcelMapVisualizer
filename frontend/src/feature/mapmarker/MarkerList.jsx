//frontend\src\feature\mapmarker\MarkerList.jsx
import React, {useState} from 'react';
import { useSelector, useDispatch } from 'react-redux';
import { selectMarker } from './mapSlice';
import { deleteMarker, updateMarker } from './markerListSlice';
import './MarkerList.css';
import 'bootstrap/dist/css/bootstrap.min.css';
import 'bootstrap/dist/js/bootstrap.bundle.min';
import { MarkerCard } from './MarkerCard';
import { MarkerDetailsPanel } from './MarkerDetailsPanel';
import { ConfirmDeleteModal } from './ConfirmDeleteModal';
import { EditMarkerModal } from './EditMarkerModal';

export const MarkerList = () => {
  const [editingMarker, setEditingMarker] = useState(null);
  const [showDeleteModal, setShowDeleteModal] = useState(false);
  const [markerToDelete, setMarkerToDelete] = useState(null);

  const dispatch = useDispatch();
  const { title } = useSelector((state) => state.map);
  const { items: markers } = useSelector((state) => state.markers);
  const selectedMarker = useSelector((state) => state.map.selectedMarker);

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

  return (
    <div className="marker-list__container">
      <h2>{title}</h2>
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
              onClose={() => setEditingMarker(null)}
              onSave={handleUpdate}
            />
          )}

        </>
      )}
    </div>
  );
};