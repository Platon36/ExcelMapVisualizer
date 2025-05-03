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
};

export default MapMaprkerAPI;