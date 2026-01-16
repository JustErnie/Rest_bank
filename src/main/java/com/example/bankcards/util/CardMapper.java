package com.example.bankcards.util;

import com.example.bankcards.dto.CardDto;
import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.User;
import org.springframework.stereotype.Component;

@Component
public class CardMapper {
    public CardDto toDto(Card card){
        return new CardDto(
                card.getId(),
                card.getMaskedNumber(),
                card.getUser().getId(),
                card.getExpiryDate(),
                card.getCardStatus(),
                card.getBalance()
        );
    }

    public Card toEntity(CardDto cardDto){
        return new Card(
                cardDto.getCardNumber(),
                new User(cardDto.getUser()),
                cardDto.getExpiryDate(),
                cardDto.getCardStatus(),
                cardDto.getBalance()
        );
    }
}
