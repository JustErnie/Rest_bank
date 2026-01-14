package com.example.bankcards.dto;

import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.User;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.Optional;

public class CardUpdateDto {
    @JsonProperty("id")
    private Long id;
    @JsonProperty("cardNumber")
    private String cardNumber;
    @JsonProperty("owner")
    private User user;
    @JsonProperty("expiryDate")
    private String expiryDate;
    @JsonProperty("cardStatus")
    private CardStatus cardStatus;
    @JsonProperty("balance")
    private BigDecimal balance;

    public CardUpdateDto() {
    }

    public Optional<Long> getId() {
        return Optional.ofNullable(id);
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Optional<String> getCardNumber() {
        return Optional.ofNullable(cardNumber);
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public Optional<User> getUser() {
        return Optional.ofNullable(user);
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Optional<String> getExpiryDate() {
        return Optional.ofNullable(expiryDate);
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public Optional<CardStatus> getCardStatus() {
        return Optional.ofNullable(cardStatus);
    }

    public void setCardStatus(CardStatus cardStatus) {
        this.cardStatus = cardStatus;
    }

    public Optional<BigDecimal> getBalance() {
        return Optional.ofNullable(balance);
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
