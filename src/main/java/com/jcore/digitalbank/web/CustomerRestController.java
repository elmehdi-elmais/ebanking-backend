package com.jcore.digitalbank.web;

import  org.springframework.web.bind.annotation.CrossOrigin;
import com.jcore.digitalbank.dtos.CustomerDTO;
import com.jcore.digitalbank.entities.BankAccount;
import com.jcore.digitalbank.entities.Customer;
import com.jcore.digitalbank.exceptions.CustomerNotFoundException;
import com.jcore.digitalbank.services.BankAccountService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
@Slf4j
@CrossOrigin("*")
public class CustomerRestController {
    private BankAccountService bankAccountService;

    @RequestMapping("/customers")
    public List<CustomerDTO> customers() {
        return bankAccountService.listCustomers();
    }

    @RequestMapping("/customers/search")
    public List<CustomerDTO> customers(@RequestParam(name = "keyword", defaultValue = "") String keyword) {

        return bankAccountService.searchCustomers("%"+keyword + "%");
    }
    @RequestMapping("/customers/{id}")
    public CustomerDTO getCustomer(@PathVariable(name ="id") Long customerId){
        try {
            return bankAccountService.getCustomer(customerId);
        } catch (CustomerNotFoundException e) {
            String message = e.getMessage();
            log.info(message);
            System.out.println(message);
        }
        return null;
    }

    @PostMapping("/customers")
    public CustomerDTO saveCustomer(@RequestBody CustomerDTO customerDTO) {
        return bankAccountService.saveCustomer(customerDTO);
    }



    @PutMapping("/customers/{customerId}")
    public CustomerDTO updateCustomer(@PathVariable Long customerId, @RequestBody CustomerDTO customerDTO ){

        customerDTO.setId(customerId);
        return bankAccountService.updateCustomer(customerDTO);

    }
    @DeleteMapping("/customers/{id}")
    public CustomerDTO deleteCustomer(@PathVariable  Long id) throws CustomerNotFoundException {
        return bankAccountService.deleteCustomer(id);
    }
}
