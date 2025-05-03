//frontend\src\feature\mapmarker\markerListSlice.js
import { createSlice, createAsyncThunk } from '@reduxjs/toolkit';
import MapMarkerAPI from '../../shared/services/MapMarkerService';

export const fetchMarkers = createAsyncThunk(
  'markers/fetchMarkers',
  async (mapId, { rejectWithValue }) => {
    try {
      return await MapMarkerAPI.getAllMarkersForMap(mapId);
    } catch (error) {
      return rejectWithValue(error.message);
    }
  }
);

const markersSlice = createSlice({
  name: 'markers',
  initialState: {
    items: [],
    status: 'idle',
    error: null,
  },
  reducers: {},
  extraReducers: (builder) => {
    builder
      .addCase(fetchMarkers.pending, (state) => {
        state.status = 'loading';
      })
      .addCase(fetchMarkers.fulfilled, (state, action) => {
        console.log('Данные от API:', action.payload);
        state.items = action.payload;
        state.status = 'succeeded';
      })
      .addCase(fetchMarkers.rejected, (state, action) => {
        state.status = 'failed';
        state.error = action.payload;
      });
  },
});

export default markersSlice.reducer;