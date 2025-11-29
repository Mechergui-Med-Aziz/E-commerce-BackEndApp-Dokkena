package com.example.demo.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.PaymentService;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/create")
    public Map<String, Object> createPayment(@RequestBody Map<String, Object> data) throws Exception {
        Long amount = Long.valueOf(data.get("amount").toString());

        String clientSecret = paymentService.createPaymentIntent(amount);

        Map<String, Object> response = new HashMap<>();
        response.put("clientSecret", clientSecret);

        return response;
    }
}
