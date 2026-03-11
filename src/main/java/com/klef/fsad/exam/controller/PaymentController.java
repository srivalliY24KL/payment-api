package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.payment;
import com.klef.fsad.exam.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    PaymentService service;

    @PostMapping("/add")
    public payment addPayment(@RequestBody payment p)
    {
        return service.addPayment(p);
    }

    @GetMapping("/view")
    public List<payment> viewPayments()
    {
        return service.getPayments();
    }
}
