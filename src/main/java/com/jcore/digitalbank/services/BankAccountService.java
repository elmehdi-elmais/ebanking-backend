package com.jcore.digitalbank.services;

import com.jcore.digitalbank.entities.BankAccount;
import com.jcore.digitalbank.entities.CurrentAccount;
import com.jcore.digitalbank.entities.Customer;
import com.jcore.digitalbank.entities.SavingAccount;
import com.jcore.digitalbank.exceptions.BankAccountNotFoundException;
import com.jcore.digitalbank.exceptions.CustomerNotFoundException;

public interface BankAccountService {
    Customer saveCustomer(Customer customer);
    CurrentAccount saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId) throws CustomerNotFoundException;
    SavingAccount saveSavingBankAccount(double initialBalance, double interestRate, Long customerId) throws CustomerNotFoundException;
    List<Customer> listCustomers();
    BankAccount getBankAccount(String accountId) throws BankAccountNotFoundException;
    void debit(String accountId, double amount, String description) throws BankAccountNotFoundException;
    void credit(String accountId, double amount, String description) throws BankAccountNotFoundException;
    void transfer(String accountIdSource, String accountIdDestination, double amount) throws BankAccountNotFoundException;

}
