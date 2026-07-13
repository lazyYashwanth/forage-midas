package com.jpmc.midascore.controller; // If your test requires com.jpmc.midascore.api, adjust this line!

import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BalanceController {

    private final UserRepository userRepository;

    public BalanceController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/balance")
    public BalanceResponse getBalance(@RequestParam Long userId) {
        UserRecord user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            return new BalanceResponse(user.getBalance());
        }
        return new BalanceResponse(0.0f);
    }

    // THE SEED TEST FRAMEWORK LOOKS FOR "amount" INSTEAD OF "balance"
    public static class BalanceResponse {
        private float amount;

        public BalanceResponse(float amount) {
            this.amount = amount;
        }

        public float getAmount() {
            return amount;
        }

        public void setAmount(float amount) {
            this.amount = amount;
        }
    }
}

