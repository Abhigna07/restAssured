package TutorialThree;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.filter.log.LogDetail;

public class requestLogging {

    private static final String POSTS_URL = "https://jsonplaceholder.typicode.com/posts/1";

    @Test
    public void logAll() {
        given()
            .log().all()
        .when()
            .get(POSTS_URL)
        .then()
            .statusCode(200);
    }

/**Op:
     * 
     *     Request method: GET
Request URI:    https://jsonplaceholder.typicode.com/posts/1
Proxy:                  <none>
Request params: <none>
Query params:   <none>
Form params:    <none>
Path params:    <none>
Headers:                Accept=*//*
Cookies:                <none>
Multiparts:             <none>
Body:                   <none>
*/

    @Test
    public void logBody() {
        given()
            .header("Content-Type", "application/json")
            .body("{\"title\":\"Rest Assured\",\"body\":\"Request logging\",\"userId\":1}")
            .log().body()
        .when()
            .post("https://jsonplaceholder.typicode.com/posts")
        .then()
            .statusCode(201);
    }

/** Body:
{
    "title": "Rest Assured",
    "body": "Request logging",
    "userId": 1
}
 */

    @Test
    public void logHeaders() {
        given()
            .header("Content-Type", "application/json")
            .header("X-Demo-Header", "RestAssured")
            .log().headers()
        .when()
            .get(POSTS_URL)
        .then()
            .statusCode(200);
    }

    /**Headers:                X-Demo-Header=RestAssured
                                Accept=*//*
                                Content-Type=application/json */

    @Test
    public void logCookies() {
        given()
            .cookie("session_id", "abc123")
            .cookie("theme", "dark")
            .log().cookies()
        .when()
            .get(POSTS_URL)
        .then()
            .statusCode(200);
    }

/**Cookies:                session_id=abc123
                                theme=dark */

    @Test
    public void logMethod() {
        given()
            .log().method()
        .when()
            .get(POSTS_URL)
        .then()
            .statusCode(200);
    }

    /**Request method: GET */

    @Test
    public void logUri() {
        given()
            .queryParam("userId", 1)
            .log().uri()
        .when()
            .get("https://jsonplaceholder.typicode.com/posts")
        .then()
            .statusCode(200);
    }

/**Request URI:    https://jsonplaceholder.typicode.com/posts?userId=1 */

    @Test
    public void logParameters() {
        given()
            .pathParam("postId", 1)
            .queryParam("include", "comments")
            .log().parameters()
        .when()
            .get("https://jsonplaceholder.typicode.com/posts/{postId}")
        .then()
            .statusCode(200);
    }

/**Request params: <none>
Query params:   include=comments
Form params:    <none>
Path params:    postId=1
Multiparts:             <none> */

    @Test
    public void logParamsAlias() {
        given()
            .queryParam("userId", 1)
            .log().params()
        .when()
            .get("https://jsonplaceholder.typicode.com/posts")
        .then()
            .statusCode(200);
    }

/**Request params: <none>
Query params:   userId=1
Form params:    <none>
Path params:    <none>
Multiparts:             <none> */

    @Test
    public void logEverything() {
        given()
            .header("Content-Type", "application/json")
            .queryParam("userId", 1)
            .log().everything()
        .when()
            .get("https://jsonplaceholder.typicode.com/posts")
        .then()
            .statusCode(200);
    }

/**Request method: GET
Request URI:    https://jsonplaceholder.typicode.com/posts?userId=1
Proxy:                  <none>
Request params: <none>
Query params:   userId=1
Form params:    <none>
Path params:    <none>
Headers:                Accept=*//*
                                Content-Type=application/json
Cookies:                <none>
Multiparts:             <none>
Body:                   <none>
 */

    @Test
    public void logIfValidationFailsPass() {
        given()
            .queryParam("userId", 1)
            .log().ifValidationFails(LogDetail.ALL, true)
        .when()
            .get("https://jsonplaceholder.typicode.com/posts")
        .then()
            .statusCode(200);
    }

        @Test
    public void logIfValidationFailsFailed() {
        given()
            .queryParam("userId", 1)
            .log().ifValidationFails(LogDetail.ALL, true)
        .when()
            .get("https://jsonplaceholder.typicode.com/posts")
        .then()
            .statusCode(400);
    }

/**Request method: GET
Request URI:    https://jsonplaceholder.typicode.com/posts?userId=1
Proxy:                  <none>
Request params: <none>
Query params:   userId=1
Form params:    <none>
Path params:    <none>
Headers:                Accept=*//*
Cookies:                <none>
Multiparts:             <none>
Body:                   <none>
 */

}

