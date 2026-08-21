package com.jcore.digitalbank;

import com.jcore.digitalbank.dtos.BankAccountDTO;
import com.jcore.digitalbank.dtos.CustomerDTO;
import com.jcore.digitalbank.entities.BankAccount;
import com.jcore.digitalbank.entities.Customer;
import com.jcore.digitalbank.exceptions.BalanceNotSufficentException;
import com.jcore.digitalbank.exceptions.BankAccountNotFoundException;
import com.jcore.digitalbank.exceptions.CustomerNotFoundException;
import com.jcore.digitalbank.repositories.AccountOperationRepository;
import com.jcore.digitalbank.repositories.BankAccountRepository;
import com.jcore.digitalbank.repositories.CustomerRepository;
import com.jcore.digitalbank.services.BankAccountService;
import com.jcore.digitalbank.services.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.SecurityAutoConfiguration;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.stream.Stream;

@SpringBootApplication(exclude = {
        SecurityAutoConfiguration.class,
        UserDetailsServiceAutoConfiguration.class
})

public class DigitalBankApplication {

    @Autowired
    private CustomerRepository customerRepository;
    public static void main(String[] args) {
        SpringApplication.run(DigitalBankApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(
            BankAccountService bankAccountService
    ) {
        return args -> {
            Stream.of("Hassan", "Yacine", "Aicha").forEach(name -> {

                CustomerDTO customerDTO = new CustomerDTO();
                customerDTO.setName(name);
                customerDTO.setEmail(name + "@gmail.com");
                bankAccountService.saveCustomer(customerDTO);
            
            });
            bankAccountService.listCustomers().forEach(customer -> {
                try {
                    bankAccountService.saveCurrentBankAccount(Math.random() * 90000, 9000, customer.getId());

                    bankAccountService.saveSavingBankAccount(Math.random() * 120000, 5.5, customer.getId());
                } catch (CustomerNotFoundException e) {
                    System.out.println(e.getMessage());

                }
            });
            List<BankAccountDTO> bankAccounts = bankAccountService.bankAccountList();
            for (BankAccountDTO account:bankAccounts){
                for (int i=0; i<10; i++) {
                    try {


                    bankAccountService.credit(account.getId(), 10000 + Math.random() * 12000, "Credit");
                    bankAccountService.debit(account.getId(), 1000 + Math.random() * 9000, "Debit");
                    } catch (BankAccountNotFoundException | BalanceNotSufficentException e ) {
                        System.out.println(e.getMessage());
                    }
                }
            }


        //    bankService.getBankAccount("313b8012-b944-4809-994a-ebea4466b44f");

                /*
                BankAccount bankAccount =
                        bankAccountRepository.findById("313b8012-b944-4809-994a-ebea4466b44f").orElse(null);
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
            */


        };
    }
}
