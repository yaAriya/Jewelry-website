package com.example.jewelry.service;

import com.example.jewelry.dto.OrderCreateRequest;
import com.example.jewelry.dto.OrderItemRequest;
import com.example.jewelry.dto.OrderResponse;
import com.example.jewelry.exception.BadRequestException;
import com.example.jewelry.exception.ResourceNotFoundException;
import com.example.jewelry.model.Order;
import com.example.jewelry.model.OrderItem;
import com.example.jewelry.model.Product;
import com.example.jewelry.repository.OrderRepository;
import com.example.jewelry.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public OrderResponse createOrder(OrderCreateRequest request) {
        Order order = new Order();
        order.setCustomerName(request.getCustomerName().trim());
        order.setCustomerPhone(request.getCustomerPhone().trim());
        order.setCustomerEmail(request.getCustomerEmail());
        order.setDeliveryMethod(request.getDeliveryMethod());
        order.setDeliveryAddress(request.getDeliveryAddress());
        order.setComment(request.getComment());

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemRequest itemRequest : request.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + itemRequest.getProductId()));

            if (!product.isInStock()) {
                throw new BadRequestException("Product is out of stock: " + product.getName());
            }
            if (itemRequest.getQuantity() < 1) {
                throw new BadRequestException("Quantity must be at least 1");
            }

            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setProductName(product.getName());
            item.setUnitPrice(product.getPrice());
            item.setQuantity(itemRequest.getQuantity());
            item.setLineTotal(product.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity())));

            order.addItem(item);
            total = total.add(item.getLineTotal());
        }

        order.setTotalAmount(total);
        Order saved = orderRepository.save(order);

        return new OrderResponse(
                saved.getId(),
                saved.getStatus().name(),
                saved.getTotalAmount(),
                saved.getCreatedAt(),
                "Order accepted. We will contact you to confirm the details."
        );
    }
}
