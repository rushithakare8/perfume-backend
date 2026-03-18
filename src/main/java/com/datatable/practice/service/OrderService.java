package com.datatable.practice.service;
import com.datatable.practice.dto.OrderDto;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderService {
    OrderDto createOrder(OrderDto OrderDto);
    OrderDto updateOrder(Long id, OrderDto OrderDto);
    OrderDto getOrderById(Long id);
    OrderDto getOrderByOrderNumber(String orderNumber);
    List<OrderDto> getAllOrders();
    List<OrderDto> getOrdersByCustomerId(Long customerId);
    List<OrderDto> getOrdersByStatus(String status);
    List<OrderDto> searchOrders(String searchTerm);
    List<OrderDto> getOrdersBetweenDates(LocalDateTime startDate, LocalDateTime endDate);
    void deleteOrder(Long id);
    Double getTotalRevenueBetweenDates(LocalDateTime startDate, LocalDateTime endDate);
    OrderDto updateOrderStatus(Long id, String status);
}
