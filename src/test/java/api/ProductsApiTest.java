package api;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import io.restassured.response.Response;
import testbase.BaseTest;

public class ProductsApiTest extends BaseTest {

    private static final String UA =
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 "
                    + "(KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";

    @Test
    public void testGetProductsList() {
        Response response = given()
                .baseUri("https://automationexercise.com")
                .header("User-Agent", UA)
                .header("Accept", "application/json, text/plain, */*")
                .header("Accept-Language", "en-US,en;q=0.9")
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
                .header("User-Agent", UA)
                .header("Accept", "application/json, text/plain, */*")
                .header("Accept-Language", "en-US,en;q=0.9")
                .formParam("search_product", "tshirt")
                .when()
                .post("/api/searchProduct");

        assertEquals(response.getStatusCode(), 200, "Status code mismatch");
        String body = response.getBody().asString();
        assertTrue(body.contains("\"products\""), "Response should contain products");
    }
}