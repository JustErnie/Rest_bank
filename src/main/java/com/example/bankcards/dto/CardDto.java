package com.example.bankcards.dto;

import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.User;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public class CardDto {
    @JsonProperty("id")
    private final Long id;
    @JsonProperty("cardNumber")
    private final String cardNumber;
    @JsonProperty("owner")
    private final long user;
    @JsonProperty("expiryDate")
    private final String expiryDate;
    @JsonProperty("cardStatus")
    private final CardStatus cardStatus;
    @JsonProperty("balance")
    private final BigDecimal balance;

    @JsonCreator
    public CardDto(@JsonProperty("id") Long id,
                   @JsonProperty("cardNumber") String CardNumber,
                   @JsonProperty("owner") long user,
                   @JsonProperty("expiryDate") String expiryDate,
                   @JsonProperty("cardStatus") CardStatus cardStatus,
                   @JsonProperty("balance") BigDecimal balance) {
        this.id = id;
        this.cardNumber = CardNumber;
        this.user = user;
        this.expiryDate = expiryDate;
        this.cardStatus = cardStatus;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public long getUser() {
        return user;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public CardStatus getCardStatus() {
        return cardStatus;
    }

    public BigDecimal getBalance() {
        return balance;
    }
}
