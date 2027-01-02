# Rest Assured Request Specification

A `RequestSpecification` describes the request to send: where it goes, which
headers and parameters it includes, and what data it carries. Configure one with
`given()` and chain its methods before the HTTP method:

```java
given()
    .baseUri("https://api.example.com")
    .basePath("/v1")
    .accept("application/json")
.when()
    .get("/users")
.then()
    .statusCode(200);
```

The request is sent to `https://api.example.com/v1/users`. The examples below
use `https://api.example.com` as a placeholder API. Replace it and the example
resource names with values from your service.

For executable examples using a live service, see
[requestSpecification.java](./src/test/java/requestSpecification/requestSpecification.java).
They send requests to [httpbin.org](https://httpbin.org), which echoes request
details for inspection rather than creating persistent API data. Internet
access is required to run them:

```powershell
mvn -Dtest=requestSpecification test
```

## Method overview

| Method | What it configures |
| --- | --- |
| `baseUri(String)` | Scheme and host for the service. |
| `basePath(String)` | A path prefix shared by the request URLs. |
| `port(int)` | The server port. |
| `header(...)` / `headers(...)` | One or more HTTP headers. |
| `contentType(...)` | The media type of the request body (`Content-Type`). |
| `accept(...)` | The response media types the client can accept (`Accept`). |
| `queryParam(...)` / `queryParams(...)` | Values appended to the URL after `?`. |
| `pathParam(...)` / `pathParams(...)` | Values substituted for `{placeholders}` in the request path. |
| `formParam(...)` / `formParams(...)` | Form fields sent as URL-encoded form data. |
| `body(...)` | The request payload. |
| `cookies(...)` | One or more cookies sent with the request. |
| `multiPart(...)` | File or field parts sent as `multipart/form-data`. |

These methods are chainable: they update the request specification and return
it so more request settings can be added.

## Base URL and port

### `baseUri(String uri)`

Sets the scheme and host used for requests. The Java API spelling is `baseUri`
(lowercase `i`). Configure a shared service or version path separately with
`basePath()`.

| Parameter | Meaning |
| --- | --- |
| `uri` | Service URL, such as `https://api.example.com`. |

```java
given()
    .baseUri("https://api.example.com")
.when()
    .get("/users");
```

Use one consistent convention for leading slashes in the base path and endpoint
path. Rest Assured combines these URL components; inspect the logged URI if the
result is not what the API expects.

### `basePath(String path)`

Adds a path prefix to request paths. It is useful when all endpoints share a
version or service prefix.

| Parameter | Meaning |
| --- | --- |
| `path` | Shared path, for example `/api/v1`. |

```java
given()
    .baseUri("https://api.example.com")
    .basePath("/api/v1")
.when()
    .get("/users"); // https://api.example.com/api/v1/users
```

An endpoint passed to `get()`, `post()`, or another HTTP method is relative to
the configured base URL and base path. Do not include the host again in the
endpoint path.

### `port(int port)`

Sets the port to use when connecting to the host.

| Parameter | Meaning |
| --- | --- |
| `port` | Integer port number, such as `8080`. |

```java
given()
    .baseUri("http://localhost")
    .port(8080)
.when()
    .get("/health"); // http://localhost:8080/health
```

When the scheme's standard port is used (`80` for HTTP or `443` for HTTPS), it
usually does not need to be set explicitly.

## Headers and media types

### `header(String name, Object value)`

Adds a header to the request.

| Parameter | Meaning |
| --- | --- |
| `name` | Header name, such as `Authorization` or `X-Client-Id`. |
| `value` | Header value. Non-string values are converted to strings. |

```java
given()
    .header("Authorization", "Bearer " + accessToken)
    .header("X-Client-Id", "web-test")
.when()
    .get("/users");
```

To supply more than one value for a header, use the varargs form:

```java
given()
    .header("X-Tag", "smoke", "regression")// or use .header("X-Tag", "smoke, regression") if API supports only one comma seperated value instead.
.when()
    .get("/users");
```

Use an appropriate secret-handling mechanism for tokens; do not commit real
credentials or print them in request logs.

### `headers(...)`

Adds multiple headers in one call. Common forms take a map of header names to
values or alternating name/value arguments.

```java
given()
    .headers(
        "Accept", "application/json",
        "X-Client-Id", "web-test")
.when()
    .get("/users");
```

With a map:

```java
Map<String, Object> requestHeaders = new HashMap<>();
requestHeaders.put("Accept", "application/json");
requestHeaders.put("X-Client-Id", "web-test");

given()
    .headers(requestHeaders)
.when()
    .get("/users");
```

Each name/value pair becomes an HTTP request header. Use `header()` when
configuring one header; use `headers()` when a group is more readable.

### `contentType(...)`

Sets the `Content-Type` header, which tells the server how to interpret the
request body. It accepts a media-type string or a Rest Assured `ContentType`
constant.

| Parameter | Meaning |
| --- | --- |
| `contentType` | Media type, such as `"application/json"`, or a `ContentType` constant. |

```java
given()
    .contentType("application/json")
    .body("{\"name\":\"Alex\"}")
.when()
    .post("/users");
```

Equivalent using the enum:

```java
import io.restassured.http.ContentType;

given()
    .contentType(ContentType.JSON)
    .body("{\"name\":\"Alex\"}")
.when()
    .post("/users");
```

Common values include `ContentType.JSON`, `ContentType.XML`,
`ContentType.TEXT`, and `ContentType.URLENC`. Set the type that matches the
payload format accepted by the endpoint.

### `accept(...)`

Sets the `Accept` header to state which response media type(s) the client can
process. It does not set the request body's media type; use `contentType()` for
that.

| Parameter | Meaning |
| --- | --- |
| `contentType` | Desired response media type as a string or `ContentType` constant. |

```java
given()
    .accept("application/json")
.when()
    .get("/users");
```

Equivalent using the enum:

```java
given()
    .accept(ContentType.JSON)
.when()
    .get("/users");
```

To accept more than one response type, provide a comma-separated value:

```java
given()
    .accept("application/json, application/xml")
.when()
    .get("/users");
```

## URL parameters

### `queryParam(String name, Object... values)`

Adds a query parameter to the URL. Query parameters are suitable for filters,
search terms, sorting, and pagination.

| Parameter | Meaning |
| --- | --- |
| `name` | Query parameter name. |
| `values` | One or more values for that name. |

```java
given()
    .queryParam("page", 2)
    .queryParam("active", true)
.when()
    .get("/users");
```

This produces a URL equivalent to:

```text
/users?page=2&active=true
```

Multiple values for one parameter can be supplied together:

```java
given()
    .queryParam("status", "active", "pending")
.when()
    .get("/users");
```

This produces a URL equivalent to:

```text
/users?status=active&status=pending
```

The `status` query parameter appears twice, once for each value.

Rest Assured handles URL encoding of parameter values. Pass the original value
(for example, `"New York"`) rather than encoding it manually, to avoid
double-encoding.

### `queryParams(...)`

Adds multiple query parameters in one call. Common forms accept alternating
name/value arguments or a map.

```java
given()
    .queryParams(
        "page", 2,
        "size", 25,
        "sort", "name")
.when()
    .get("/users");
```

With a map:

```java
Map<String, Object> filters = new HashMap<>();
filters.put("page", 2);
filters.put("size", 25);
filters.put("active", true);

given()
    .queryParams(filters)
.when()
    .get("/users");
```

Use `queryParam()` for an individual parameter and `queryParams()` for a
related group. For repeated values under one key, prefer
`queryParam("status", "active", "pending")`.

### `pathParam(String name, Object value)`

Supplies a value for a named placeholder in the request path. The placeholder
must appear in the endpoint path as `{name}`.

| Parameter | Meaning |
| --- | --- |
| `name` | Placeholder name without braces. |
| `value` | Value to insert into the path. |

```java
given()
    .pathParam("userId", 42)
.when()
    .get("/users/{userId}"); // /users/42
```

Path parameters identify a resource or a part of its hierarchy. They are not
the same as query parameters: `/users/42` identifies a path, while
`/users?id=42` sends a query value.

### `pathParams(...)`

Supplies values for multiple named placeholders. Common forms accept
alternating placeholder/value arguments or a map.

```java
given()
    .pathParams(
        "userId", 42,
        "orderId", 7)
.when()
    .get("/users/{userId}/orders/{orderId}");
```

With a map:

```java
Map<String, Object> pathValues = new HashMap<>();
pathValues.put("userId", 42);
pathValues.put("orderId", 7);

given()
    .pathParams(pathValues)
.when()
    .get("/users/{userId}/orders/{orderId}");
```

Every placeholder used in the endpoint must have a matching path parameter.

## Form fields and request body

### `formParam(String name, Object... values)`

Adds one or more fields to a URL-encoded form request. Use form parameters
when the endpoint expects `application/x-www-form-urlencoded` data, commonly
for simple HTML-style forms or token endpoints.

| Parameter | Meaning |
| --- | --- |
| `name` | Form field name. |
| `values` | One or more values for the field. |

```java
given()
    .contentType(ContentType.URLENC)
    .formParam("username", "alex")
    .formParam("rememberMe", true)
.when()
    .post("/login");
```

The values are sent in the request body as form data, not appended to the URL.
For file uploads or mixed text and file fields, use `multiPart()` instead.

### `formParams(...)`

Adds multiple URL-encoded form fields, commonly as alternating name/value
arguments or a map.

```java
given()
    .contentType(ContentType.URLENC)
    .formParams(
        "username", "alex",
        "password", "example-only",
        "rememberMe", true)
.when()
    .post("/login");
```

With a map:

```java
Map<String, Object> form = new HashMap<>();
form.put("username", "alex");
form.put("rememberMe", true);

given()
    .contentType(ContentType.URLENC)
    .formParams(form)
.when()
    .post("/login");
```

Do not use real passwords in examples, source control, or logs.

### `body(Object body)`

Sets the payload sent with the request. The body can be a string, a Java object,
a map, a file, a byte array, or another supported body source. For Java objects
and maps, Rest Assured serializes the value using an available object mapper;
set `contentType()` so the server knows the format.

| Parameter | Meaning |
| --- | --- |
| `body` | Payload to send. Its type and serialization should match the API contract. |

JSON string:

```java
given()
    .contentType(ContentType.JSON)
    .body("{\"name\":\"Alex\",\"role\":\"reader\"}")
.when()
    .post("/users");
```

Java map:

```java
Map<String, Object> user = new HashMap<>();
user.put("name", "Alex");
user.put("role", "reader");

given()
    .contentType(ContentType.JSON)
    .body(user)
.when()
    .post("/users");
```

The `body()` method provides the data; `contentType()` describes its media
type. A GET request generally has no body unless the API explicitly requires
one.

## Cookies

### `cookies(...)`

Adds cookies to the request. Common forms accept a map of cookie names to
values or alternating name/value arguments.

```java
given()
    .cookies(
        "sessionId", "example-session",
        "locale", "en")
.when()
    .get("/profile");
```

With a map:

```java
Map<String, String> requestCookies = new HashMap<>();
requestCookies.put("sessionId", "example-session");
requestCookies.put("locale", "en");

given()
    .cookies(requestCookies)
.when()
    .get("/profile");
```

Cookie values are sent with the request to the target host. Use test-only
values in examples and avoid logging real session cookies.

## Multipart requests

### `multiPart(...)`

Adds one part to a `multipart/form-data` request. This is commonly used to
upload a file, optionally with a form field or explicit media type.

Common arguments include:

| Argument | Meaning |
| --- | --- |
| `controlName` | Form field name expected by the server, such as `"file"` or `"description"`. |
| `file` / `content` | File, input stream, string, or other part content. |
| `fileName` | File name to report for the uploaded part. |
| `mimeType` | Part media type, such as `"image/png"` or `"application/pdf"`. |

Upload a file using the default part name:

```java
File document = new File("src/test/resources/report.pdf");

given()
    .multiPart(document)
.when()
    .post("/documents");
```

Upload a file under the field name expected by the API:

```java
File image = new File("src/test/resources/avatar.png");

given()
    .multiPart("file", image, "image/png")
.when()
    .post("/users/42/avatar");
```

Send a text part along with a file:

```java
given()
    .multiPart("description", "Profile picture")
    .multiPart("file", image, "image/png")
.when()
    .post("/users/42/avatar");
```

Rest Assured builds the multipart boundary and request content type. Do not
manually set a bare `Content-Type: multipart/form-data` header: the boundary
parameter is required and is generated as part of the multipart request.

## Putting the settings together

This example combines a base URL, headers, query and path parameters, JSON
body, and response preference in a single request:

```java
import io.restassured.http.ContentType;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

Map<String, Object> update = new HashMap<>();
update.put("displayName", "Alex");

given()
    .baseUri("https://api.example.com")
    .basePath("/v1")
    .port(443)
    .header("Authorization", "Bearer " + accessToken)
    .accept(ContentType.JSON)
    .contentType(ContentType.JSON)
    .pathParam("userId", 42)
    .queryParam("notify", false)
    .body(update)
.when()
    .put("/users/{userId}")
.then()
    .statusCode(200);
```

## Reusing a request specification

Use a `RequestSpecification` when several tests share the same base URL,
headers, or other setup:

```java
import io.restassured.specification.RequestSpecification;

RequestSpecification apiSpec = given()
    .baseUri("https://api.example.com")
    .basePath("/v1")
    .accept(ContentType.JSON)
    .header("Authorization", "Bearer " + accessToken);

given()
    .spec(apiSpec)
.when()
    .get("/users")
.then()
    .statusCode(200);
```

Keep values that vary by test (for example, a resource ID or request body) on
the individual request where practical. This makes shared setup easier to
maintain and avoids accidentally carrying test-specific data into another
request.