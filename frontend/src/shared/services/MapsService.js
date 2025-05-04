import { client } from "../client";

const MapsAPI = {
    getAllMaps: function () {
        return client.get("/maps")
    },
  createMap: function(mapData) {
    return client.post("/maps", mapData);
  }
};

export default MapsAPI;
