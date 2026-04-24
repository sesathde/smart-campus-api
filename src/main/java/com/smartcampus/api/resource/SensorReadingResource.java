package com.smartcampus.api.resource;

import com.smartcampus.api.exception.LinkedResourceNotFoundException;
import com.smartcampus.api.exception.SensorUnavailableException;
import com.smartcampus.api.model.Sensor;
import com.smartcampus.api.model.SensorReading;
import com.smartcampus.api.store.InMemoryStore;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorReadingResource {
    private final String sensorId;

    public SensorReadingResource(String sensorId) {
        this.sensorId = sensorId;
    }

    @GET
    public Response getReadings() {
        Sensor sensor = InMemoryStore.SENSORS.get(sensorId);
        if (sensor == null) {
            throw new LinkedResourceNotFoundException("sensorId " + sensorId + " does not exist.");
        }
        List<SensorReading> readings = InMemoryStore.getReadings(sensorId);
        return Response.ok(readings).build();
    }

    @POST
    public Response createReading(SensorReading reading) {
        Sensor sensor = InMemoryStore.SENSORS.get(sensorId);
        if (sensor == null) {
            throw new LinkedResourceNotFoundException("sensorId " + sensorId + " does not exist.");
        }
        if ("MAINTENANCE".equalsIgnoreCase(sensor.getStatus()) || "OFFLINE".equalsIgnoreCase(sensor.getStatus())) {
            throw new SensorUnavailableException("Sensor " + sensorId + " is unavailable for new readings.");
        }

        if (reading.getId() == null || reading.getId().trim().isEmpty()) {
            reading.setId(UUID.randomUUID().toString());
        }
        if (reading.getTimestamp() <= 0) {
            reading.setTimestamp(System.currentTimeMillis());
        }

        InMemoryStore.getReadings(sensorId).add(reading);
        sensor.setCurrentValue(reading.getValue());

        Map<String, Object> body = new HashMap<>();
        body.put("sensorId", sensorId);
        body.put("reading", reading);
        return Response.status(Response.Status.CREATED).entity(body).build();
    }
}
