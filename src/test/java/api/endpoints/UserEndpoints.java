package api.endpoints;

import static io.restassured.RestAssured.given;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

/**
 * Contains CRUD operations for USER APIs.
 * Every method sends an HTTP request and returns the response.
 */
public class UserEndpoints {

    /**
     * Method to create a user
     */
    public static Response createUser(User payload) {

        System.out.println("=== Sending CREATE USER request ===");

        return given()
                .contentType(ContentType.JSON)   // Setting request content type as JSON
                .accept(ContentType.JSON)        // Expecting JSON response
                .body(payload)                   // Attaching User payload to request
                .log().all()                     // Log full request for learning/demo
        .when()
                .post(Routes.post_url)           // Hitting POST endpoint
        .then()
                .log().all()                     // Log full response
                .extract().response();           // Extract response object
    }


    /**
     * Method to get a user by username
     */
    public static Response readUser(String username) {

        System.out.println("=== Sending GET USER request for username: " + username + " ===");

        return given()
                .pathParam("username", username)   // Passing username inside URL
                .log().all()
        .when()
                .get(Routes.get_url)               // Hitting GET endpoint
        .then()
                .log().all()
                .extract().response();
    }


    /**
     * Method to update existing user details
     */
    public static Response updateUser(String username, User payload) {

        System.out.println("=== Sending UPDATE USER request for username: " + username + " ===");

        return given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .pathParam("username", username)   // Pass username
                .body(payload)                     // Pass updated body
                .log().all()
        .when()
                .put(Routes.update_url)            // Hitting PUT endpoint
        .then()
                .log().all()
                .extract().response();
    }


    /**
     * Method to delete a user
     */
    public static Response deleteUser(String username) {

        System.out.println("=== Sending DELETE USER request for username: " + username + " ===");

        return given()
                .pathParam("username", username)   // Passing username
                .log().all()
        .when()
                .delete(Routes.delete_url)         // Hitting DELETE endpoint
        .then()
                .log().all()
                .extract().response();
    }
}
