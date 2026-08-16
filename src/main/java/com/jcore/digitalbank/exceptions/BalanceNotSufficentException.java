package com.jcore.digitalbank.exceptions;

public class BalanceNotSufficentException extends Exception {
    public BalanceNotSufficentException(String balanceNotSufficient) {
        super(balanceNotSufficient);
    }
}
