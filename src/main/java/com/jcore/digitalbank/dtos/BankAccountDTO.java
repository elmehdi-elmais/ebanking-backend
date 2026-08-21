package com.jcore.digitalbank.dtos;

import com.jcore.digitalbank.enums.AccountStatus;
import lombok.Data;

import java.util.Date;
@Data
public class BankAccountDTO {
    protected String id;
    protected double balance;
    protected Date date;
    protected Date createdAt;
    protected AccountStatus status;
    protected CustomerDTO customerDTO;
    private String type;
}
