package com.example.bankcards.dto;

import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.User;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.Optional;

@Schema(description = "Запрос на обновление данных карты")
public class CardUpdateDto {

    @Schema(description = "ID карты")
    @JsonProperty("id")
    private Long id;

    @Schema(description = "Номер карты")
    @JsonProperty("cardNumber")
    private String cardNumber;

    @Schema(description = "Пользователь")
    @JsonProperty("owner")
    private User user;

    @Schema(description = "Дата оканчания действия карты")
    @JsonProperty("expiryDate")
    private String expiryDate;

    @Schema(description = "Статус карты")
    @JsonProperty("cardStatus")
    private CardStatus cardStatus;

    @Schema(description = "Баланс карты")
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
