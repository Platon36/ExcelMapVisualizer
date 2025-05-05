import { client } from "../client";

const MapMaprkerAPI = {
    async getAllMarkersForMap(mapId) {
      try {
        const response = await client.get(`/maps/${mapId}/markers`);
        return response.data;
      } catch (error) {
        console.error(`Error fetching markers for map ${mapId}:`, error);
        return [];
      }
    },
    async getMapData(mapId) {
      try {
        const response = await client.get(`/maps/${mapId}`);
        return response.data;
      } catch (error) {
        console.error(`Error fetching map ${mapId}:`, error);
        return null;
      }
    },

    async createMarker(mapId, markerData) {
      try {
        const response = await client.post(`/maps/${mapId}/markers`, markerData);
        return response.data;
      } catch (error) {
        console.error('Error creating marker:', error);
        throw error;
      }
    },
  
    async updateMarker(id, markerData) {
      try {
        const response = await client.patch(`/markers/${id}`, markerData);
        return response.data;
      } catch (error) {
        console.error('Error updating marker:', error);
        throw error;
      }
    },
  
    async deleteMarker(id) {
      try {
        await client.delete(`/markers/${id}`);
        return id;
      } catch (error) {
        console.error('Error deleting marker:', error);
        throw error;
      }
    },

    async getFilteredMarkersForMap(mapId, filters) {
      try {
        const params = {
          type: filters.type,
          minPrice: filters.min,
          maxPrice: filters.max,
          iconId: filters.iconId,
          minLat: filters.minLat,
          maxLat: filters.maxLat,
          minLng: filters.minLng,
          maxLng: filters.maxLng,
          attributes: filters.attributes,
          mapId: mapId
        };
        console.log('Sending params:', params);
        const response = await client.get(`/markers`, { params });
        return response.data;
      } catch (error) {
        console.error('Error fetching filtered markers:', error);
        throw error;
      }
    },
};

export default MapMaprkerAPI;