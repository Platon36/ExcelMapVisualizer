//frontend\src\feature\mapmarker\mapSlice.js
import { createAsyncThunk, createSlice } from '@reduxjs/toolkit';
import MapMaprkerAPI from '../../shared/services/MapMarkerService';

  
export const fetchMapData = createAsyncThunk(
  'map/fetchMapData',
  async (mapId, { rejectWithValue }) => {
    try {
      return await MapMaprkerAPI.getMapData(mapId);
    } catch (error) {
      return rejectWithValue(error.message);
    }
  }
);

const mapSlice = createSlice({
    name: 'map',
    initialState: {
      mapId: null,
      title: 'New Untitled Map',
      viewport: {
        center: [51.65,39.19],
        zoom: 10,
      },
      selectedMarker: null,
      status: 'idle',
      error: null,
    },
    reducers: {
      setMapData: (state, action) => {
        state.mapId = action.payload.id;
        state.title = action.payload.title;
      },
      setMapId: (state, action) => {
        state.mapId = action.payload;
      },
      setViewport: (state, action) => {
        state.viewport = action.payload;
      },
      selectMarker: (state, action) => {
        state.selectedMarker = action.payload;
      },
      selectMarker: (state, action) => {
        state.selectedMarker = action.payload;
      },
    },
    extraReducers: (builder) => {
      builder
        .addCase(fetchMapData.pending, (state) => {
          state.status = 'loading';
        })
        .addCase(fetchMapData.fulfilled, (state, action) => {
          state.mapId = action.payload.id;
          state.title = action.payload.title;
          state.status = 'succeeded';
        })
        .addCase(fetchMapData.rejected, (state, action) => {
          state.status = 'failed';
          state.error = action.payload;
        });
    },
    
  });


  export const { setMapId, setViewport, selectMarker } = mapSlice.actions;
  export default mapSlice.reducer;