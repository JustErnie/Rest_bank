package com.example.bankcards.controller;

import com.example.bankcards.dto.CardDto;
import com.example.bankcards.dto.CardUpdateDto;
import com.example.bankcards.util.CardMapper;
import com.example.bankcards.entity.Card;
import com.example.bankcards.service.CardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cards")
public class CardController {

    final CardService service;
    final CardMapper mapper;

    public CardController(CardService service, CardMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    public CardDto createCard(@RequestBody CardDto cardDto) {
        Card card = mapper.toEntity(cardDto);
        return mapper.toDto(service.createCard(card));
    }

    @GetMapping()
    public List<CardDto> getAllCards() {
        return service.getAllCards().stream().map(mapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public CardDto getCard(@PathVariable("id") long id){
        return mapper.toDto(service.getCard(id));
    }

    @PutMapping("/{id}")
    public CardDto updateCard(
            @PathVariable("id") long id,
            @RequestBody CardUpdateDto updateDto){
        return mapper.toDto(service.updateCard(id, updateDto));
    }

    @DeleteMapping("/{id}")
    public void deleteCard(@PathVariable("id") long id) {
        service.deleteCard(id);
    }
}
