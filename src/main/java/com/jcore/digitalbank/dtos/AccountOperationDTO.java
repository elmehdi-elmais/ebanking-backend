package com.jcore.digitalbank.dtos;

import com.jcore.digitalbank.entities.BankAccount;
import com.jcore.digitalbank.enums.OperationType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.util.Date;

@Data
public class AccountOperationDTO {

    private Long id;
    private Date operationDate;
    private Double amount;
    private OperationType type;
    private String description;
}
