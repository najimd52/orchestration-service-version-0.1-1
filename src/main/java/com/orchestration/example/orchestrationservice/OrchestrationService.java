package com.orchestration.example.orchestrationservice;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.orchestration.example.modal.Order;
import com.orchestration.example.modal.User;

@Service
public class OrchestrationService {
	
	 private final RestTemplate restTemplate;

	    public OrchestrationService(RestTemplate restTemplate) {
	        this.restTemplate = restTemplate;
	    }

	    public void processOrder(Order order) {
	        // Call UserService and OrderService synchronously
	        restTemplate.postForEntity("http://localhost:8081/users", order.getUser(), User.class);
	        restTemplate.postForEntity("http://localhost:8082/orders", order, Order.class);
	    }


}
