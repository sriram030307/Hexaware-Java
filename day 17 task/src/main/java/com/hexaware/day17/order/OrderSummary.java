package com.hexaware.day17.order;
import java.time.LocalDateTime;
public record OrderSummary(long orderId, String productName, int quantity, String status, LocalDateTime createdAt) {}
