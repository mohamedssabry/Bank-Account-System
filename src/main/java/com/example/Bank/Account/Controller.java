package com.example.Bank.Account;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bank")
public class Controller {

    private BankAccount account = new BankAccount(0);

    @PostMapping("/deposit")
    public String deposit(@RequestParam double amount) {
        return account.deposit(amount);
    }

    @PostMapping("/withdrawal")
    public String withdrawal(@RequestParam double amount) {
        return account.withdrawal(amount);
    }

    @PostMapping("/freeze")
    public String freezeAccount(@RequestParam boolean state) {
        account.setFrozen(state);
        return state ? "تم تجميد الحساب" : "تم إلغاء تجميد الحساب";
    }

    @GetMapping("/frozen")
    public boolean isFrozen() {
        return account.isFrozen();
    }

    @GetMapping("/balance")
    public double getBalance() {
        return account.getBalance();
    }

    @GetMapping("/history")
    public String showHistory() {
        return account.getHistoryAsString();
    }

    // public String searchByTypeAsString(String type) {
    //     return account.searchByTypeAsString(type);
    // }
    public boolean isFrozenForConsole() {
        return account.isFrozen();
    }

    public String setFrozenForConsole(boolean frozen) {
        account.setFrozen(frozen);
        return frozen ? "تم تجميد الحساب" : "تم إلغاء تجميد الحساب";
    }
}










/*  
Deposit Test : http://localhost:8080/bank/deposit?amount=2000
WithDrawal Test : http://localhost:8080/bank/withdrawal?amount=500
Balance Test : http://localhost:8080/bank/balance
History Test : http://localhost:8080/bank/history
Freeze Test : http://localhost:8080/bank/freeze?state=false
Frozen Test : http://localhost:8080/bank/frozen


*/