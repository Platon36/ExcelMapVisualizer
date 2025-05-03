import { client } from "../client";

const MapMaprkerAPI = {
    // getAllMarkersForMap: function () {
    //     return client.get("/maps/{mapId}/markers")
    // },
    async getAllMarkersForMap(mapId) {
      try {
        const response = await client.get(`/maps/${mapId}/markers`);
        return response.data;
      } catch (error) {
        console.error(`Error fetching markers for map ${mapId}:`, error);
        return [];
      }
    },
};

export default MapMaprkerAPI;