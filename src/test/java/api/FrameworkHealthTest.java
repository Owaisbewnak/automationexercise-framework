package api;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import io.restassured.response.Response;
import testbase.BaseTest;

/**
 * Local framework health check: starts an in-process HTTP server and calls it
 * with RestAssured, verifying test lifecycle + ExtentReports even when
 * automationexercise.com blocks GitHub runner IPs (403) or returns the
 * heavy-load "queue full" page.
 */
public class FrameworkHealthTest extends BaseTest {

    private HttpServer server;
    private int port;

    @BeforeClass
    public void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/api/productsList", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                byte[] body = "{\"responseCode\":200,\"products\":[{\"id\":1,\"name\":\"Mock Tshirt\"}]}"
                        .getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().add("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, body.length);
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(body);
                }
            }
        });
        server.start();
        port = server.getAddress().getPort();
    }

    @AfterClass
    public void stopServer() {
        if (server != null) {
            server.stop(0);
        }
    }

    @Test
    public void mockProductsListReturnsProducts() {
        Response response = given()
                .baseUri("http://127.0.0.1:" + port)
                .when()
                .get("/api/productsList");

        assertEquals(response.getStatusCode(), 200, "Mock API status mismatch");
        String body = response.getBody().asString();
        assertTrue(body.contains("\"products\""), "Response should contain products");
    }
}