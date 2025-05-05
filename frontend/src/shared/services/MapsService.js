import { client } from '../client';

const MapServiceAPI = {
    getAllMaps: function() {
        return client.get('/maps');
    },
    createMap: function(mapData) {
        return client.post('/maps', mapData);
    },
    getLinksByMapId: function(id) {
        return client.get(`/maps/${id}/links`);
    },
    deleteMap: async (mapId) => {
        return client.delete(`/maps/${mapId}`);
    }
};

export default MapServiceAPI;
