# REST API Fundamentals

## What is an API?

An **Application Programming Interface (API)** defines how software components
communicate. It specifies what operations are available, what data they accept,
and what results or errors they return. For example, a weather application's API
might let another application request the current temperature for a city.

## What is a REST API?

A **REST API** is a web API designed around Representational State Transfer
(REST) architectural principles. It exposes resources, such as users or bookings,
through identifiers (usually URLs). Clients interact with representations of
those resources, often in JSON, using HTTP methods.

For example, `GET /bookings/123` can retrieve a representation of booking 123.

## REST architectural principles

1. **Client-server:** Clients handle their own concerns, such as the user
   interface, while servers manage resources and their state.
2. **Stateless:** Each request contains the information needed to process it.
   The server does not rely on a stored client session between requests.
3. **Cacheable:** Responses indicate whether and for how long they may be
   cached, so clients and intermediaries can reuse them when appropriate.
4. **Uniform interface:** Resources have identifiers; clients exchange resource
   representations; messages contain enough information to interpret them; and
   responses can provide links that guide available actions (hypermedia).
5. **Layered system:** Intermediaries such as proxies, gateways, and caches can
   sit between the client and server without the client needing to know the
   complete topology.
6. **Code on demand (optional):** A server may provide executable code to
   extend a client's functionality.

## REST vs SOAP

| Aspect | REST | SOAP |
| --- | --- | --- |
| Nature | Architectural style | Messaging protocol |
| Data format | Can use JSON, XML, and other representations | Uses XML messages |
| Transport | Commonly uses HTTP | Can use HTTP and other transports |
| Interface | Resource-oriented, typically using HTTP methods | Operations defined by a service contract, often using WSDL |
| Standards | Uses HTTP and other applicable web standards | Has its own standards, such as WS-Security |

REST is often chosen for lightweight web APIs. SOAP can be useful when a system
requires its formal contracts or established WS-* standards.

## HTTP vs HTTPS

- **HTTP** transfers requests and responses without transport encryption.
- **HTTPS** is HTTP protected by TLS. TLS encrypts data in transit, protects its
  integrity, and authenticates the server through its certificate. Client
  certificates can optionally authenticate the client.

HTTPS does not by itself guarantee that an API is secure: authentication,
authorization, and safe application behavior are still necessary.

## HTTP request and response structure

An HTTP request contains a method and target, headers, and an optional body.
For example, an HTTP/1.1 request that creates a booking could look like this:

```http
POST /bookings HTTP/1.1
Host: api.example.com
Content-Type: application/json
Accept: application/json

{"name":"Alex","date":"2027-01-15"}
```

An HTTP response contains a status code, headers, and an optional body:

```http
HTTP/1.1 201 Created
Content-Type: application/json
Location: /bookings/123

{"id":123,"name":"Alex","date":"2027-01-15"}
```

The status code indicates the outcome: `2xx` means success, `4xx` indicates a
client error, and `5xx` indicates a server error. For example, `404 Not Found`
means the requested resource could not be found.

## HTTP methods

| Method | Common use | Example |
| --- | --- | --- |
| **GET** | Retrieve a resource or collection. | `GET /bookings/123` |
| **HEAD** | Retrieve the response headers without the response body. | `HEAD /bookings/123` |
| **POST** | Submit data, often to create a resource. | `POST /bookings` |
| **PUT** | Create or replace the representation of a resource at a known URL. | `PUT /bookings/123` |
| **PATCH** | Apply a partial modification to a resource. | `PATCH /bookings/123` |
| **DELETE** | Remove a resource. | `DELETE /bookings/123` |
| **OPTIONS** | Find out which communication options are available for a resource. | `OPTIONS /bookings/123` |

GET, HEAD, and OPTIONS are safe methods: they are not intended to request a
state change. GET, HEAD, OPTIONS, PUT, and DELETE are **idempotent**, meaning
repeated identical requests have the same intended effect as one request. Their
responses may still differ. POST is generally not idempotent; PATCH may or may
not be, depending on the update.

### OPTIONS and CORS

An OPTIONS request can discover the methods a resource supports. A server may
include an `Allow` header in its response:

```http
OPTIONS /bookings/123 HTTP/1.1
Host: api.example.com
```

```http
HTTP/1.1 204 No Content
Allow: GET, PUT, PATCH, DELETE, OPTIONS
```

Browsers also use OPTIONS for a **CORS preflight** before certain cross-origin
requests. The preflight asks whether the server permits the origin, method, and
any requested headers. For example:

```http
OPTIONS /bookings/123 HTTP/1.1
Host: api.example.com
Origin: https://app.example.com
Access-Control-Request-Method: PATCH
Access-Control-Request-Headers: content-type
```

