import { client } from "../client";

const MapsAPI = {
    getAllMaps: function () {
        return client.get("/maps")
    },
};

export default MapsAPI;
