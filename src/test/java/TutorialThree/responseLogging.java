package TutorialThree;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.lessThan;

import io.restassured.filter.log.LogDetail;
import org.testng.annotations.Test;

public class responseLogging {

    private static final String POST_URL = "https://jsonplaceholder.typicode.com/posts/1";
    private static final String NOT_FOUND_URL = "https://jsonplaceholder.typicode.com/posts/999999";

    @Test
    public void logAll() {
        given()
        .when()
            .get(POST_URL)
        .then()
            .statusCode(200)
            .log().all();
    }

/**HTTP/1.1 200 OK
Date: Fri, 01 Jan 2027 10:30:05 GMT
Content-Type: application/json; charset=utf-8
Transfer-Encoding: chunked
Connection: keep-alive
access-control-allow-credentials: true
Cache-Control: max-age=43200
etag: W/"124-yiKdLzqO5gfBrJFrcdJ8Yq0LGnU"
expires: -1
pragma: no-cache
vary: Origin, Accept-Encoding
x-content-type-options: nosniff
x-powered-by: Express
x-ratelimit-limit: 3600000
x-ratelimit-remaining: 3599999
x-ratelimit-reset: 1790812826
Age: 18196
Report-To: {"group":"cf-nel","max_age":604800,"endpoints":[{"url":"https://a.nel.cloudflare.com/report/v4?s=TON1Id0qgiZ84xV%2FyRsILuEgnFSCukL8klo1BPaRBE7EM%2FGStAtcFrIE7GCQiRMQ6Osl4JVoydSzxh5kWwgTotzh7adtRdA%2B1ns9suz8b5o%2Fe4aSBJq4ymyWH7yNjJBxHUwu2dcH4DlrUsm9W0k0"}]}
cf-cache-status: HIT
Nel: {"report_to":"cf-nel","success_fraction":0.0,"max_age":604800}
Content-Encoding: gzip
Server: cloudflare
CF-RAY: a730d8b94a4bf3d0-HYD
alt-svc: h3=":443"; ma=86400

{
    "userId": 1,
    "id": 1,
    "title": "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
    "body": "quia et suscipit\nsuscipit recusandae consequuntur expedita et cum\nreprehenderit molestiae ut ut quas totam\nnostrum rerum est autem sunt rem eveniet architecto"
}
 */
    @Test
    public void logBody() {
        given()
        .when()
            .get(POST_URL)
        .then()
            .statusCode(200)
            .log().body();
    }

/**{
    "userId": 1,
    "id": 1,
    "title": "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
    "body": "quia et suscipit\nsuscipit recusandae consequuntur expedita et cum\nreprehenderit molestiae ut ut quas totam\nnostrum rerum est autem sunt rem eveniet architecto"
}*/

    @Test
    public void logBodyWithoutPrettyPrinting() {
        given()
        .when()
            .get(POST_URL)
        .then()
            .statusCode(200)
            .log().body(false);
    }

/**{
  "userId": 1,
  "id": 1,
  "title": "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
  "body": "quia et suscipit\nsuscipit recusandae consequuntur expedita et cum\nreprehenderit molestiae ut ut quas totam\nnostrum rerum est autem sunt rem eveniet architecto"
}
 */

    @Test
    public void logHeaders() {
        given()
        .when()
            .get(POST_URL)
        .then()
            .statusCode(200)
            .log().headers();
    }

/**Content-Type: application/json; charset=utf-8
Transfer-Encoding: chunked
Connection: keep-alive
access-control-allow-credentials: true
Cache-Control: max-age=43200
etag: W/"124-yiKdLzqO5gfBrJFrcdJ8Yq0LGnU"
expires: -1
pragma: no-cache
vary: Origin, Accept-Encoding
x-content-type-options: nosniff
x-powered-by: Express
x-ratelimit-limit: 3600000
x-ratelimit-remaining: 3599999
x-ratelimit-reset: 1790812826
Age: 18355
Report-To: {"group":"cf-nel","max_age":604800,"endpoints":[{"url":"https://a.nel.cloudflare.com/report/v4?s=tckkSCVSY0OHKOQCotbxJ6BSAAFVRz2E7mOFVYOfZPPJysc7J%2BnKUdq4UoKs6rFUwY%2Bm5hHg6JXied07Vfx%2Be%2F00IBc9O8VgeOXiaUvXiFwFo8zAKFKyWeIL4fvV21Jv46QH8MUpvXCwfHs10Q2m"}]}
cf-cache-status: HIT
Nel: {"report_to":"cf-nel","success_fraction":0.0,"max_age":604800}
Content-Encoding: gzip
Server: cloudflare
CF-RAY: a730dc9c7d73557b-HYD
alt-svc: h3=":443"; ma=86400
 */

