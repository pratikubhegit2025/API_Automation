package api.endpoints;

/**
 * This class stores all API route URLs in one place.
 * Good practice: centralize all URLs to avoid duplication.
 */
public class Routes {

    // Base API URL for PetStore
    public static String base_url = "https://petstore.swagger.io/v2";

    // Endpoint for creating a new user
    public static String post_url = base_url + "/user";

    // Endpoint for reading user details by username
    public static String get_url = base_url + "/user/{username}";

    // Endpoint for updating user details
    public static String update_url = base_url + "/user/{username}";

    // Endpoint for deleting a user
    public static String delete_url = base_url + "/user/{username}";
}
