package com.example.uberprojectlocationservice.services;

import java.util.List;

import com.example.uberprojectlocationservice.dto.DriverLocationDto;

public interface LocationService {
	
	Boolean saveDriverLocation(String driverId, Double latitude, Double longitude);
	
	List<DriverLocationDto> getNearbyDrivers(Double latitude, Double longitude);
	
	
}
