# Final validation checklist

## ✅ Covered (spec + rubric)
- Maven WAR project created with Jersey dependencies only (`jersey-container-servlet`, `jersey-hk2`, `jersey-media-json-jackson`).
- JAX-RS application class implemented with `@ApplicationPath("/api/v1")`.
- POJOs implemented with required fields only:
  - `Room`: `id`, `name`, `capacity`, `sensorIds`
  - `Sensor`: `id`, `type`, `status`, `currentValue`, `roomId`
  - `SensorReading`: `id`, `timestamp`, `value`
- Discovery endpoint implemented:
  - `GET /api/v1` with simple metadata + links.
- Room endpoints implemented:
  - `GET /rooms`, `POST /rooms`, `GET /rooms/{id}`, `DELETE /rooms/{id}`
  - Deletion blocked if room still has sensors.
- Sensor endpoints implemented:
  - `POST /sensors` with roomId existence validation.
  - `GET /sensors`
  - `GET /sensors?type=CO2` filtering via `@QueryParam`.
- Sub-resource locator implemented:
  - `SensorResource` locator for `/sensors/{sensorId}/readings`
  - Separate `SensorReadingResource` class.
- Sensor reading endpoints implemented:
  - `GET` and `POST` for readings under sensor context.
  - Posting reading updates parent `Sensor.currentValue`.
- Exception handling implemented exactly as requested:
  - `RoomNotEmptyException` -> 409
  - `LinkedResourceNotFoundException` -> 422
  - `SensorUnavailableException` -> 403
  - `ExceptionMapper<Throwable>` -> 500
  - JSON error responses used.
- Logging filter implemented:
  - Implements `ContainerRequestFilter` and `ContainerResponseFilter`
  - Logs method, URI, and status via `java.util.logging`.
- README includes:
  - API overview
  - build/run steps
  - 5+ curl commands
  - answers to coursework questions only (concise).
- Video demo script provided in `VIDEO_DEMO_SCRIPT.md` for a 10-minute walkthrough.

## ⚠️ Possible mark risks
- Maven is not installed in this machine environment, so `mvn clean package` could not be executed here for runtime verification.
- If your tutor expects exact package/class names from sample wording (e.g., `SensorRoomResource` name), current naming is equivalent but should still be accepted because endpoint behavior matches the specification.
- In-memory collections are shared static structures; this is correct for coursework constraints, but report notes concurrency implications briefly only.
