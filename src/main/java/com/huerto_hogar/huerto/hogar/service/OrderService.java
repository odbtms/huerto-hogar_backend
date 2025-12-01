package com.huerto_hogar.huerto.hogar.service;

import com.huerto_hogar.huerto.hogar.dto.order.*;
import com.huerto_hogar.huerto.hogar.exception.NotFoundException;
import com.huerto_hogar.huerto.hogar.model.Order;
import com.huerto_hogar.huerto.hogar.model.OrderItem;
import com.huerto_hogar.huerto.hogar.model.OrderStatus;
import com.huerto_hogar.huerto.hogar.model.User;
import com.huerto_hogar.huerto.hogar.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    @Transactional
    public OrderResponse createOrder(OrderRequest request, User user) {
        Order order = Order.builder()
                .user(user)
                .userEmail(user != null ? user.getEmail() : null)
                .userName(user != null ? user.getFullName() : null)
                .total(request.getTotal())
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        List<OrderItem> orderItems = request.getItems().stream()
                .map(itemRequest -> OrderItem.builder()
                        .order(order)
                        .productId(itemRequest.getProductId())
                        .nombre(itemRequest.getNombre())
                        .cantidad(itemRequest.getCantidad())
                        .precioUnitario(itemRequest.getPrecioUnitario())
                        .build())
                .collect(Collectors.toList());

        order.setItems(orderItems);
        orderRepository.save(order);

        return toResponse(order);
    }

    public List<OrderResponse> getAllOrders(String status, UUID userId, LocalDateTime from, LocalDateTime to) {
        OrderStatus orderStatus = status != null ? OrderStatus.fromValue(status) : null;
        
        List<Order> orders = orderRepository.findByFilters(orderStatus, userId, from, to);
        return orders.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public OrderResponse getOrderById(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pedido no encontrado"));
        return toResponse(order);
    }

    @Transactional
    public OrderResponse updateOrderStatus(UUID id, OrderStatusUpdateRequest request) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pedido no encontrado"));

        order.setStatus(OrderStatus.fromValue(request.getStatus()));
        orderRepository.save(order);

        return toResponse(order);
    }

    public List<OrderResponse> getMyOrders(User user) {
        List<Order> orders = orderRepository.findByUser(user);
        return orders.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private OrderResponse toResponse(Order order) {
        List<OrderItemResponse> itemResponses = order.getItems().stream()
                .map(item -> OrderItemResponse.builder()
                        .productId(item.getProductId())
                        .nombre(item.getNombre())
                        .cantidad(item.getCantidad())
                        .precioUnitario(item.getPrecioUnitario())
                        .build())
                .collect(Collectors.toList());

        return OrderResponse.builder()
                .id(order.getId())
                .userId(order.getUser() != null ? order.getUser().getId() : null)
                .userEmail(order.getUserEmail())
                .userName(order.getUserName())
                .items(itemResponses)
                .total(order.getTotal())
                .status(order.getStatus().getValue())
                .createdAt(order.getCreatedAt())
                .build();
    }
}
