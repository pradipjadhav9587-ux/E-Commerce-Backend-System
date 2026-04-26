package com.ecommerce.controller;

import com.ecommerce.entity.User;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.service.PaymentService;
import com.ecommerce.service.StripeService;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    private final PaymentService paymentService;
    private final UserRepository userRepository;
    private final StripeService stripeService;

    public PaymentController(PaymentService paymentService,
                             UserRepository userRepository,
                             StripeService stripeService) {
        this.paymentService = paymentService;
        this.userRepository = userRepository;
        this.stripeService = stripeService;
    }

    //STEP 1:CREATE STRIPE SESSION
    @PostMapping("/checkout")
    public String checkout(Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        double amount = paymentService.calculateTotal(user.getId());

        //pass userId
        return stripeService.createCheckoutSession(amount, user.getId());
    }

    //STEP 2:SUCCESS (NO AUTHENTICATION)
    @GetMapping("/success")
    public String paymentSuccess(@RequestParam Long userId) {

        //no Authentication used
        paymentService.pay(userId);

        return "Payment successful & order created";
    }

    //CANCEL
    @GetMapping("/cancel")
    public String cancel() {
        return "Payment cancelled";
    }
}