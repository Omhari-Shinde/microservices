package com.example.notificationservice.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderNotificationConsumer {

	@KafkaListener(topics = "order-topic", groupId = "notification-group")
	public void consume(String message) {
		System.out.println("📢 Notification received: " + message);
	}
}