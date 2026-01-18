package com.example.bankcards.entity;

import com.example.bankcards.util.CardUtils;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;

@Schema(description = "Модель карты")
@Entity
@Table(name = "cards")
public class Card implements Serializable {

    @Schema(description = "Уникальный идентификатор карты", example = "123")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Schema(description = "Полный номер карты", example = "9005 6594 9173 6176")
    @Column(name = "card_number", nullable = false)
    private String fullNumber;

    @Schema(description = "Маскированный номер карты", example = "**** **** **** 6176")
    @Column(name = "masked_card_number", nullable = false)
    private String maskedNumber;

    @Schema(description = "Пользовател карты")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Schema(description = "Дата оканчания действия карты", example = "12/27")
    @Column(name = "expiry_date", nullable = false)
    private String expiryDate;

    @Schema(description = "Статус карты", example = "EXPIRED")
    @Enumerated(EnumType.STRING)
    @Column(name = "card_status", nullable = false)
    private CardStatus cardStatus;

    @Schema(description = "Баланс карты", example = "5000.00")
    @Column(name = "balance", nullable = false)
    private BigDecimal balance;

    public Card() {
    }

    public Card(String number, User user, String expiryDate, CardStatus cardStatus, BigDecimal balance) {
        this.fullNumber = number;
        this.maskedNumber = CardUtils.maskNumber(number);
        this.user = user;
        this.expiryDate = expiryDate;
        this.cardStatus = cardStatus;
        this.balance = balance;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFullNumber() {
        return fullNumber;
    }

    public void setFullNumber(String cardNumber) {
        this.fullNumber = cardNumber;
    }

    public String getMaskedNumber() {
        return maskedNumber;
    }

    public void setMaskedNumber(String maskedCardNumber) {
        this.maskedNumber = maskedCardNumber;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public CardStatus getCardStatus() {
        return cardStatus;
    }

    public void setCardStatus(CardStatus cardStatus) {
        this.cardStatus = cardStatus;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
