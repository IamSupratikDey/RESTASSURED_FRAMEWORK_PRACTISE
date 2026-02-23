package com.api.endpoints;

public class Routes {

    public static String base_url = "https://reqres.in";

    // User module endpoints
    public static String users_url = base_url + "/api/users";
    public static String single_user_url = base_url + "/api/users/{id}";
    public static String register_url = base_url + "/api/register";
    public static String login_url = base_url + "/api/login";

}
