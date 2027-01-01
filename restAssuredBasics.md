# Rest Assured Basics

## What is Rest Assured?

**Rest Assured** is a Java library for testing REST APIs. It provides a fluent
Domain-Specific Language (DSL) for preparing HTTP requests, sending them to an
endpoint, receiving a response, and validating status codes, headers, cookies,
and JSON or XML response bodies.

Rest Assured is commonly used with test frameworks such as **TestNG** or
**JUnit**. In this project, the REST API tests are Java test classes using
TestNG's `@Test` annotation.

It simplifies API testing by reducing the amount of manual HTTP and response-
parsing code required. The usual test flow is:

```text
given()  -> set request configuration
when()   -> send the HTTP request
then()   -> validate the response
```

For example:

```java
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

given()
    .baseUri("https://api.example.com")
    .header("Accept", "application/json")
    .when()
    .get("/users/1")
    .then()
    .statusCode(200)
    .body("name", equalTo("Alex"));
```

This example:

1. Configures the request with `given()`.
2. Sends a `GET` request with `when()`.
3. Validates the HTTP status and JSON response body with `then()`.

Rest Assured is built for API testing, not for browser automation. Use
Selenium or Playwright for browser UI testing.

## BDD approach: Given, When, Then

Rest Assured follows a **Behavior-Driven Development (BDD) style** using the
fluent methods `given()`, `when()`, and `then()`. BDD describes the behavior of
a system in a structured scenario:

```text
Given  the initial context or preconditions
When   an action or HTTP request is performed
Then   the expected result is verified
```

Rest Assured's Java syntax maps directly to this structure:

| BDD step | Rest Assured DSL | Purpose |
| --- | --- | --- |
| `Given` | `given()` | Configure the request preconditions, such as base URI, headers, authentication, query parameters, path parameters, and body. |
| `When` | `when()` | Execute the HTTP action, such as `get()`, `post()`, `put()`, `patch()`, or `delete()`. |
| `Then` | `then()` | Validate the result, including status code, headers, cookies, and JSON or XML body. |

For example:

```gherkin
Given a student API is available
When a GET request is sent to /Students
Then the response status should be 200
And the Content-Type header should contain application/json
```

The same scenario in Rest Assured:

```java
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;

given()
    .baseUri("http://localhost:3000")
    .header("Accept", "application/json")
.when()
    .get("/Students")
.then()
    .statusCode(200)
    .header("Content-Type", containsString("application/json"));
```

### Given

`given()` represents the preconditions and request setup. It does not send the
request.

Common `Given` operations include:

```java
given()
    .baseUri("https://api.example.com")
    .basePath("/v1")
    .header("Authorization", "Bearer " + token)
    .queryParam("page", 2)
    .pathParam("bookId", 123)
    .body(requestBody);
```

If the API is already configured globally, only the request-specific settings
need to be added:

```java
RestAssured.baseURI = "https://api.example.com";

given()
    .contentType(ContentType.JSON)
    .body(requestBody);
```

### When

`when()` represents the action that triggers an HTTP request. The HTTP method
is called after `when()`:

```java
when().get("/users");
when().post("/users");
when().put("/users/123");
when().patch("/users/123");
when().delete("/users/123");
```

Methods can be written on the same line or across lines. They provide the same
behavior:

```java
given()
    .header("Authorization", "Bearer " + token)
.when()
    .post("/users");

given().header("Authorization", "Bearer " + token)
    .when().post("/users");
```

The result of `when()` is a `Response` containing the status code, headers,
cookies, and body.

### Then

`then()` represents the expected outcome and starts the response validation.
Multiple assertions can be chained:

```java
given()
    .baseUri("http://localhost:3000")
.when()
    .get("/Students")
.then()
    .statusCode(200)
    .contentType(ContentType.JSON)
    .body("name", hasItem("abhi"))
    .header("Server", notNullValue());
```

Common `Then` assertions include:

