package com.smartcampus.api;

import com.smartcampus.api.exception.GlobalExceptionMapper;
import com.smartcampus.api.exception.LinkedResourceNotFoundExceptionMapper;
import com.smartcampus.api.exception.RoomNotEmptyExceptionMapper;
import com.smartcampus.api.exception.SensorUnavailableExceptionMapper;
import com.smartcampus.api.filter.LoggingFilter;
import com.smartcampus.api.resource.DiscoveryResource;
import com.smartcampus.api.resource.RoomResource;
import com.smartcampus.api.resource.SensorResource;
import java.util.HashSet;
import java.util.Set;
import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

@ApplicationPath("/api/v1")
public class SmartCampusApplication extends Application {

    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> classes = new HashSet<>();
        classes.add(DiscoveryResource.class);
        classes.add(RoomResource.class);
        classes.add(SensorResource.class);
        classes.add(RoomNotEmptyExceptionMapper.class);
        classes.add(LinkedResourceNotFoundExceptionMapper.class);
        classes.add(SensorUnavailableExceptionMapper.class);
        classes.add(GlobalExceptionMapper.class);
        classes.add(LoggingFilter.class);
        return classes;
    }
}
