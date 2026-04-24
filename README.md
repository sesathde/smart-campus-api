# Smart Campus REST API (JAX-RS Coursework)

## API overview
This project implements a Smart Campus REST API using Java, JAX-RS (Jersey), Maven, and in-memory data structures (`HashMap`/`ArrayList`) only.

Base path: `/api/v1`

Main resources:
- `/rooms`
- `/sensors`
- `/sensors/{sensorId}/readings`

## Build and run
1. Open the project in NetBeans (or any Maven Java EE setup).
2. Clean and build:
   - `mvn clean package`
3. Deploy generated WAR to Tomcat 9.
4. Base URL example:
   - `http://localhost:8080/smart-campus-api/api/v1`

## Sample curl commands (testing)
```bash
curl -i http://localhost:8080/smart-campus-api/api/v1
```

```bash
curl -i -X POST http://localhost:8080/smart-campus-api/api/v1/rooms \
  -H "Content-Type: application/json" \
  -d "{\"id\":\"LIB-301\",\"name\":\"Library Quiet Study\",\"capacity\":120}"
```

```bash
curl -i -X POST http://localhost:8080/smart-campus-api/api/v1/sensors \
  -H "Content-Type: application/json" \
  -d "{\"id\":\"CO2-001\",\"type\":\"CO2\",\"status\":\"ACTIVE\",\"currentValue\":0.0,\"roomId\":\"LIB-301\"}"
```

```bash
curl -i "http://localhost:8080/smart-campus-api/api/v1/sensors?type=CO2"
```

```bash
curl -i -X POST http://localhost:8080/smart-campus-api/api/v1/sensors/CO2-001/readings \
  -H "Content-Type: application/json" \
  -d "{\"value\":550.7}"
```

```bash
curl -i http://localhost:8080/smart-campus-api/api/v1/sensors/CO2-001/readings
```

```bash
curl -i -X DELETE http://localhost:8080/smart-campus-api/api/v1/rooms/LIB-301
```

## Report answers (coursework questions only)

### Part 1
**Q1: JAX-RS resource lifecycle and impact on in-memory structures**

By default, JAX-RS resource classes are request-scoped (a new instance per request).  
Because data must survive across requests, this project stores state in shared static in-memory collections.  
If many requests happen together, unsynchronised shared collections can cause race conditions or inconsistent data, so in production a thread-safe strategy would be required.

**Q2: Why hypermedia (HATEOAS) matters**

Hypermedia links let clients discover valid next actions directly from API responses, reducing hard-coded paths.  
This improves maintainability because clients rely less on static external documentation when endpoints evolve.

### Part 2
**Q3: Returning IDs only vs full room objects**

IDs-only responses reduce payload size and bandwidth but force clients to make extra calls for details.  
Full room objects increase payload size but reduce client-side round trips and simplify client logic.

**Q4: Is DELETE idempotent here?**

Yes. If a room is successfully deleted, repeating the same DELETE does not create additional server state changes.  
The first call removes the room, and later identical calls return not found while state remains unchanged.

### Part 3
**Q5: @Consumes JSON mismatch consequences**

If a client sends an unsupported content type (for example `text/plain`), JAX-RS rejects the request before method processing and returns `415 Unsupported Media Type`.

**Q6: Query parameter vs path parameter for filtering**

Filtering a collection is best represented as a query parameter because it is optional search criteria, not a different resource identity.  
Using query strings also scales better when adding multiple filters.

### Part 4
**Q7: Benefits of sub-resource locator pattern**

The sub-resource locator keeps nested logic (`/sensors/{id}/readings`) in a dedicated class, so `SensorResource` stays focused on sensor-level operations.  
This separation improves readability, testing, and maintainability as nested endpoints grow.

### Part 5
**Q8: Why 422 is better than 404 for missing linked roomId in payload**

`422 Unprocessable Entity` is more accurate because the endpoint exists and the JSON format is valid, but the provided linked value (`roomId`) is semantically invalid.

**Q9: Stack trace exposure cybersecurity risk**

Raw stack traces can reveal internal package/class names, framework/library details, file paths, and code structure.  
Attackers can use this information to target known vulnerabilities and craft more precise attacks.

**Q10: Why use filters for logging instead of logging in every resource method**

Filters centralise cross-cutting behaviour in one place, avoid duplicated code, and guarantee consistent logging for all endpoints and outcomes.
