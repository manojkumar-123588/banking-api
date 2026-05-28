package com.bank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.bank.entity.Account;
import com.bank.service.AccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/accounts")
@Validated
public class AccountController {

    @Autowired
    private AccountService service;

    // Create account
    @PostMapping
    public Account createAccount(
            @Valid @RequestBody Account account) {

        return service.createAccount(account);
    }

    // Get all accounts
    @GetMapping
    public List<Account> getAccounts() {

        return service.getAccounts();
    }

    // Get account by id
    @GetMapping("/{id}")
    public Object getAccountById(
            @PathVariable("id") Long id) {

        Account account = service.getAccountById(id);

        if(account == null) {
            return "Account Not Found";
        }

        return account;
    }

    // Deposit
    @PutMapping("/deposit/{id}/{amount}")
    public Object deposit(
            @PathVariable("id") Long id,
            @PathVariable("amount") Double amount) {

        Account account = service.deposit(id, amount);

        if(account == null) {
            return "Account Not Found";
        }

        return account;
    }

    // Withdraw
    @PutMapping("/withdraw/{id}/{amount}")
    public Object withdraw(
            @PathVariable("id") Long id,
            @PathVariable("amount") Double amount) {

        Account account = service.withdraw(id, amount);

        if(account == null) {
            return "Insufficient Balance or Account Not Found";
        }

        return account;
    }

 // Transfer
    @PutMapping("/transfer/{fromId}/{toId}/{amount}")
    public String transfer(
            @PathVariable("fromId") Long fromId,
            @PathVariable("toId") Long toId,
            @PathVariable("amount") Double amount) {

        return service.transfer(fromId, toId, amount);
    }
 // Delete account
    @DeleteMapping("/{id}")
    public String deleteAccount(
            @PathVariable("id") Long id) {

        return service.deleteAccount(id);
    }
}