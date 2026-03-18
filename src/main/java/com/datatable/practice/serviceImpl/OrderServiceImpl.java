package com.datatable.practice.serviceImpl;

import com.datatable.practice.dao.CustomerRepository;
import com.datatable.practice.dao.OrderRepository;
import com.datatable.practice.dao.ProductVarientRepository;
import com.datatable.practice.dto.OrderDto;
import com.datatable.practice.dto.OrderItemDto;
import com.datatable.practice.dto.WhatsappRequestDto;
import com.datatable.practice.entities.Customer;
import com.datatable.practice.entities.Order;
import com.datatable.practice.entities.OrderItem;
import com.datatable.practice.entities.ProductVarient;
import com.datatable.practice.exception.ResourceNotFoundException;
import com.datatable.practice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ProductVarientRepository productVariantRepository;

    @Autowired
//    private WhatsappCloudServiceImpl whatsappCloudService;

    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public OrderDto createOrder(OrderDto OrderDto) {
        // Validate customer exists
        Customer customer = customerRepository.findById(OrderDto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + OrderDto.getCustomerId()));

        // Generate order number
        String orderNumber = generateOrderNumber();

        // Create order
        Order order = new Order();
        order.setOrderNumber(orderNumber);
        order.setCustomer(customer);
        order.setOrderDate(LocalDateTime.now());
        order.setSubTotal(OrderDto.getSubTotal());
        order.setDiscountPercentage(OrderDto.getDiscountPercentage());
        order.setDiscountAmount(OrderDto.getDiscountAmount());
        order.setTaxPercentage(OrderDto.getTaxPercentage());
        order.setTaxAmount(OrderDto.getTaxAmount());
        order.setGrandTotal(OrderDto.getGrandTotal());
        order.setPaymentMethod(OrderDto.getPaymentMethod());
        order.setOrderNotes(OrderDto.getOrderNotes());
        order.setOrderStatus("CONFIRMED");

        // Create order items
        for (OrderItemDto itemDTO : OrderDto.getItems()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);

            // If product variant exists, link it
            if (itemDTO.getProductVariantId() != null) {
                ProductVarient variant = productVariantRepository.findById(itemDTO.getProductVariantId())
                        .orElse(null);
                if (variant != null) {
                    orderItem.setProductVarient(variant);
                    // Update stock
                    variant.setQuantity(variant.getQuantity() - itemDTO.getQuantity());
                    productVariantRepository.save(variant);
                }
            }

//            orderItem.setProductName(variant.getProduct().getProductName());
            orderItem.setProductName(itemDTO.getProductName());
            System.out.println(">>>>>"+orderItem.getProductName());
            orderItem.setSizeMl(itemDTO.getSizeMl());
            orderItem.setQuantity(itemDTO.getQuantity());
            orderItem.setPrice(itemDTO.getPrice());
            orderItem.setTotalPrice(itemDTO.getTotalPrice());

            order.getItems().add(orderItem);
        }

        Order savedOrder = orderRepository.save(order);

        // Prepare response DTO
        OrderDto responseDTO = modelMapper.map(savedOrder, OrderDto.class);
        responseDTO.setCustomerName(customer.getName());
        responseDTO.setCustomerPhone(customer.getPhone());

        WhatsappRequestDto dto = new WhatsappRequestDto();
        dto.setPhoneNumber(customer.getPhone());
        dto.setOrderId(order.getId());
        dto.setCustomMessage("Rushikesh Thakare");
        dto.setMessageType("");
