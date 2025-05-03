import React, { useEffect } from 'react';
import { Map } from '../feature/mapmarker/Map';
import { MarkerList } from '../feature/mapmarker/MarkerList';
import { useParams } from 'react-router';
import './MapMarkerPage.css';

import { fetchMarkers } from '../feature/mapmarker/markerListSlice';
import { setMapId } from '../feature/mapmarker/mapSlice';
import { useDispatch, useSelector } from 'react-redux';

export const MapMarkerPage = () => {
  const {mapId} = useParams();
  const dispatch = useDispatch();
  const { items: reduxMarkers, status, error } = useSelector((state) => state.markers); // Получаем данные из Redux

  console.log('Params:', mapId);
  useEffect(() => {
    if (!mapId) {
      console.log("mapId is missing - skipping fetch");
      return;
    }
    console.log("Fetching markers for mapId:", mapId);
    dispatch(setMapId(mapId));
    dispatch(fetchMarkers(mapId))
      .unwrap()
      .then(data => console.log("Markers loaded:", data))
      .catch(error => console.error("Error loading markers:", error));
  }, [dispatch, mapId]);

  console.log("Redux markers:", reduxMarkers);
  if (status === 'loading') return <div>Loading...</div>; // Используйте статус из Redux
  if (error) return <div>Error: {error}</div>;

  
    return (
      <div className="page-container">
        <MarkerList />
        <Map />
      </div>
    );
};
