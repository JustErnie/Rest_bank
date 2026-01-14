package com.example.bankcards.service;


import com.example.bankcards.dto.CardUpdateDto;
import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.User;
import com.example.bankcards.exception.ResourceNotFoundException;
import com.example.bankcards.repository.CardRepository;
import com.example.bankcards.util.CardUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class InMemoryCardService implements CardService{

    final CardRepository repository;

    public InMemoryCardService(CardRepository repository) {
        this.repository = repository;
    }

    @Override
    public Card createCard(String fullNumber, User owner, String expiryDate, CardStatus status, BigDecimal balance) {
        Card card = new Card(
                fullNumber,
                owner,
                expiryDate,
                status,
                balance);
        repository.save(card);
        return card;
    }

    @Override
    public Card createCard(Card card) {
        Card cardToSave = new Card(
                card.getFullNumber(),
                card.getUser(),
                card.getExpiryDate(),
                card.getCardStatus(),
                card.getBalance());
        repository.save(cardToSave);
        return cardToSave;
    }

    @Override
    public Card getCard(long id) {
        Optional<Card> optionalCard = repository.findById(id);
        return optionalCard.orElseThrow(() -> new ResourceNotFoundException("Card not found"));
    }

    @Override
    public List<Card> getAllCards() {
        return repository.findAll();
    }

    @Override
    @Transactional
    public Card updateCard(long id, CardUpdateDto cardDto) {
        Card card = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Card not found"));
        cardDto.getCardNumber().ifPresent(cardNumber -> {
            card.setFullNumber(cardNumber);
            card.setMaskedNumber(CardUtils.maskNumber(cardNumber));
        });
        cardDto.getUser().ifPresent(card::setUser);
        cardDto.getExpiryDate().ifPresent(card::setExpiryDate);
        cardDto.getCardStatus().ifPresent(card::setCardStatus);
        cardDto.getBalance().ifPresent(card::setBalance);
        repository.save(card);
        return card;
    }

    @Override
    public void deleteCard(long id) {
        repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Car not found"));
        repository.deleteById(id);
    }

    @Override
    @Transactional
    public Card blockCard(long id) {
        Optional<Card> optionalCard = repository.findById(id);
        optionalCard.orElseThrow(() -> new ResourceNotFoundException("Card not found"));
        Card card = optionalCard.get();
        card.setCardStatus(CardStatus.BLOCKED);
        return card;
    }

    @Override
    @Transactional
    public Card activateCard(long id) {
        Optional<Card> optionalCard = repository.findById(id);
        optionalCard.orElseThrow(() -> new ResourceNotFoundException("Card not found"));
        Card card = optionalCard.get();
        card.setCardStatus(CardStatus.ACTIVE);
        return card;
    }

    @Override
    public void requestBlockCard() {
        //TODO
    }

    @Override
    public double getBalance(long id) {
        Optional<Card> optionalCard = repository.findById(id);
        optionalCard.orElseThrow(() -> new ResourceNotFoundException("Card not found"));
        return optionalCard.get().getBalance().doubleValue();
    }

    @Override
    @Transactional
    public void transfer(long id1, long id2) {
        //TODO
    }
}
