package com.example.uberprojectlocationservice.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.geo.Circle;
import org.springframework.data.geo.Distance;
import org.springframework.data.geo.GeoResult;
import org.springframework.data.geo.GeoResults;
import org.springframework.data.geo.Metrics;
import org.springframework.data.geo.Point;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.GeoOperations;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.example.uberprojectlocationservice.dto.DriverLocationDto;

@Service
public class RedisLocationServiceImpl implements LocationService {
	
	private StringRedisTemplate stringRedisTemplate;

	private static final String DRIVER_GEO_OPS_KEY = "drivers";
	private static final Double SEARCH_RADIUS = 100.0;
	
	public RedisLocationServiceImpl(StringRedisTemplate stringRedisTemplate) {
		this.stringRedisTemplate = stringRedisTemplate;
	}
	
	@Override
	public Boolean saveDriverLocation(String driverId, Double latitude, Double longitude) {
		GeoOperations<String, String> geoOps = stringRedisTemplate.opsForGeo();
		geoOps.add(DRIVER_GEO_OPS_KEY,
				new RedisGeoCommands.GeoLocation<>(driverId, new Point(
						latitude, longitude)));
		return true;
	}

	@Override
	public List<DriverLocationDto> getNearbyDrivers(Double latitude, Double longitude) {
		GeoOperations<String, String> geoOps = stringRedisTemplate.opsForGeo();
		Distance radius = new Distance(SEARCH_RADIUS, Metrics.KILOMETERS);
		Circle within = new Circle(
				new Point(latitude, longitude), radius);
		GeoResults<RedisGeoCommands.GeoLocation<String>> results = geoOps.radius(DRIVER_GEO_OPS_KEY, within);
		List<DriverLocationDto> driverList = new ArrayList<>();
		for (GeoResult<RedisGeoCommands.GeoLocation<String>> result : results) {
			Point point = geoOps.position(DRIVER_GEO_OPS_KEY, result.getContent().getName()).get(0);
			DriverLocationDto driverLocation = DriverLocationDto.builder()
					.driverId(result.getContent().getName())
					.latitude(point.getX())
					.longtitude(point.getY())
					.build();
			driverList.add(driverLocation);
		}
		return driverList;
	}

}
