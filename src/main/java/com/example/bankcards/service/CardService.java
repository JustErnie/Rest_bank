package com.example.bankcards.service;

import com.example.bankcards.dto.CardUpdateDto;
import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.User;

import java.math.BigDecimal;
import java.util.List;


public interface CardService {
    Card createCard(String number, User user, String expiryDate, CardStatus status, BigDecimal balance);

    Card createCard(Card card);

    Card getCard(long id);

    List<Card> getAllCards();

    List<Card> getAllCardsByUserId(long id);

    List<Card> getAllMyCards();

    String getCardNumber(long id);

    Card updateCard(long id, CardUpdateDto card);

    void deleteCard(long id);

    Card blockCard(long id);

    Card activateCard(long id);


    void requestBlockCard();

    double getBalance(long id);

    void transfer(long id1, long id2);

}
