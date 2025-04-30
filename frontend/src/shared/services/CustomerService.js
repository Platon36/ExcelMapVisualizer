import { client } from "../client.js";

const CustomerServiceAPI = {

    getAllCustomers: function () {
        return client.get("/customers")
    },
    getCustomerById: function (id) {
        return client.get("/customers/" + id)
    }
}
export default CustomerServiceAPI;
