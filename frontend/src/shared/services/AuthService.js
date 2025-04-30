import { client } from "../client.js";

const AuthServiceAPI = {

    login: function (username, password) {
        return client.post("/authenticate", {username, password, rememberMe: true})
    },
    
    refreshToken: function() {
        return client.get("/refresh");
    },
}
export default AuthServiceAPI;
