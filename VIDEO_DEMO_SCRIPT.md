# 10-minute video demo script

## 0:00 - 1:00 Introduction
- Briefly introduce project title: Smart Campus REST API.
- Confirm stack: Java + JAX-RS (Jersey), Maven, in-memory HashMap/ArrayList.
- Show base URL: `/api/v1`.

## 1:00 - 2:00 Discovery endpoint
- Run: `GET /api/v1`.
- Explain metadata and links (`rooms`, `sensors`) returned in JSON.

## 2:00 - 4:00 Room endpoints
- Run: `POST /rooms` to create `LIB-301`.
- Show `201 Created` and `Location` header.
- Run: `GET /rooms`.
- Run: `GET /rooms/LIB-301`.

## 4:00 - 6:00 Sensor endpoints and validation
- Run invalid sensor create with non-existent `roomId`.
- Show `422` JSON error.
- Run valid `POST /sensors` for `CO2-001` in `LIB-301`.
- Run: `GET /sensors`.
- Run: `GET /sensors?type=CO2`.

## 6:00 - 8:00 Sub-resource readings
- Run: `POST /sensors/CO2-001/readings`.
- Explain that reading is stored and parent `Sensor.currentValue` is updated.
- Run: `GET /sensors/CO2-001/readings`.

## 8:00 - 9:00 Exception mapping checks
- Set sensor status to `MAINTENANCE` (or create one with this status).
- Try `POST /sensors/{id}/readings`.
- Show `403` JSON error.
- Try deleting room with linked sensor: `DELETE /rooms/LIB-301`.
- Show `409` JSON error.

## 9:00 - 10:00 Logging and close
- Show server console logs from `LoggingFilter`:
  - request method + URI
  - response status
- Recap that all required tasks are implemented.
