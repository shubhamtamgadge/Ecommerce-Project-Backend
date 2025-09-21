package com.shubham.ecommerce.controller;


import com.shubham.ecommerce.dto.OrderDTO;
import com.shubham.ecommerce.entity.OrderItem;
import com.shubham.ecommerce.entity.OrderRequest;
import com.shubham.ecommerce.repo.OrderItemRepository;
import com.shubham.ecommerce.service.OrderService;
import com.shubham.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
//@CrossOrigin("*")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    ProductService productService;

    @PostMapping("/place/{userId}")
    public OrderDTO placeOrder(@PathVariable Long userId, @RequestBody OrderRequest orderRequest)
    {
        return orderService.placeOrder(userId,orderRequest.getProductQuantities(),orderRequest.getTotalAmount());
    }

    @GetMapping("/all-orders")
    public List<OrderDTO> getAllOrders()
    {
        return orderService.getAllOrders();
    }

    @GetMapping("/user/{userId}")
    public List<OrderDTO> getOrderByUser(@PathVariable Long userId)
    {
        return orderService.getOrderByUser(userId);
    }

    @PostMapping("/saveOrder")
    public ResponseEntity<String> saveOrderItems(@RequestBody List<OrderItem> orderItems){

        orderItems.forEach((product)->{
            System.out.println("printing the product details - "+product);
            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(productService.getProductById(product.getId()));
            orderItem.setQuantity(product.getQuantity());
            orderItemRepository.save(orderItem);

        });
        return ResponseEntity.ok("orderItem saved successfully");
    }
}