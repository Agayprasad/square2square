package com.stackroute.controller;

import java.util.Optional;

import com.razorpay.RazorpayException;
import com.stackroute.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.stackroute.model.OrderRequestModel;
import com.stackroute.model.OrderResponseModel;
import com.stackroute.model.Payment;


@RestController
@CrossOrigin
@RequestMapping("/api/v5")
public class PaymentController {

    public PaymentService paymentService;

    @GetMapping("/")
    public String welcome(){

        return "Welcome to Square 2 Square Application Payment Service ";
    }

    @Autowired
    public PaymentController(PaymentService paymentService) {
        super();
        this.paymentService = paymentService;
    }
     /*
    HTTP METHOD-POST
    API ENDPOINT- api/v5/add
    Request Body
    Response code-200 OK,400 BadRequest
     */

    @PostMapping
    public Payment createOrder(@RequestBody OrderRequestModel orderRequest) throws RazorpayException {
        return paymentService.makePayment(orderRequest);
    }
     /*
    HTTP METHOD-GET
    API ENDPOINT- api/v5/getPayment
    PathVariable
    Response code-200 OK,400 BadRequest
     */

    @GetMapping("/{id}")
    public Optional<Payment> getPayments(@PathVariable String id) {
        return paymentService.getPayment(id);
    }
    /*
    HTTP METHOD-PUT
    API ENDPOINT- api/v5/Update
    PathVariable
    Response code-200 OK,400 BadRequest
     */

    @PutMapping("/{id}/{status}")
    public  Optional<Payment> updateOrder(@PathVariable String status, @PathVariable("id") String id) {
        return paymentService.updatePayment(id, status);
    }
    /*
    HTTP METHOD-DELETE
    API ENDPOINT- api/v5/Delete
    PathVariable
    Response code-200 OK,400 BadRequest
     */

    @DeleteMapping("/{id}")
    public ResponseEntity deletepaymentmathod(@PathVariable String id) {
        paymentService.deletePayment(id);
        return new ResponseEntity(HttpStatus.OK);

    }

}