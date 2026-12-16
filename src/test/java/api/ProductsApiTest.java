package api;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import io.restassured.response.Response;
import testbase.BaseTest;

public class ProductsApiTest extends BaseTest {

    @Test
    public void testGetProductsList() {
        Response response = given()
                .baseUri("https://automationexercise.com")
                .when()
                .get("/api/productsList");

        assertEquals(response.getStatusCode(), 200, "Status code mismatch");
        String body = response.getBody().asString();
        assertTrue(body.contains("\"products\""), "Response should contain products");
    }

    @Test
    public void testSearchProduct() {
        Response response = given()
                .baseUri("https://automationexercise.com")
                .formParam("search_product", "tshirt")
                .when()
                .post("/api/searchProduct");

        assertEquals(response.getStatusCode(), 200, "Status code mismatch");
        String body = response.getBody().asString();
        assertTrue(body.contains("\"products\""), "Response should contain products");
    }
}