//        whatsappCloudService.sendBill(order,dto,customer );
        return responseDTO;
    }

    private String generateOrderNumber() {
        String prefix = "ORD";
        String date = LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyMMdd"));
        String random = String.format("%04d", (int) (Math.random() * 10000));
        return prefix + "-" + date + "-" + random;
    }

    @Override
    @Transactional
    public OrderDto updateOrder(Long id, OrderDto OrderDto) {
        Order existingOrder = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));

        // Only allow updating certain fields
        existingOrder.setPaymentMethod(OrderDto.getPaymentMethod());
        existingOrder.setOrderNotes(OrderDto.getOrderNotes());
        existingOrder.setOrderStatus(OrderDto.getOrderStatus());

        Order updatedOrder = orderRepository.save(existingOrder);
        OrderDto responseDTO = modelMapper.map(updatedOrder, OrderDto.class);

        if (updatedOrder.getCustomer() != null) {
            responseDTO.setCustomerName(updatedOrder.getCustomer().getName());
            responseDTO.setCustomerPhone(updatedOrder.getCustomer().getPhone());
        }

        return responseDTO;
    }

    @Override
    public OrderDto getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));

        OrderDto OrderDto = modelMapper.map(order, OrderDto.class);
        if (order.getCustomer() != null) {
            OrderDto.setCustomerName(order.getCustomer().getName());
            OrderDto.setCustomerPhone(order.getCustomer().getPhone());
        }

        return OrderDto;
    }

    @Override
    public OrderDto getOrderByOrderNumber(String orderNumber) {
        Order order = orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with number: " + orderNumber));

        OrderDto OrderDto = modelMapper.map(order, OrderDto.class);
        if (order.getCustomer() != null) {
            OrderDto.setCustomerName(order.getCustomer().getName());
            OrderDto.setCustomerPhone(order.getCustomer().getPhone());
        }

        return OrderDto;
    }

    @Override
    public List<OrderDto> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(order -> {
                    OrderDto dto = modelMapper.map(order, OrderDto.class);
                    if (order.getCustomer() != null) {
                        dto.setCustomerName(order.getCustomer().getName());
                        dto.setCustomerPhone(order.getCustomer().getPhone());
                    }
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderDto> getOrdersByCustomerId(Long customerId) {
        return orderRepository.findByCustomerId(customerId).stream()
                .map(order -> {
                    OrderDto dto = modelMapper.map(order, OrderDto.class);
                    if (order.getCustomer() != null) {
                        dto.setCustomerName(order.getCustomer().getName());
                        dto.setCustomerPhone(order.getCustomer().getPhone());
                    }
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderDto> getOrdersByStatus(String status) {
        return orderRepository.findByOrderStatus(status).stream()
                .map(order -> {
                    OrderDto dto = modelMapper.map(order, OrderDto.class);
                    if (order.getCustomer() != null) {
                        dto.setCustomerName(order.getCustomer().getName());
                        dto.setCustomerPhone(order.getCustomer().getPhone());
                    }
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderDto> searchOrders(String searchTerm) {
        return orderRepository.searchOrders(searchTerm).stream()
                .map(order -> {
                    OrderDto dto = modelMapper.map(order, OrderDto.class);
                    if (order.getCustomer() != null) {
                        dto.setCustomerName(order.getCustomer().getName());
                        dto.setCustomerPhone(order.getCustomer().getPhone());
                    }
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderDto> getOrdersBetweenDates(LocalDateTime startDate, LocalDateTime endDate) {
        return orderRepository.findOrdersBetweenDates(startDate, endDate).stream()
                .map(order -> {
                    OrderDto dto = modelMapper.map(order, OrderDto.class);
                    if (order.getCustomer() != null) {
                        dto.setCustomerName(order.getCustomer().getName());
                        dto.setCustomerPhone(order.getCustomer().getPhone());
                    }
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));

        // Restore stock for each item
        for (OrderItem item : order.getItems()) {
            if (item.getProductVarient() != null) {
                ProductVarient variant = item.getProductVarient();
                variant.setQuantity(variant.getQuantity() + item.getQuantity());
                productVariantRepository.save(variant);
            }
        }

        orderRepository.deleteById(id);
    }

    @Override
    public Double getTotalRevenueBetweenDates(LocalDateTime startDate, LocalDateTime endDate) {
        Double revenue = orderRepository.getTotalRevenueBetweenDates(startDate, endDate);
        return revenue != null ? revenue : 0.0;
    }

    @Override
    @Transactional
    public OrderDto updateOrderStatus(Long id, String status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));

        order.setOrderStatus(status);
        Order updatedOrder = orderRepository.save(order);

        OrderDto OrderDto = modelMapper.map(updatedOrder, OrderDto.class);
        if (updatedOrder.getCustomer() != null) {
            OrderDto.setCustomerName(updatedOrder.getCustomer().getName());
            OrderDto.setCustomerPhone(updatedOrder.getCustomer().getPhone());
        }

        return OrderDto;
    }
}
