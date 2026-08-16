package com.jcore.digitalbank.web;

import com.jcore.digitalbank.entities.BankAccount;
import com.jcore.digitalbank.entities.Customer;
import com.jcore.digitalbank.services.BankAccountService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class CustomerRestController {
    private BankAccountService bankAccountService;

    @RequestMapping("/customers")
    public List<BankAccount> customers() {
        return bankAccountService.bankAccountList();
    }
}
