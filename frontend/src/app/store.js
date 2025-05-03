import { configureStore } from '@reduxjs/toolkit';
import mapReducer from '../feature/mapmarker/mapSlice';
import markersReducer from '../feature/mapmarker/markerListSlice';

const configureAppStore = () => {
  const store = configureStore({
    reducer: {
      map: mapReducer,
      markers: markersReducer,
    },
  });

  return store;
};

export default configureAppStore;