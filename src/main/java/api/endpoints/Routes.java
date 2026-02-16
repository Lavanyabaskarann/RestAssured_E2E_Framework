package api.endpoints;

public class Routes {
    public static String base_url = "https://fakestoreapi.com";

    // User module
    public static String post_url = base_url + "/users";
    public static String get_url = base_url + "/users/{username}";
    public static String delete_url = base_url + "/users/{username}";

    // Store module
    public static String login_url = base_url + "/auth/login";
    public static String products_url = base_url + "/products";
}