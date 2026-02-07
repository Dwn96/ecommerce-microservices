package com.ecommerce.microservices.order.service;

import com.ecommerce.microservices.order.client.InventoryClient;
import com.ecommerce.microservices.order.dto.OrderRequest;
import com.ecommerce.microservices.order.model.Order;
import com.ecommerce.microservices.order.repository.OrderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
public class OrderService {

    private  final OrderRepository orderRepository;
    private final InventoryClient inventoryClient;

    public OrderService(OrderRepository orderRepository, InventoryClient inventoryClient) {
        this.orderRepository = orderRepository;
        this.inventoryClient = inventoryClient;
    }

    public String placeOrder(OrderRequest orderRequest) {
//        var isProductInStock = inventoryClient
//                .isInStock(orderRequest.skuCode(), orderRequest.quantity());
        if(true) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Product with SkuCode " + orderRequest.skuCode() +" is not in stock");
        }
        Order order = new Order();
        String orderId = UUID.randomUUID().toString();
        order.setOrderNumber(orderId);
        order.setPrice(orderRequest.price());
        order.setSkuCode(orderRequest.skuCode());
        order.setQuantity(orderRequest.quantity());
        orderRepository.save(order);
        return orderId;
    }
}
