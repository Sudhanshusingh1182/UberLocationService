package com.example.uberprojectlocationservice.configurations;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {
	
	@Value("${spring.data.redis.host}")
	private String redisHost; 
	
	@Value("${spring.data.redis.port}")
	private int port;
	
	@Bean
	public  RedisConnectionFactory redisConnectionFactory() {
		  JedisConnectionFactory jedisConnectionFactory= new JedisConnectionFactory();
		  jedisConnectionFactory.setHostName(redisHost);
		  jedisConnectionFactory.setPort(port);
		  return jedisConnectionFactory;
	} 
	
	@Bean
	public RedisTemplate<String, String> redisTemplate(){
		 RedisTemplate<String, String> redisTemplate = new RedisTemplate<>();
		 redisTemplate.setConnectionFactory( redisConnectionFactory());
		 redisTemplate.setKeySerializer(new StringRedisSerializer());
		 redisTemplate.setValueSerializer(new StringRedisSerializer());
		 return redisTemplate;
	}
}
