package com.stackroute.service;

import java.math.BigInteger;
import java.util.Optional;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.stackroute.model.OrderRequestModel;
import com.stackroute.model.OrderResponseModel;
import com.stackroute.model.Payment;
import com.stackroute.repository.PaymentRepoDao;

@Service
public class PaymentService{

    @Autowired
    private PaymentRepoDao paymentDao;

    private RazorpayClient client;
    private static final String SECRET_ID1 = "rzp_test_G6FGLv7baQFcru";
    private static final String SECRET_KEY1 = "3uk6hJKGKUG8MIKucsaMGrVF";

    private String rzOrderId;

    public Payment makePayment(OrderRequestModel orderRequest) throws RazorpayException {

        OrderResponseModel response = new OrderResponseModel();


                client = new RazorpayClient(SECRET_ID1, SECRET_KEY1);


            Order order = createRazorPayOrder(orderRequest.getAmount());

            String orderId = (String) order.get("id");

            rzOrderId = orderId;
            System.out.println("----> Order ID : " + rzOrderId);

            response.setRazorpayOrderId(orderId);
            response.setAplicationFee("" + orderRequest.getAmount());


            Payment info = new Payment();
            info.setPaymentId(response.razorpayOrderId);
            info.setModeOfPayment("UPI");
            info.setAmount(orderRequest.getAmount());
            info.setPaymentStatus("Pending");
            info.setUserEmail(orderRequest.getEmailId());
            info.setBookingId(response.razorpayOrderId);
            System.out.println(info.toString());
            return paymentDao.save(info);



    }

    private Order createRazorPayOrder(BigInteger amount) throws RazorpayException {
        JSONObject options = new JSONObject();
        options.put("amount", amount.multiply(new BigInteger("100")));
        options.put("currency", "INR");
        options.put("receipt", "txn_123456");
        options.put("payment_capture", 1);
        return client.orders.create(options);
    }

    public Optional<Payment> getPayment(String id) {
        return paymentDao.findById(id);
    }

    public Optional<Payment> updatePayment(String id, String status) {

        Payment updateInfo = paymentDao.findById(id).orElseThrow();

        updateInfo.setPaymentStatus(status);

        paymentDao.save(updateInfo);

        return Optional.ofNullable(updateInfo);
    }
    public void deletePayment(String id){
        paymentDao.deleteById(id);
    }
}