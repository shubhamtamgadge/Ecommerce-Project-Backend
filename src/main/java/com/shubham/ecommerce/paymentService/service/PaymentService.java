package com.shubham.ecommerce.paymentService.service;

import com.fasterxml.jackson.databind.util.JSONPObject;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

import com.shubham.ecommerce.dto.OrderDTO;
import com.shubham.ecommerce.entity.Orders;
import com.shubham.ecommerce.paymentService.entity.PaymentOrder;
import com.shubham.ecommerce.paymentService.repo.PaymentRepo;
import com.shubham.ecommerce.repo.OrderRepository;
import com.shubham.ecommerce.repo.UserRepository;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

@Service
public class PaymentService {

    @Value("${razorpay.key_id}")
    private String keyId;

    @Value("${razorpay.key_secret}")
    private String keySecret;

    @Autowired
    PaymentRepo paymentRepo;

    @Autowired
    EmailService emailService;

    @Autowired
    OrderRepository orderRepository;

    @Autowired
    UserRepository userRepository;


    public String createOrder(PaymentOrder orderDetails) throws RazorpayException {
        RazorpayClient client=new RazorpayClient(keyId,keySecret);

        //json
        JSONObject orderRequest=new JSONObject();
        orderRequest.put("amount",(int)(orderDetails.getAmount()*100)); //paise
        orderRequest.put("currency","INR");
        orderRequest.put("receipt","txn_"+ UUID.randomUUID());

        Order razorpayOrder=client.orders.create(orderRequest);
        System.out.println(razorpayOrder.toString());
        orderDetails.setOrderId(razorpayOrder.get("id"));
        orderDetails.setStatus("CREATED");
        orderDetails.setCreatedAt(LocalDateTime.now());

        paymentRepo.save(orderDetails);
        return razorpayOrder.toString();
    }

    public void updateOrderStatus( String orderId, String status) {
        PaymentOrder order = paymentRepo.findByOrderId(orderId);
        order.setOrderId(orderId);
        order.setStatus(status);
        paymentRepo.save(order);

        if("SUCCESS".equalsIgnoreCase(status))
        {
            emailService.sendEmail(order.getEmail(), order.getName(),order.getAmount(),order.getOrderId());

            Orders orders = new Orders();
            orders.setStatus(status);
            orders.setOrderDate(new Date());
            orders.setTotalAmount(order.getAmount());
            orders.setUser(userRepository.findByEmail(order.getEmail()));
            orderRepository.save(orders);


        }
    }
}