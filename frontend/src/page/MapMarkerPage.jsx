import React, { useEffect, useState } from 'react';
import { useParams, useLocation } from 'react-router';
import { useDispatch, useSelector, shallowEqual } from 'react-redux';

import { Map } from '../feature/mapmarker/Map';
import { MarkerList } from '../feature/mapmarker/MarkerList';

import { fetchMarkers, resetMarkersState } from '../feature/mapmarker/markerListSlice';
import { fetchMapData, resetMapState } from '../feature/mapmarker/mapSlice';
import MapLinkServiceAPI from '../shared/services/MapLinkService';

import './MapMarkerPage.css';

export const MapMarkerPage = () => {
  const { mapId: paramMapId, shortUrl } = useParams();
  const location = useLocation();
  const stateMapId = location.state?.mapId;

  const [resolvedMapId, setResolvedMapId] = useState(paramMapId || stateMapId || null);
  const [resolving, setResolving] = useState(false);
  const [resolveError, setResolveError] = useState(null);

  const dispatch = useDispatch();

  const { status: mapStatus, error: mapError } = useSelector((state) => state.map, shallowEqual);
  const { status: markersStatus, error: markersError } = useSelector((state) => state.markers, shallowEqual);

  // 🌐 Resolve short URL if needed
  useEffect(() => {
    const resolveShortUrl = async () => {
      if (!resolvedMapId && shortUrl) {
        setResolving(true);
        try {
          const response = await MapLinkServiceAPI.resolveShortUrl(shortUrl);
          setResolvedMapId(response.data.mapId);
        } catch (err) {
          console.error("Ошибка при разрешении короткой ссылки:", err);
          setResolveError("Не удалось найти карту по короткой ссылке.");
        } finally {
          setResolving(false);
        }
      }
    };

    resolveShortUrl();
  }, [shortUrl, resolvedMapId]);

  // ⬇️ Загрузка данных карты и маркеров
  useEffect(() => {
    if (!resolvedMapId) return;

    const loadData = async () => {
      try {
        await Promise.all([
          dispatch(fetchMapData(resolvedMapId)).unwrap(),
          dispatch(fetchMarkers(resolvedMapId)).unwrap()
        ]);
      } catch (error) {
        console.error("Ошибка загрузки данных карты:", error);
      }
    };

    loadData();

    return () => {
      dispatch(resetMapState());
      dispatch(resetMarkersState());
    };
  }, [resolvedMapId, dispatch]);

  const isLoading = mapStatus === 'loading' || markersStatus === 'loading' || resolving;
  const error = mapError || markersError || resolveError;

  if (isLoading) return <div>Загрузка...</div>;
  if (error) return <div style={{ color: 'red' }}>Ошибка: {error}</div>;

  return (
    <div className="page-container">
      <MarkerList />
      <Map />
    </div>
  );
};