```http
HTTP/1.1 204 No Content
Access-Control-Allow-Origin: https://app.example.com
Access-Control-Allow-Methods: GET, PATCH, OPTIONS
Access-Control-Allow-Headers: Content-Type
```

The browser sends the actual request only if the preflight succeeds. The
`Allow` header describes supported methods; the `Access-Control-Allow-*`
headers specify cross-origin permissions. CORS is not a substitute for API
authentication or authorization.

### What do the HTTP status code classes 1xx through 5xx mean?

The first digit indicates the broad result of an HTTP request:

| Class | Meaning | Examples |
| --- | --- | --- |
| **1xx — Informational** | The request was received and processing is continuing. | `100 Continue` |
| **2xx — Success** | The request was successfully received and handled. | `200 OK`, `201 Created`, `204 No Content` |
| **3xx — Redirection** | The client needs to take an additional action, often following a redirect or using a cached response. | `301 Moved Permanently`, `302 Found`, `304 Not Modified` |
| **4xx — Client error** | The request has a problem, such as invalid input, missing authentication, or a missing resource. | `400 Bad Request`, `401 Unauthorized`, `403 Forbidden`, `404 Not Found` |
| **5xx — Server error** | The server failed to complete an otherwise valid request. | `500 Internal Server Error`, `502 Bad Gateway`, `503 Service Unavailable` |

Interview tip: `401 Unauthorized` means authentication is missing or invalid;
`403 Forbidden` means the server understood the request but refuses access.
`201 Created` commonly includes a `Location` header identifying the new
resource.

### What are HTTP headers?

HTTP headers are metadata sent with a request or response. They describe the
message, its body, authentication, caching, or connection behavior. For
example, `Authorization` can carry credentials, `Cache-Control` influences
caching, and `Location` can identify a created or redirected resource. Headers
are distinct from the body, which contains the resource representation or other
message data.

### What is the difference between Content-Type and Accept?

`Content-Type` describes the format of the body being sent in the current
message. For example, a JSON request body can use
`Content-Type: application/json`.

`Accept` tells the server which response formats the client can handle. For
example, `Accept: application/json` asks for a JSON response. A server may
respond with `415 Unsupported Media Type` when it cannot process the request
body's media type, or `406 Not Acceptable` when it cannot provide an acceptable
response format.

In short: `Content-Type` is what I am sending; `Accept` is what I can receive.

### What is the difference between a URL, URI, and endpoint?

A **URI (Uniform Resource Identifier)** identifies a resource. A **URL
(Uniform Resource Locator)** identifies a resource and indicates how or where
to access it; a URL is a type of URI.

An **API endpoint** is an address where an API exposes a resource or operation.
In common usage, it is described by the HTTP method and URL together. For
example, `GET https://api.example.com/bookings/123` is the endpoint for
retrieving booking 123.

### What is the difference between path parameters and query parameters?

Path parameters are part of the URL path and commonly identify a specific
resource. For example, in `GET /bookings/123`, `123` identifies the booking.

Query parameters follow `?` and commonly filter, sort, search, or paginate a
collection. For example, `GET /bookings?status=confirmed&page=2` filters and
pages the bookings collection.

As a rule of thumb, use the path to identify the resource and the query string
to refine the request.

### What does statelessness mean in REST?

Each request must contain the information the server needs to process it,
including authentication information when required. The server does not depend
on remembering a client's previous request or session to understand the
current request. Statelessness does not mean the server cannot store resource
data; it means request-to-request conversation state is not required.

### What do safe methods and idempotency mean?

A **safe** method is intended to retrieve information without changing
application state. `GET`, `HEAD`, and `OPTIONS` are safe methods.

An **idempotent** method has the same intended effect when the same request is
made once or multiple times. `GET`, `HEAD`, `OPTIONS`, `PUT`, and `DELETE` are
idempotent. For example, repeating a delete still leaves the resource deleted,
even if the later response differs. `POST` is generally not idempotent because
repeating a create request could create multiple resources; `PATCH` may or may
not be idempotent depending on the operation.

Safe and idempotent are different properties: `DELETE` is idempotent but not
safe. Idempotency is useful for safely retrying requests after network errors,
and APIs may provide idempotency keys for operations such as payments.

### What is the difference between JSON and XML?

JSON and XML are text-based formats for representing structured data. JSON
uses objects, arrays, and primitive values; XML uses nested elements and
attributes.

JSON is often compact and commonly used by modern web APIs. XML is more
verbose, supports attributes and mature schema tooling such as XSD, and is
often found in SOAP or established integrations. Neither is always better:
choose based on the API contract, client compatibility, tooling, and
requirements. An HTTP API can support either format using media types such as
`application/json` and `application/xml`.

