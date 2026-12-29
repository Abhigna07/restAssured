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
| **POST** | Submit data, often to create a resource. | `POST /bookings` |
| **PUT** | Create or replace the representation of a resource at a known URL. | `PUT /bookings/123` |
| **PATCH** | Apply a partial modification to a resource. | `PATCH /bookings/123` |
| **DELETE** | Remove a resource. | `DELETE /bookings/123` |
| **OPTIONS** | Find out which communication options are available for a resource. | `OPTIONS /bookings/123` |

GET and OPTIONS are safe methods: they are not intended to request a state
change. GET, OPTIONS, PUT, and DELETE are **idempotent**, meaning repeated
identical requests have the same intended effect as one request. Their responses
may still differ. POST is generally not idempotent; PATCH may or may not be,
depending on the update.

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