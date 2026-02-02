package com.example.order_service.service;

import com.example.order_service.client.UserClient;
import com.example.order_service.entity.Order;
import com.example.order_service.repository.OrderRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

	private final OrderRepository orderRepository;
	private final UserClient userClient;
	private final KafkaTemplate<String, String> kafkaTemplate;

	public OrderServiceImpl(OrderRepository orderRepository, UserClient userClient,
			KafkaTemplate<String, String> kafkaTemplate) {
		this.orderRepository = orderRepository;
		this.userClient = userClient;
		this.kafkaTemplate = kafkaTemplate;
	}

	@Override
	public Order createOrder(Order order) {
// Call User Service
		userClient.getUserById(order.getUserId());

		Order savedOrder = orderRepository.save(order);

// Publish Kafka event
		kafkaTemplate.send("order-topic", "Order created with id: " + savedOrder.getId());

		return savedOrder;
	}
}