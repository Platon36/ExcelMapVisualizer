import { client } from '../client';

const MapServiceAPI = {
    // Получаем все карты
    getAllMaps: function() {
        return client.get('/maps');  // Проверь, что путь правильный
    },
    createMap: function(mapData) {
        return client.post('/maps', mapData);
    },
    // Получаем все ссылки по ID карты
    getLinksByMapId: function(id) {
        return client.get(`/maps/${id}/links`);
    }
};

export default MapServiceAPI;
