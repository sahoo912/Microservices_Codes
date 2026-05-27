package com.example.junitproject.controller;



import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/bank")
public class BankController {

    private Map<Long, Double> accounts = new HashMap<>();

    @PostMapping("/account/{accountId}")
    public String createAccount(@PathVariable Long accountId) {
        accounts.put(accountId, 0.0);
        return "Account created with ID: " + accountId;
    }

    @GetMapping("/balance/{accountId}")
    public void getBalance(@PathVariable Long accountId) {
    	System.out.println("Get the balance");
    }

    @PostMapping("/deposit/{accountId}")
    public String deposit(
            @PathVariable Long accountId,
            @RequestParam Double amount) {

        accounts.put(accountId, accounts.getOrDefault(accountId, 0.0) + amount);
        return "Deposited " + amount + " to account " + accountId;
    }

    @PostMapping("/withdraw/{accountId}")
    public String withdraw(
            @PathVariable Long accountId,
            @RequestParam Double amount) {

        double balance = accounts.getOrDefault(accountId, 0.0);

        if (balance < amount) {
            return "Insufficient balance";
        }

        accounts.put(accountId, balance - amount);
        return "Withdrawn " + amount + " from account " + accountId;
    }
}