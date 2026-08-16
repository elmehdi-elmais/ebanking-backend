package com.jcore.digitalbank;

import com.jcore.digitalbank.repositories.AccountOperationRepository;
import com.jcore.digitalbank.repositories.BankAccountRepository;
import com.jcore.digitalbank.repositories.CustomerRepository;
import com.jcore.digitalbank.services.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.SecurityAutoConfiguration;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;
import org.springframework.context.annotation.Bean;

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
            CustomerRepository customerRepository,
            BankAccountRepository bankAccountRepository,
            AccountOperationRepository accountOperationRepository,
            BankService bankService
    ) {
        return args -> {
/*
            Stream.of("Hassan", "Yacine", "Aicha").forEach( name -> {
                Customer customer = new Customer();
                customer.setName(name);
                customer.setEmail(name + "@gmail.com");
                customerRepository.save(customer);
            });
            customerRepository.findAll().forEach(customer -> {
                CurrentAccount currentAccount = new CurrentAccount();
                currentAccount.setCustomer(customer);
                currentAccount.setBalance(Math.random() * 100);
                currentAccount.setStatus(AccountStatus.CREATED);
                currentAccount.setOverDraft(9000D);
                currentAccount.setCreatedAt(new Date());
                currentAccount.setId(UUID.randomUUID().toString());
                bankAccountRepository.save(currentAccount);


                SavingAccount savingAccount = new SavingAccount();
                savingAccount.setCustomer(customer);
                savingAccount.setBalance(Math.random() * 100);
                savingAccount.setStatus(AccountStatus.CREATED);
                savingAccount.setInterestRate(5.5);
                savingAccount.setCreatedAt(new Date());
                savingAccount.setId(UUID.randomUUID().toString());
                bankAccountRepository.save(savingAccount);


                bankAccountRepository.findAll().forEach(bankAccount -> {
                    for (int i = 0 ; i < 10 ; i++ ){
                        AccountOperation accountOperation = new AccountOperation();
                        accountOperation.setOperationDate(new Date());
                        accountOperation.setAmount(Math.random() * 1000);
                        accountOperation.setBankAccount(bankAccount);
                        accountOperation.setType(Math.random() > 0.5 ? OperationType.DEBIT : OperationType.CREDIT);
                        accountOperationRepository.save(accountOperation);
                    }
                });

                });
*/
            bankService.getBankAccount("313b8012-b944-4809-994a-ebea4466b44f");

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
