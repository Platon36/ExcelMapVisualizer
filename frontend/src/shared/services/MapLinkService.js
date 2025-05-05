import { client } from "../client";

const MapLinkServiceAPI = {
    // Получить одну ссылку по ID
    getById: (id) => client.get(`/map-links/id/${id}`),

    // Создать новую ссылку
    create: (data) => client.post("/map-links", data),

    // Обновить (PUT)
    update: (id, data) => client.put(`/map-links/id/${id}`, data),

    // Частично обновить (PATCH)
    patch: (id, data) => client.patch(`/map-links/id/${id}`, data),

    // Удалить
    delete: (id) => client.delete(`/map-links/${id}`),


    // 💡 Добавляем метод resolveShortUrl:
    resolveShortUrl: (shortUrl) => client.get(`/map-links/url/${shortUrl}`)
};

export default MapLinkServiceAPI;