```java
.statusCode(200)
.statusLine(containsString("OK"))
.header("Content-Type", "application/json")
.cookie("session", "active")
.body("id", equalTo(1))
.body("courses", hasItems("Java", "Rest Assured"))
.body("courses[0]", equalTo("Java"))
```

The `and()` method can make a chain read more naturally, but it is optional:

```java
.then()
    .statusCode(201)
    .and()
    .body("name", equalTo("Abhi"))
    .and()
    .header("Content-Type", containsString("application/json"));
```

### Complete POST example

```java
@Test
void createStudent() {
    HashMap<String, Object> student = new HashMap<>();
    student.put("name", "Abhi");
    student.put("gender", "Female");
    student.put("courses", new String[]{"Java", "Rest Assured"});

    given()
        .baseUri("http://localhost:3000")
        .contentType(ContentType.JSON)
        .body(student)
    .when()
        .post("/Students")
    .then()
        .statusCode(201)
        .body("name", equalTo("Abhi"))
        .body("gender", equalTo("Female"))
        .body("courses[0]", equalTo("Java"))
        .body("courses[1]", equalTo("Rest Assured"));
}
```

This follows the BDD scenario:

```text
Given: the API base URI and a JSON student request are available
When:  the student is submitted using POST /Students
Then:  the API creates the student and returns HTTP 201 with the expected fields
```

### BDD style versus Cucumber

The Rest Assured `given/when/then` syntax is a **BDD-style fluent API**.
It does not require Cucumber or Gherkin feature files.

- **Rest Assured BDD style:** Uses `given()`, `when()`, and `then()` methods
  directly inside Java test methods.
- **Cucumber BDD:** Adds Gherkin feature files and step-definition methods.
  Cucumber step definitions may call Rest Assured internally.

For example, a Cucumber step can contain:

```java
@Then("the response status should be {int}")
public void validateStatusCode(int expectedStatus) {
    response.then().statusCode(expectedStatus);
}
```

Using `given/when/then` improves test readability and separates request setup,
HTTP action, and response verification.

## Request logging

Request logging prints the details of an HTTP request before it is sent. It is
most useful for debugging incorrect URLs, missing headers, authentication
failures, or malformed request bodies.

Request logs are configured with `given().log()`:

```java
given()
    .baseUri("https://api.example.com")
    .header("Authorization", "Bearer " + token)
    .contentType(ContentType.JSON)
    .body("{\"name\":\"Abhi\"}")
    .log().all()
.when()
    .post("/users")
.then()
    .statusCode(201);
```

The request logging methods include:

| Method | Logged information |
| --- | --- |
| `.log().all()` | URI, HTTP method, headers, cookies, and request body. |
| `.log().uri()` | Request URI only. |
| `.log().method()` | HTTP method only. |
| `.log().headers()` | Request headers only. |
| `.log().body()` | Request body only. |
| `.log().cookies()` | Request cookies only. |
| `.log().parameters()` / `.log().params()` | Request parameters only. |
| `.log().everything()` | URI, HTTP method, headers, cookies, parameters, and request body. |
| `.log().ifValidationFails()` | Print the request only if a response validation fails. |

> **Note:** `.log().all()` logs the standard request details, while
> `.log().everything()` logs the same details plus request parameters
> (query, form, and path parameters).

For a POST request, logging the body helps verify the JSON or XML sent to the
server:

```java
HashMap<String, Object> student = new HashMap<>();
student.put("name", "Abhi");
student.put("gender", "Female");
student.put("courses", new String[]{"Java", "Rest Assured"});

given()
    .baseUri("http://localhost:3000")
    .contentType(ContentType.JSON)
    .body(student)
    .log().body()
.when()
    .post("/Students")
.then()
    .statusCode(201);
```

Request logging should be used carefully because it may expose sensitive
information such as passwords, access tokens, API keys, and personal data.
Avoid `.log().all()` for authenticated or production-like requests unless the
output is safely protected.

## Response logging

