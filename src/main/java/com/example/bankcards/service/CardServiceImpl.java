package com.example.bankcards.service;


import com.example.bankcards.dto.CardUpdateDto;
import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.User;
import com.example.bankcards.exception.ResourceNotFoundException;
import com.example.bankcards.repository.CardRepository;
import com.example.bankcards.util.AesEncryptionService;
import com.example.bankcards.util.CardUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class CardServiceImpl implements CardService{

    private final CardRepository repository;
    private final AesEncryptionService encryptionService;

    public CardServiceImpl(CardRepository repository, AesEncryptionService encryptionService) {
        this.repository = repository;
        this.encryptionService = encryptionService;
    }

    @Override
    @Transactional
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
    @Transactional
    public Card createCard(Card card) {
        Card cardToSave = new Card();

        cardToSave.setFullNumber(CardUtils.convertEncryptionResultToString(encryptionService.encrypt(CardUtils.validate(card.getFullNumber()))));
        cardToSave.setMaskedNumber(CardUtils.maskNumber(card.getFullNumber()));
        cardToSave.setUser(card.getUser());
        cardToSave.setExpiryDate(card.getExpiryDate());
        cardToSave.setCardStatus(card.getCardStatus());
        cardToSave.setBalance(card.getBalance());

        repository.save(cardToSave);
        return cardToSave;
    }

    @Override
    @Transactional(readOnly = true)
    public Card getCard(long id) {
        Optional<Card> optionalCard = repository.findById(id);
        return optionalCard.orElseThrow(() -> new ResourceNotFoundException("Card not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Card> getAllCards(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Card> getAllCardsByUserId(long id, Pageable pageable){
        return repository.findAllByUser(new User(id), pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Card> getAllMyCards(Pageable pageable){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String name = authentication.getName();
        return repository.findByUsername(name, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public String getCardNumber(long id) {
        Optional<Card> card = repository.findById(id);
        card.orElseThrow(() -> new ResourceNotFoundException("Card not found"));
        String number = card.get().getFullNumber();
        return encryptionService.decrypt(CardUtils.convertStringToEncryptionResult(number));
    }

    @Override
    @Transactional
    public Card updateCard(long id, CardUpdateDto cardDto) {
        Card card = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Card not found"));
        cardDto.getCardNumber().ifPresent(cardNumber -> {
            card.setFullNumber(CardUtils.convertEncryptionResultToString(encryptionService.encrypt(CardUtils.validate(cardNumber))));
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
    @Transactional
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
    @Transactional
    public void blockMyCard() {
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
