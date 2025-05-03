import { createAsyncThunk, createSlice } from '@reduxjs/toolkit';
import MapMaprkerAPI from '../../shared/services/MapMarkerService';

const mapSlice = createSlice({
    name: 'map',
    initialState: {
      mapId: null,
      viewport: {
        center: [51.65,39.19],
        zoom: 10,
      },
      selectedMarker: null,
    },
    reducers: {
      setMapId: (state, action) => {
        state.mapId = action.payload;
      },
      setViewport: (state, action) => {
        state.viewport = action.payload;
      },
      selectMarker: (state, action) => {
        state.selectedMarker = action.payload;
      },
    },
  });
  
  export const { setMapId, setViewport, selectMarker } = mapSlice.actions;
  export default mapSlice.reducer;