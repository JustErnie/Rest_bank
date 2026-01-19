package com.example.bankcards.service;

import com.example.bankcards.entity.Card;
import com.example.bankcards.exception.NotEnoughMoneyException;
import com.example.bankcards.exception.ResourceNotFoundException;
import com.example.bankcards.repository.CardRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OperationsServiceImpl implements OperationsService {
    CardRepository repository;

    public OperationsServiceImpl(CardRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal getBalance(long id) throws IllegalAccessException {
        String name = SecurityContextHolder.getContext().getAuthentication().getName();
        Card card = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Card not found"));
        if (!card.getUser().getUsername().equals(name)) {
            throw new IllegalAccessException("You dont have access to this card");
        }
        return card.getBalance();
    }

    @Override
    @Transactional
    public void transfer(long idFrom, long idTo, double amount) {
        String name = SecurityContextHolder.getContext().getAuthentication().getName();
        List<Card> cards = repository.findByUsername(name, Pageable.unpaged()).getContent();

        Card cardFrom = null;
        Card cardTo = null;
        for (Card card : cards) {
            if (card.getId() == idFrom) cardFrom = card;
            if (card.getId() == idTo) cardTo = card;
        }
        if (cardFrom == null || cardTo == null) throw new IllegalArgumentException("Wrong card ID");
        if (cardFrom.getBalance().doubleValue() < amount) throw new NotEnoughMoneyException("Not enough money");

        cardFrom.setBalance(BigDecimal.valueOf(cardFrom.getBalance().doubleValue() - amount));
        cardTo.setBalance(BigDecimal.valueOf(cardTo.getBalance().doubleValue() + amount));
    }
}