Response logging prints the details received from the server after the HTTP
request is executed. It is used to inspect status codes, headers, cookies,
redirection details, response bodies, and validation failures.

Response logs are configured with `then().log()`:

```java
given()
    .baseUri("https://api.example.com")
.when()
    .get("/users/1")
.then()
    .statusCode(200)
    .log().all();
```

The response logging methods include:

| Method | Logged information |
| --- | --- |
| `.log().all()` | Status line, response headers, cookies, and response body. |
| `.log().status()` | HTTP status code and status line only. |
| `.log().headers()` | Response headers only. |
| `.log().body()` | Response body only. |
| `.log().cookies()` | Response cookies only. |
| `.log().everything()` | Status line, response headers, cookies, and response body. |
| `.log().ifStatusCodeIsEqualTo(500)` | Log the response only for the selected status code. |
| `.log().ifStatusCodeMatches(Matcher)` | Log the response when a custom Hamcrest status-code matcher matches. |
| `.log().ifError()` | Log the response for a 4xx or 5xx status code. |
| `.log().ifValidationFails()` | Log the response only if a chained validation fails. |

For example, a status-code predicate can log only error responses:

```java
given()
    .baseUri("https://api.example.com")
.when()
    .get("/users/unknown")
.then()
    .statusCode(404)
    .log()
    .ifStatusCodeMatches(greaterThanOrEqualTo(400));
```

Here, `greaterThanOrEqualTo(400)` is a Hamcrest matcher. It is applied to
the response status code. The response is logged because `404` matches.
Matchers can be imported with `org.hamcrest.Matchers.greaterThanOrEqualTo`.

The same matcher can be stored separately for reuse:

```java
Matcher<Integer> isErrorStatus =
    greaterThanOrEqualTo(400);

given()
    .baseUri("https://api.example.com")
.when()
    .get("/users/unknown")
.then()
    .log()
    .ifStatusCodeMatches(isErrorStatus);
```

This requires these imports:

```java
import org.hamcrest.Matcher;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
```

For example, `.log().body()` prints only the received JSON or XML body:

```java
given()
    .baseUri("http://localhost:3000")
.when()
    .get("/Students")
.then()
    .statusCode(200)
    .log().body();
```

A useful pattern for noisy test suites is to log the request and response only
when validation fails:

```java
given()
    .baseUri("http://localhost:3000")
    .contentType(ContentType.JSON)
    .body("{\"name\":\"Abhi\"}")
    .log().ifValidationFails()
.when()
    .post("/Students")
.then()
    .statusCode(201)
    .body("name", equalTo("Abhi"))
    .log().ifValidationFails();
```

In this example, request logging and response logging remain inactive for a
successful test. If a validation fails, Rest Assured prints the corresponding
details to help diagnose the failure.

## Rest Assured architecture

Rest Assured is a fluent Java API built around request and response
specifications. The main parts of its execution flow are:

| Component | Responsibility |
| --- | --- |
| `RequestSpecification` | Stores request settings such as base URI, headers, query parameters, path parameters, authentication, and body. |
| `given()` | Creates a `RequestSpecification` or starts configuration from `RestAssured` defaults. |
| `when()` | Sends the HTTP method and creates a `Response`. |
| `Response` | Contains the status code, headers, cookies, and response body. |
| `ValidatableResponse` | Provides assertions for status, headers, cookies, JSON, XML, and response body. |
| `ResponseSpecification` | Reusable set of expected response behavior. |
| `JsonPath` / `XmlPath` | Extracts values from JSON or XML response bodies. |
| Hamcrest matchers | Provides flexible assertions such as `equalTo`, `hasItem`, `containsString`, and `greaterThan`. |

The request lifecycle can be represented as:

```text
Test method
    |
    v
given()                 Configure request
    |
    v
when()                  Build and send HTTP request
    |
    v
Response                Receive status, headers, cookies, body
    |
    +--> then()          Fluent response validation
    |
    +--> jsonPath/xmlPath Extract response data
```

