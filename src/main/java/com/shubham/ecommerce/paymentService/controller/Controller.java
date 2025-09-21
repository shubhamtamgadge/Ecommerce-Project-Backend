package com.shubham.ecommerce.paymentService.controller;

import com.shubham.ecommerce.paymentService.entity.PaymentOrder;
import com.shubham.ecommerce.paymentService.service.PaymentService;
import com.shubham.ecommerce.securityConfig.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/payment")
//@CrossOrigin("*")
public class Controller {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    public JwtUtil jwtUtil;


    @PostMapping("/create-order")
    public ResponseEntity<String> createOrder(@RequestHeader(value = "Authorization",required = false) String authorizationHeader,@RequestBody PaymentOrder order)
    {

        if(authorizationHeader != null && authorizationHeader.startsWith("Bearer ")){
            String token = authorizationHeader.substring(7);

            if(jwtUtil.validateToken(token)){
                System.out.println("token is valid..");
                try{
                    String serviceOrder = paymentService.createOrder(order);
                    System.out.println("order placed !!!");
                    return ResponseEntity.ok(serviceOrder);
                }
                catch (Exception e)
                {
                    return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                            .body("Error creating order");
                }

            }
            else{
                return  ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("Invalid token");

            }
        }
        else{
            return  ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Authorization Header is missing");
        }


    }


    @PostMapping("/update-order")
    public ResponseEntity<String> updateOrderStatus(
                                                    @RequestParam String orderId,
                                                    @RequestParam String status)
    {
        paymentService.updateOrderStatus(orderId,status);
        System.out.println("Email sent successfully...");
        return ResponseEntity.ok("Order updated successfully And Email sent");
    }
}