    @Test
    public void logCookies() {
        given()
            .redirects().follow(false)
        .when()
            .get("https://httpbin.org/cookies/set/session_id/abc123")
        .then()
            .statusCode(302)
            .log().cookies();
    }

/**session_id=abc123;Path=/;Secure */

    @Test
    public void logStatus() {
        given()
        .when()
            .get(POST_URL)
        .then()
            .statusCode(200)
            .log().status();
    }

    /**HTTP/1.1 200 OK */

    @Test
    public void logEverything() {
        given()
        .when()
            .get(POST_URL)
        .then()
            .statusCode(200)
            .log().everything();
    }

    /** HTTP/1.1 200 OK
Date: Fri, 01 Jan 2027 10:35:56 GMT
Content-Type: application/json; charset=utf-8
Transfer-Encoding: chunked
Connection: keep-alive
access-control-allow-credentials: true
Cache-Control: max-age=43200
etag: W/"124-yiKdLzqO5gfBrJFrcdJ8Yq0LGnU"
expires: -1
pragma: no-cache
vary: Origin, Accept-Encoding
x-content-type-options: nosniff
x-powered-by: Express
x-ratelimit-limit: 3600000
x-ratelimit-remaining: 3599999
x-ratelimit-reset: 1790812826
Age: 18547
Report-To: {"group":"cf-nel","max_age":604800,"endpoints":[{"url":"https://a.nel.cloudflare.com/report/v4?s=xP%2BLqkv8VK7OmYiGp8ANQIJn2JFtvM0wzmQxJ4Q0XfrIH510YFr%2FkQWJfiqq9j9AFREMx0Wrber9slbNmE17LXHoYsKarA0D7fqABUvuRCZH2EGaEq3Cr0YyFvTGi%2Fk2tfitbU9bwaOSCOjaZIjR"}]}
cf-cache-status: HIT
Nel: {"report_to":"cf-nel","success_fraction":0.0,"max_age":604800}
Content-Encoding: gzip
Server: cloudflare
CF-RAY: a730e14b4a765403-HYD
alt-svc: h3=":443"; ma=86400

{
    "userId": 1,
    "id": 1,
    "title": "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
    "body": "quia et suscipit\nsuscipit recusandae consequuntur expedita et cum\nreprehenderit molestiae ut ut quas totam\nnostrum rerum est autem sunt rem eveniet architecto"
}
*/

    @Test
    public void logIfValidationFails() {
        given()
        .when()
            .get(POST_URL)
        .then()
            .log().ifValidationFails()
            .statusCode(200)
            .body("id", org.hamcrest.Matchers.equalTo(1));
    }

    @Test
    public void logIfValidationFailsWithDetails() {
        given()
        .when()
            .get(POST_URL)
        .then()
            .log().ifValidationFails(LogDetail.ALL)
            .statusCode(200)
            .body("id", org.hamcrest.Matchers.equalTo(1));
    }

    @Test
    public void logIfValidationFailsWithDetailsAndPrettyPrintingAndFails() {
        given()
        .when()
            .get(POST_URL)
        .then()
            .log().ifValidationFails(LogDetail.ALL, true)
            .statusCode(200)
            .body("id", org.hamcrest.Matchers.equalTo(2));
    }

    /**HTTP/1.1 200 OK
Date: Fri, 01 Jan 2027 10:39:28 GMT
Content-Type: application/json; charset=utf-8
Transfer-Encoding: chunked
Connection: keep-alive
access-control-allow-credentials: true
Cache-Control: max-age=43200
etag: W/"124-yiKdLzqO5gfBrJFrcdJ8Yq0LGnU"
expires: -1
pragma: no-cache
vary: Origin, Accept-Encoding
x-content-type-options: nosniff
x-powered-by: Express
x-ratelimit-limit: 3600000
x-ratelimit-remaining: 3599999
x-ratelimit-reset: 1790812826
Age: 18759
Report-To: {"group":"cf-nel","max_age":604800,"endpoints":[{"url":"https://a.nel.cloudflare.com/report/v4?s=f2UNemZ1og9BZ%2BK5wKIxnBUkCRbXBS3ykhxvHnCHa1b%2BHd9t6HoROYMfnI%2BEQKwxPLZCqHDTKahl3mwjkr8ido5NtoGIG2N87x4qKqOIjyuSwue7c9%2BRPkPJ2lvTPvgxkl29zEZ5F7w0VCimnCzN"}]}
cf-cache-status: HIT
Nel: {"report_to":"cf-nel","success_fraction":0.0,"max_age":604800}
Content-Encoding: gzip
Server: cloudflare
CF-RAY: a730e678c825bd92-HYD
alt-svc: h3=":443"; ma=86400

{
    "userId": 1,
    "id": 1,
    "title": "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
    "body": "quia et suscipit\nsuscipit recusandae consequuntur expedita et cum\nreprehenderit molestiae ut ut quas totam\nnostrum rerum est autem sunt rem eveniet architecto"
}
 */

