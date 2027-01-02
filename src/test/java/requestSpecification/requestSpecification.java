package requestSpecification;

import java.io.File;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasKey;

public class requestSpecification {

    private static final String HTTPBIN = "https://httpbin.org";

    @Test
    public void configureBaseUriBasePathAndPort() {
        given()
            .baseUri(HTTPBIN)
            .basePath("/anything")
            .port(443)
        .when()
            .get("/request-specification")
        .then()
            .statusCode(200)
            .body("url", equalTo(HTTPBIN + ":443/anything/request-specification"));
    }

    @Test
    public void sendSingleAndMultipleHeaders() {
        given()
            .baseUri(HTTPBIN)
            .header("X-Example", "single-value")
            .headers("X-Client", "rest-assured-demo", "X-Mode", "test")
        .when()
            .get("/anything")
        .then()
            .statusCode(200)
            .body("headers.'X-Example'", equalTo("single-value"))
            .body("headers.'X-Client'", equalTo("rest-assured-demo"))
            .body("headers.'X-Mode'", equalTo("test"));
    }

    @Test
    public void setContentTypeAndAccept() {
        Map<String, String> user = Map.of("name", "Alex", "role", "reader");

        given()
            .baseUri(HTTPBIN)
            .accept(ContentType.JSON)
            .contentType(ContentType.JSON)
            .body(user)
        .when()
            .post("/anything")
        .then()
            .statusCode(200)
            .body("json.name", equalTo("Alex"))
            .body("json.role", equalTo("reader"));
    }

    @Test
    public void addQueryParamWithMultipleValues() {
        given()
            .baseUri(HTTPBIN)
            .queryParam("status", "active", "pending")
        .when()
            .get("/anything")
        .then()
            .statusCode(200)
            .body("args.status[0]", equalTo("active"))
            .body("args.status[1]", equalTo("pending"));
    }

    @Test
    public void addMultipleQueryParams() {
        given()
            .baseUri(HTTPBIN)
            .queryParams("page", 2, "size", 25)
        .when()
            .get("/anything")
        .then()
            .statusCode(200)
            .body("args.page", equalTo("2"))
            .body("args.size", equalTo("25"));
    }

    @Test
    public void substitutePathParam() {
        given()
            .baseUri(HTTPBIN)
            .pathParam("resource", "users")
        .when()
            .get("/anything/{resource}")
        .then()
            .statusCode(200)
            .body("url", equalTo(HTTPBIN + "/anything/users"));
    }

    @Test
    public void substituteMultiplePathParams() {
        given()
            .baseUri(HTTPBIN)
            .pathParams("resource", "users", "userId", 42)
        .when()
            .get("/anything/{resource}/{userId}")
        .then()
            .statusCode(200)
            .body("url", equalTo(HTTPBIN + "/anything/users/42"));
    }

    @Test
    public void sendSingleFormParam() {
        given()
            .baseUri(HTTPBIN)
            .contentType(ContentType.URLENC)
            .formParam("username", "alex")
        .when()
            .post("/anything")
        .then()
            .statusCode(200)
            .body("form.username", equalTo("alex"));
    }

    @Test
    public void sendMultipleFormParams() {
        given()
            .baseUri(HTTPBIN)
            .contentType(ContentType.URLENC)
            .formParams("username", "alex", "rememberMe", true)
        .when()
            .post("/anything")
        .then()
            .statusCode(200)
            .body("form.username", equalTo("alex"))
            .body("form.rememberMe", equalTo("true"));
    }

    @Test
    public void sendJsonBody() {
        Map<String, Object> body = Map.of("message", "Hello from Rest Assured");

        given()
            .baseUri(HTTPBIN)
            .contentType(ContentType.JSON)
            .body(body)
        .when()
            .post("/anything")
        .then()
            .statusCode(200)
            .body("json.message", equalTo("Hello from Rest Assured"));
    }

    @Test
    public void sendCookies() {
        given()
            .baseUri(HTTPBIN)
            .cookies("demoSession", "example-session", "theme", "light")
        .when()
            .get("/cookies")
        .then()
            .statusCode(200)
            .body("cookies.demoSession", equalTo("example-session"))
            .body("cookies.theme", equalTo("light"));
    }

    @Test
    public void uploadMultipartFile() {
        File file = new File("body.json");

        given()
            .baseUri(HTTPBIN)
            .multiPart("file", file, "application/json")
        .when()
            .post("/anything")
        .then()
            .statusCode(200)
            .body("files", hasKey("file"));
    }
}
