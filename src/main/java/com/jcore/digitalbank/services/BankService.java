package com.jcore.digitalbank.services;

import com.jcore.digitalbank.entities.BankAccount;
import com.jcore.digitalbank.entities.CurrentAccount;
import com.jcore.digitalbank.entities.SavingAccount;
import com.jcore.digitalbank.repositories.BankAccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class BankService {

    private BankAccountRepository bankAccountRepository;

    public BankService(BankAccountRepository bankAccountRepository) {
        this.bankAccountRepository  = bankAccountRepository;
    }
    @Transactional
    public BankAccount getBankAccount(String accountNumber) {
        BankAccount bankAccount =  this.bankAccountRepository.findById(accountNumber).orElse(null);
        System.out.println("**********************************");
        System.out.println(bankAccount.getBalance());
        System.out.println(bankAccount.getStatus());
        System.out.println(bankAccount.getCustomer().getName());
        System.out.println(bankAccount.getClass().getSimpleName());
        if(bankAccount instanceof CurrentAccount) {
            System.out.println("Overdraft: " + ((CurrentAccount) bankAccount).getOverDraft());
        } else if (bankAccount instanceof SavingAccount) {
            System.out.println("Interest Rate: " + ((SavingAccount) bankAccount).getInterestRate());

        }
        System.out.println("**********************************");
        bankAccount.getAccountOperations().forEach(accountOperation -> {
            System.out.println(accountOperation.getAmount());
            System.out.println(accountOperation.getOperationDate());
            System.out.println(accountOperation.getType());
        });
        return bankAccount;
    }
}
