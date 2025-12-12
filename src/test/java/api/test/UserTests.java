package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.User;
import io.restassured.response.Response;

/**
 * Test class for performing CRUD operations on User API.
 * Each test demonstrates one REST operation.
 */
public class UserTests {

    User user = new User();   // Create POJO object - will store test data

    @Test(priority = 1)
    public void testCreateUser() {

        System.out.println("=== TEST 1: Creating a new user ===");

        // Setting user details
        user.setId(1001);
        user.setUsername("demoUser");
        user.setFirstName("John");
        user.setLastName("Doe");
        user.setEmail("john@test.com");
        user.setPassword("12345");
        user.setPhone("9999999999");

        // Sending API request
        Response response = UserEndpoints.createUser(user);

        // Logging response
        response.then().log().all();

        System.out.println("Status Code (CREATE): " + response.statusCode());

        // Validating result
        Assert.assertEquals(response.statusCode(), 200);
    }

    @Test(priority = 2)
    public void testReadUser() {

        System.out.println("=== TEST 2: Reading created user ===");

        Response response = UserEndpoints.readUser("demoUser");

        response.then().log().all();

        System.out.println("Status Code (GET): " + response.statusCode());

        Assert.assertEquals(response.statusCode(), 200);
    }

    @Test(priority = 3)
    public void testUpdateUser() {

        System.out.println("=== TEST 3: Updating existing user ===");

        // Updating user first name
        user.setFirstName("UpdatedName");

        Response response = UserEndpoints.updateUser("demoUser", user);

        response.then().log().all();

        System.out.println("Status Code (UPDATE): " + response.statusCode());

        Assert.assertEquals(response.statusCode(), 200);
    }

    @Test(priority = 4)
    public void testDeleteUser() {

        System.out.println("=== TEST 4: Deleting the user ===");

        Response response = UserEndpoints.deleteUser("demoUser");

        response.then().log().all();

        System.out.println("Status Code (DELETE): " + response.statusCode());

        Assert.assertEquals(response.statusCode(), 200);
    }
}
