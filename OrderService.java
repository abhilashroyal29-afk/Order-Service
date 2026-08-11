package com.microservice.order.service;

import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.microservice.order.dto.OrderResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
	
	private final RestTemplate restTemplate;
	
	public OrderResponse getOrder(Long orderId) {
		
		Map user = restTemplate.getForObject("http://localhost:8081/users/1", Map.class);
		
		return new OrderResponse(orderId,user.get("name").toString());
		
		
	}
		
	

}
