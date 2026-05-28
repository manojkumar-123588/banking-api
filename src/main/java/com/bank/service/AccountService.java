package com.bank.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.entity.Account;
import com.bank.repository.AccountRepository;

@Service
public class AccountService {

    @Autowired
    private AccountRepository repository;

    // Create account
    public Account createAccount(Account account) {
        return repository.save(account);
    }

    // Get all accounts
    public List<Account> getAccounts() {
        return repository.findAll();
    }

    // Get account by id
    public Account getAccountById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Deposit money
    public Account deposit(Long id, Double amount) {

        Account account = repository.findById(id).orElse(null);

        if (account != null) {

            account.setBalance(
                    account.getBalance() + amount
            );

            return repository.save(account);
        }

        return null;
    }

    // Withdraw money
 // Withdraw money
    public Account withdraw(Long id, Double amount) {

        Account account = repository.findById(id).orElse(null);

        if(account != null) {

            if(account.getBalance() >= amount) {

                account.setBalance(
                        account.getBalance() - amount
                );

                return repository.save(account);
            }
        }

        return null;
    }

    // Transfer money
    public String transfer(Long fromId, Long toId, Double amount) {

        Account fromAccount =
                repository.findById(fromId).orElse(null);

        Account toAccount =
                repository.findById(toId).orElse(null);

        if (fromAccount == null || toAccount == null) {
            return "Account Not Found";
        }

        if (fromAccount.getBalance() < amount) {
            return "Insufficient Balance";
        }

        // subtract sender balance
        fromAccount.setBalance(
                fromAccount.getBalance() - amount
        );

        // add receiver balance
        toAccount.setBalance(
                toAccount.getBalance() + amount
        );

        repository.save(fromAccount);
        repository.save(toAccount);

        return "Transfer Successful";
    }
    public String deleteAccount(Long id) {

        Account account = repository.findById(id).orElse(null);

        if(account == null) {
            return "Account Not Found";
        }

        repository.delete(account);

        return "Account Deleted Successfully";
    }
}