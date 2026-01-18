package com.example.bankcards.dto;

import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.User;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "DTO представвляющий карту")
public class CardDto {

    @Schema(description = "ID карты")
    @JsonProperty("id")
    private final Long id;

    @Schema(description = "Номер карты")
    @JsonProperty("cardNumber")
    private final String cardNumber;

    @Schema(description = "Пользовватель")
    @JsonProperty("owner")
    private final long user;

    @Schema(description = "Дата окончания действия карты")
    @JsonProperty("expiryDate")
    private final String expiryDate;

    @Schema(description = "Статус карты")
    @JsonProperty("cardStatus")
    private final CardStatus cardStatus;

    @Schema(description = "Баланс карты")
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
