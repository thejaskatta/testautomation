package apitests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CreateUserTest {

    @Test
    public void testCreateUser() {
        JSONObject request = new JSONObject();
        request.put("name", "John");
        request.put("job", "Developer");

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(request.toString())
                .post("https://reqres.in/api/users");

        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertTrue(response.asString().contains("John"));
    }
}