    @Test
    public void logIfStatusCodeIsEqualTo() {
        given()
        .when()
            .get(POST_URL)
        .then()
            .statusCode(200)
            .log().ifStatusCodeIsEqualTo(200);
    }

/**HTTP/1.1 200 OK
Date: Fri, 01 Jan 2027 10:40:09 GMT
Content-Type: application/json; charset=utf-8
Transfer-Encoding: chunked
Connection: keep-alive
access-control-allow-credentials: true
Cache-Control: max-age=43200
etag: W/"124-yiKdLzqO5gfBrJFrcdJ8Yq0LGnU"
expires: -1
pragma: no-cache
vary: Origin, Accept-Encoding
x-content-type-options: nosniff
x-powered-by: Express
x-ratelimit-limit: 3600000
x-ratelimit-remaining: 3599999
x-ratelimit-reset: 1790812826
Age: 18801
Report-To: {"group":"cf-nel","max_age":604800,"endpoints":[{"url":"https://a.nel.cloudflare.com/report/v4?s=LgslFmbyIMyRMOZ5TG2UeCwj9PHz%2BZpNQhllj6ZlmVpgRF4nIOeHMzTRAD6rMwvwWPMzO8OYFcHnvTzwvN7x%2BB0T0fNxkg9uvC6TKOSiHT2QlypoyG0Y7Xg7r1vnGI%2FQFIz3xWk9FPlOnOW8yUg2"}]}
cf-cache-status: HIT
Nel: {"report_to":"cf-nel","success_fraction":0.0,"max_age":604800}
Content-Encoding: gzip
Server: cloudflare
CF-RAY: a730e77cbbb6f3d0-HYD
alt-svc: h3=":443"; ma=86400

{
    "userId": 1,
    "id": 1,
    "title": "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
    "body": "quia et suscipit\nsuscipit recusandae consequuntur expedita et cum\nreprehenderit molestiae ut ut quas totam\nnostrum rerum est autem sunt rem eveniet architecto"
}
 */

    @Test
    public void logIfStatusCodeMatches() {
        given()
        .when()
            .get(POST_URL)
        .then()
            .statusCode(200)
            .log().ifStatusCodeMatches(allOf(greaterThanOrEqualTo(200), lessThan(300)));
    }

    /**HTTP/1.1 200 OK
Date: Fri, 01 Jan 2027 10:42:17 GMT
Content-Type: application/json; charset=utf-8
Transfer-Encoding: chunked
Connection: keep-alive
access-control-allow-credentials: true
Cache-Control: max-age=43200
etag: W/"124-yiKdLzqO5gfBrJFrcdJ8Yq0LGnU"
expires: -1
pragma: no-cache
vary: Origin, Accept-Encoding
x-content-type-options: nosniff
x-powered-by: Express
x-ratelimit-limit: 3600000
x-ratelimit-remaining: 3599999
x-ratelimit-reset: 1790812826
Age: 18929
Report-To: {"group":"cf-nel","max_age":604800,"endpoints":[{"url":"https://a.nel.cloudflare.com/report/v4?s=2MMp93WZeKnEIcZkpizxBZxLVdVJFC89%2FqPf6PcnNyd3YWZwAytgV%2FZpx9rZYp2WM%2BXQh8J5G1pRw2lZLnZ8B2nly8ZOusKdhfgJnb1%2BHrj1OZ4h5ZuuOHMQ3xH46pOYmAA3GBmbT9wxn4s3vjtt"}]}
cf-cache-status: HIT
Nel: {"report_to":"cf-nel","success_fraction":0.0,"max_age":604800}
Content-Encoding: gzip
Server: cloudflare
CF-RAY: a730ea9c185da688-HYD
alt-svc: h3=":443"; ma=86400

{
    "userId": 1,
    "id": 1,
    "title": "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
    "body": "quia et suscipit\nsuscipit recusandae consequuntur expedita et cum\nreprehenderit molestiae ut ut quas totam\nnostrum rerum est autem sunt rem eveniet architecto"
}
 */

