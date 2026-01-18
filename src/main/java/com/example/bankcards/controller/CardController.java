package com.example.bankcards.controller;

import com.example.bankcards.dto.CardDto;
import com.example.bankcards.dto.CardUpdateDto;
import com.example.bankcards.util.CardMapper;
import com.example.bankcards.entity.Card;
import com.example.bankcards.service.CardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cards")
@Tag(name = "Card Controller", description = "Операции с картами")
public class CardController {

    final CardService service;
    final CardMapper mapper;

    public CardController(CardService service, CardMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Создаёт новую карту")
    public CardDto createCard(@RequestBody CardDto cardDto) {
        Card card = mapper.toEntity(cardDto);
        return mapper.toDto(service.createCard(card));
    }

    @GetMapping("/all")
    @Operation(summary = "Получить список всех карт")
    @PreAuthorize("hasRole('ADMIN')")
    public List<CardDto> getAllCards() {
        return service.getAllCards().stream().map(mapper::toDto).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить карту по ID")
    @PreAuthorize("hasRole('ADMIN')")
    public CardDto getCard(@PathVariable("id") long id){
        return mapper.toDto(service.getCard(id));
    }

    @GetMapping
    @Operation(summary = "Получить список карт принадлежащих авторизованному пользователю",
            description = "Доступно для обычных пользователей (USER)")
    public List<CardDto> getAllMyCards(){
        return service.getAllMyCards().stream().map(mapper::toDto).toList();
    }

    @GetMapping(params = "id")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Получить список карт принадлежащих одному пользователю по его ID")
    public List<CardDto> getAllCardsByUserId(
            @RequestParam(name = "id") long id){
        return service.getAllCardsByUserId(id).stream().map(mapper::toDto).toList();
    }

    @GetMapping("/{id}/pan")
    @Operation(summary = "Получить немаскированный, нешифровванный номер карты её ID")
    @PreAuthorize("hasRole('ADMIN')")
    public String getFullCardNumberById(@PathVariable("id") long id) {
        return service.getCardNumber(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Обновить данные карты")
    public CardDto updateCard(
            @PathVariable("id") long id,
            @RequestBody CardUpdateDto updateDto){
        return mapper.toDto(service.updateCard(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Удалить карту")
    public void deleteCard(@PathVariable("id") long id) {
        service.deleteCard(id);
    }

    public void blockMyCard(long id){
        //TODO
    }
}
