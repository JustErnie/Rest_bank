package com.example.bankcards.service;

import java.math.BigDecimal;

public interface OperationsService {
    BigDecimal getBalance(long id) throws IllegalAccessException;

    void transfer(long id1, long id2, double amount);
}