Configuration can be applied globally or per request:

```java
RestAssured.baseURI = "https://api.example.com";
RestAssured.basePath = "/v1";
RestAssured.port = 443;

given()
    .header("Authorization", "Bearer " + token)
    .body(requestBody)
    .when()
    .post("/bookings")
    .then()
    .statusCode(201);
```

For maintainability, repeated settings can be stored in specifications:

```java
RequestSpecification requestSpec = given()
    .baseUri("https://api.example.com")
    .header("Accept", "application/json")
    .header("Authorization", "Bearer " + token);

ResponseSpecification responseSpec = expect()
    .statusCode(200)
    .contentType(ContentType.JSON);

given()
    .spec(requestSpec)
    .when()
    .get("/users")
    .then()
    .spec(responseSpec);
```

## Maven dependency setup

Maven dependencies are declared in `pom.xml`. The core Rest Assured dependency
used by this project is:

```xml
<dependency>
    <groupId>io.rest-assured</groupId>
    <artifactId>rest-assured</artifactId>
    <version>5.4.0</version>
    <scope>test</scope>
</dependency>
```

The `test` scope makes the dependency available only to test source code. This
is appropriate because the REST API tests are under `src/test/java`.

This project also declares modules for JSON/XML handling and JSON Schema
validation:

```xml
<dependency>
    <groupId>io.rest-assured</groupId>
    <artifactId>json-path</artifactId>
    <version>5.4.0</version>
    <scope>test</scope>
</dependency>

<dependency>
    <groupId>io.rest-assured</groupId>
    <artifactId>xml-path</artifactId>
    <version>5.4.0</version>
    <scope>test</scope>
</dependency>

<dependency>
    <groupId>io.rest-assured</groupId>
    <artifactId>json-schema-validator</artifactId>
    <version>5.4.0</version>
    <scope>test</scope>
</dependency>
```

The TestNG dependency supports the `@Test` test runner:

```xml
<dependency>
    <groupId>org.testng</groupId>
    <artifactId>testng</artifactId>
    <version>7.9.0</version>
    <scope>test</scope>
</dependency>
```

After changing `pom.xml`, run:

```powershell
mvn test
```

Maven resolves the dependencies from the `pom.xml`, downloads them to the local
Maven repository, and places them on the test classpath.

## Static imports

Rest Assured and Hamcrest methods are easier to read when they are statically
imported:

```java
import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItems;
```

Static imports allow methods to be called without a class qualifier:

```java
// With static imports
given().get("/users");

// Without static imports
io.restassured.RestAssured.given().get("/users");
```

This project uses wildcard static imports in many test classes:

```java
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
```

The first import makes request DSL methods such as `given()`, `when()`, and
`delete()` directly available. The second import makes Rest Assured response
matchers available. The third import makes Hamcrest matchers such as `equalTo`,
`hasItem`, `containsString`, and `greaterThan` directly available.

Wildcard imports are convenient for small test classes, but explicit imports
make dependencies easier to identify and reduce the chance of name conflicts in
larger projects.

### Static import examples

```java
given()
    .pathParam("bookId", 123)
    .queryParam("include", "customer")
    .when()
    .get("/bookings/{bookId}")
    .then()
    .statusCode(200)
    .header("Content-Type", containsString("application/json"))
    .body("id", equalTo(123))
    .body("services", hasItems("breakfast", "parking"));
```

The static imports do not change Rest Assured behavior. They only expose
selected classes' static methods as if they were local to the test class.

## Typical TestNG test structure

```java
package example;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UserApiTest {

    @Test
    public void getUserShouldReturnOk() {
        given()
            .baseUri("https://api.example.com")
            .when()
            .get("/users/1")
            .then()
            .statusCode(200)
            .body("name", equalTo("Alex"));
    }
}
```

See [REST API Fundamentals](RESTAPIFundamentals.md) for HTTP methods, status
codes, headers, parameters, and REST architecture concepts.

