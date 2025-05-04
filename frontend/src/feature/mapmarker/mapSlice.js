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
const initialState = {
  mapId: null,
  title: "New Untitled Map",
  viewport:  {
    center: [51.67,39.21],
    zoom: 12,
  },
  selectedMarker: null,
  status: "idle",
  error: null,
};

const mapSlice = createSlice({
    name: 'map',
    initialState,
    reducers: {
      setViewport: (state, action) => {
        state.viewport = {
          ...state.viewport,
          ...action.payload
        };
      },
      resetViewport: (state) => {
        state.viewport = initialState.viewport;
      },
      selectMarker: (state, action) => {
        state.selectedMarker = action.payload;
      },
      resetMapState: () => initialState,
    },
    extraReducers: (builder) => {
      builder
        .addCase(fetchMapData.pending, (state) => {
          state.status = 'loading';
          state.error = null;
        })
        .addCase(fetchMapData.fulfilled, (state, action) => {
          state.mapId = action.payload.mapId ?? state.mapId;
          state.title = action.payload.title ?? state.title;
          state.status = 'succeeded';
          state.error = null;
        })
        .addCase(fetchMapData.rejected, (state, action) => {
          state.status = 'failed';
          state.error = action.payload;
        });
    },
    
  });


  export const { setViewport, resetViewport, selectMarker, resetMapState } = mapSlice.actions;
  export default mapSlice.reducer;