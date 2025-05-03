//frontend\src\page\MapMarkerPage.jsx
import React, { useEffect } from 'react';
import { useParams } from 'react-router';
import { useDispatch, useSelector } from 'react-redux';

import { Map } from '../feature/mapmarker/Map';
import { MarkerList } from '../feature/mapmarker/MarkerList';

import { fetchMarkers } from '../feature/mapmarker/markerListSlice';
import { setMapId, fetchMapData } from '../feature/mapmarker/mapSlice';

import './MapMarkerPage.css';


export const MapMarkerPage = () => {
  const { mapId } = useParams();
  const dispatch = useDispatch();
  const { status: mapStatus, error: mapError } = useSelector((state) => state.map);
  const { status: markersStatus, error: markersError } = useSelector((state) => state.markers)
  
  useEffect(() => {
    if (!mapId) {
      console.log("mapId is missing - skipping fetch");
      return;
    }

    console.log("Fetching markers for mapId:", mapId);
    dispatch(setMapId(mapId));
    dispatch(fetchMapData(mapId));
    dispatch(fetchMarkers(mapId))
      .unwrap()
      .then(data => console.log("Markers loaded:", data))
      .catch(error => console.error("Error loading markers:", error));
  }, [dispatch, mapId]);

  if (mapStatus === 'loading' || markersStatus === 'loading') 
    return <div>Loading...</div>;
  
  if (mapError) return <div>Map Error: {mapError}</div>;
  if (markersError) return <div>Markers Error: {markersError}</div>;

  
    return (
      <div className="page-container">
        <MarkerList />
        <Map />
      </div>
    );
};
