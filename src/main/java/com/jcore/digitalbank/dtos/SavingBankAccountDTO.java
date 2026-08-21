package com.jcore.digitalbank.dtos;


import com.jcore.digitalbank.enums.AccountStatus;
import lombok.Data;

import java.util.Date;

@Data
public class SavingBankAccountDTO extends BankAccountDTO{
    private double interestRate;
}
