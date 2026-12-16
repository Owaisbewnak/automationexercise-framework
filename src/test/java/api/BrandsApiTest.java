package api;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import io.restassured.response.Response;
import testbase.BaseTest;

public class BrandsApiTest extends BaseTest {

    @Test
    public void testGetBrandsList() {
        Response response = given()
                .baseUri("https://automationexercise.com")
                .when()
                .get("/api/brandsList");

        assertEquals(response.getStatusCode(), 200, "Status code mismatch");
        String body = response.getBody().asString();
        assertTrue(body.contains("\"brands\""), "Response should contain brands");
    }
}