    @Test
    public void logIfError() {
        given()
        .when()
            .get(NOT_FOUND_URL)
        .then()
            .statusCode(404)
            .log().ifError();
    }

/**HTTP/1.1 404 Not Found
Date: Fri, 01 Jan 2027 10:42:59 GMT
Content-Type: application/json; charset=utf-8
Content-Length: 2
Connection: keep-alive
access-control-allow-credentials: true
Cache-Control: max-age=43200
etag: W/"2-vyGp6PvFo4RvsFtPoIWeCReyIC8"
expires: -1
pragma: no-cache
vary: Origin, Accept-Encoding
x-content-type-options: nosniff
x-powered-by: Express
x-ratelimit-limit: 3600000
x-ratelimit-remaining: 3599999
x-ratelimit-reset: 1798778762
Nel: {"report_to":"cf-nel","success_fraction":0.0,"max_age":604800}
Age: 24985
cf-cache-status: HIT
Report-To: {"group":"cf-nel","max_age":604800,"endpoints":[{"url":"https://a.nel.cloudflare.com/report/v4?s=b913kkziV3nztPe0JNCaj85kKfUA0B1s8e4StJmm65YLAqtgWpWr17ReNYJH4F%2BOdPcQVkP2uGMdUMyYgNJiVedNmgT0poZSOaLVqT3AZqZrbf%2FlN5AeKcRz0AFQbQ19MVDfKZR3E72nR1mLxzCf"}]}
Server: cloudflare
CF-RAY: a730eba2dbb7557b-HYD
alt-svc: h3=":443"; ma=86400

{
    
} */

    @Test
    public void logAllWithoutPrettyPrinting() {
        given()
        .when()
            .get(POST_URL)
        .then()
            .statusCode(200)
            .log().all(false);
    }

/**HTTP/1.1 200 OK
Date: Fri, 01 Jan 2027 10:46:04 GMT
Content-Type: application/json; charset=utf-8
Transfer-Encoding: chunked
Connection: keep-alive
access-control-allow-credentials: true
Cache-Control: max-age=43200
etag: W/"124-yiKdLzqO5gfBrJFrcdJ8Yq0LGnU"
expires: -1
pragma: no-cache
vary: Origin, Accept-Encoding
x-content-type-options: nosniff
x-powered-by: Express
x-ratelimit-limit: 3600000
x-ratelimit-remaining: 3599999
x-ratelimit-reset: 1790812826
Age: 19155
Report-To: {"group":"cf-nel","max_age":604800,"endpoints":[{"url":"https://a.nel.cloudflare.com/report/v4?s=wcm2kFsI4ZkI1bzHoHrxrRQrqsusGDr6xGCtwotdWB%2FQLngEWPx1YQSfoWItBbwPFu6ISULtU1XdDG6jdPKyd11qB6atcbn0h7DiKuSSXKkmMINEgFonSkazDp%2B8%2FK6ryoj5Oi%2BLC0WMgre%2F2cCF"}]}
cf-cache-status: HIT
Nel: {"report_to":"cf-nel","success_fraction":0.0,"max_age":604800}
Content-Encoding: gzip
Server: cloudflare
CF-RAY: a730f024feb8bd92-HYD
alt-svc: h3=":443"; ma=86400

{
  "userId": 1,
  "id": 1,
  "title": "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
  "body": "quia et suscipit\nsuscipit recusandae consequuntur expedita et cum\nreprehenderit molestiae ut ut quas totam\nnostrum rerum est autem sunt rem eveniet architecto"
}
 */

  @Test
    public void logEverythingWithPrettyPrinting() {
        given()
        .when()
            .get(POST_URL)
        .then()
            .statusCode(200)
            .log().everything(true);
    }
}

/**HTTP/1.1 200 OK
Date: Fri, 01 Jan 2027 10:46:58 GMT
Content-Type: application/json; charset=utf-8
Transfer-Encoding: chunked
Connection: keep-alive
access-control-allow-credentials: true
Cache-Control: max-age=43200
etag: W/"124-yiKdLzqO5gfBrJFrcdJ8Yq0LGnU"
expires: -1
pragma: no-cache
vary: Origin, Accept-Encoding
x-content-type-options: nosniff
x-powered-by: Express
x-ratelimit-limit: 3600000
x-ratelimit-remaining: 3599999
x-ratelimit-reset: 1790812826
Age: 19209
Report-To: {"group":"cf-nel","max_age":604800,"endpoints":[{"url":"https://a.nel.cloudflare.com/report/v4?s=%2F1JRDF%2B%2FzJrIoKSh3fjf%2Bisskkmhu%2FNvRVaQMFZGUY3DwynRC5yo1iKCsxfG9rDk9MnJTqeeTAayaKCkBkDTTy%2FDji5i8OLEVvfVdw4UJme0o30ORHCtT22m7fpvLFwY4mwbvAGL5ggVkVyMskSD"}]}
cf-cache-status: HIT
Nel: {"report_to":"cf-nel","success_fraction":0.0,"max_age":604800}
Content-Encoding: gzip
Server: cloudflare
CF-RAY: a730f175eb6cbd92-HYD
alt-svc: h3=":443"; ma=86400

{
    "userId": 1,
    "id": 1,
    "title": "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
    "body": "quia et suscipit\nsuscipit recusandae consequuntur expedita et cum\nreprehenderit molestiae ut ut quas totam\nnostrum rerum est autem sunt rem eveniet architecto"
}
 */
