//frontend\src\page\MapMarkerPage.jsx
import React, { useEffect } from 'react';
import { useParams } from 'react-router';
import { useDispatch, useSelector, shallowEqual } from 'react-redux';

import { Map } from '../feature/mapmarker/Map';
import { MarkerList } from '../feature/mapmarker/MarkerList';

import { fetchMarkers, resetMarkersState } from '../feature/mapmarker/markerListSlice';
import { fetchMapData, resetMapState } from '../feature/mapmarker/mapSlice';

import './MapMarkerPage.css';

export const MapMarkerPage = () => {
  const { mapId } = useParams();
  const dispatch = useDispatch();

  const { status: mapStatus, error: mapError } = useSelector(
    (state) => state.map,
    shallowEqual
  );
  const { status: markersStatus, error: markersError } = useSelector(
    (state) => state.markers,
    shallowEqual
  );
  
  useEffect(() => {
    if (!mapId) return;

    const loadData = async () => {
      try {
        await Promise.all([
          dispatch(fetchMapData(mapId)).unwrap(),
          dispatch(fetchMarkers(mapId)).unwrap()
        ]);
      } catch (error) {
        console.error("Data loading failed:", error);
      }
    };

    loadData();

    return () => {
      dispatch(resetMapState());
      dispatch(resetMarkersState());
    };
  }, [, dispatch]);

  const isLoading = mapStatus === 'loading' || markersStatus === 'loading';
  const error = mapError || markersError;

  if (isLoading) return <div>Loading...</div>;
  if (error) return <div>Error: {error}</div>;

  
  return (
      <div className="page-container">
        <MarkerList />
        <Map />
      </div>
  );
};
