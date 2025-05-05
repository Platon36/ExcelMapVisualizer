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

export const createMarker = createAsyncThunk(
  'markers/createMarker',
  async ({ mapId, markerData }, { rejectWithValue }) => {
    try {
      return await MapMarkerAPI.createMarker(mapId, markerData);
    } catch (error) {
      return rejectWithValue(error.message);
    }
  }
);

export const updateMarker = createAsyncThunk(
  'markers/updateMarker',
  async ({ id, markerData }, { rejectWithValue }) => {
    try {
      return await MapMarkerAPI.updateMarker(id, markerData);
    } catch (error) {
      return rejectWithValue(error.message);
    }
  }
);

export const deleteMarker = createAsyncThunk(
  'markers/deleteMarker',
  async (id, { rejectWithValue }) => {
    try {
      await MapMarkerAPI.deleteMarker(id);
      return id;
    } catch (error) {
      return rejectWithValue(error.message);
    }
  }
);


export const fetchMarkersFiltered = createAsyncThunk(
  'markers/fetchMarkersFiltered',
  async ({ mapId, filters }, { rejectWithValue }) => {
    try {
      return await MapMarkerAPI.getFilteredMarkersForMap(mapId, filters);
    } catch (error) {
      return rejectWithValue(error.message);
    }
  }
);

const initialState = {
  items: [],
  fetchStatus: 'idle',
  createStatus: 'idle',
  updateStatus: 'idle',
  deleteStatus: 'idle',
  error: null,
}

const markersSlice = createSlice({
  name: 'markers',
  initialState,
  reducers: {
    resetMarkersState: (state) => {
      return { ...initialState };
    },
  },
  extraReducers: (builder) => {
    builder
    // Fetch Markers
      .addCase(fetchMarkers.pending, (state) => {
        state.fetchStatus = 'loading';
      })
      .addCase(fetchMarkers.fulfilled, (state, action) => {
        state.items = action.payload;
        state.fetchStatus = 'succeeded';
      })
      .addCase(fetchMarkers.rejected, (state, action) => {
        state.fetchStatus = 'failed';
        state.error = action.payload;
      })
    // Create Marker
      .addCase(createMarker.pending, (state) => {
        state.createStatus = 'loading';
      })
      .addCase(createMarker.fulfilled, (state, action) => {
        state.items.push(action.payload);
        state.createStatus = 'succeeded';
      })
      .addCase(createMarker.rejected, (state, action) => {
        state.createStatus = 'failed';
        state.error = action.payload;
      })
    // Update Marker
      .addCase(updateMarker.pending, (state) => {
        state.updateStatus = 'loading';
      })
      .addCase(updateMarker.fulfilled, (state, action) => {
        const index = state.items.findIndex(m => m.id === action.payload.id);
        state.items[index] = action.payload;
        state.updateStatus = 'succeeded';
      })
      .addCase(updateMarker.rejected, (state, action) => {
        state.updateStatus = 'failed';
        state.error = action.payload;
      })
    // Delete Marker
      .addCase(deleteMarker.pending, (state) => {
        state.deleteStatus = 'loading';
      })
      .addCase(deleteMarker.fulfilled, (state, action) => {
        state.items = state.items.filter(m => m.id !== action.payload);
        state.deleteStatus = 'succeeded';
      })
      .addCase(deleteMarker.rejected, (state, action) => {
        state.deleteStatus = 'failed';
        state.error = action.payload;
      })
    // Fetch Filtered Markers
      .addCase(fetchMarkersFiltered.pending, (state) => {
        state.fetchStatus = 'loading';
      })
      .addCase(fetchMarkersFiltered.fulfilled, (state, action) => {
        state.items = action.payload;
        state.fetchStatus = 'succeeded';
      })
      .addCase(fetchMarkersFiltered.rejected, (state, action) => {
        state.fetchStatus = 'failed';
        state.error = action.payload;
      });

  },
});

export default markersSlice.reducer;
export const { resetMarkersState } = markersSlice.actions;