package com.example.bankcards.controller;

import com.example.bankcards.dto.CardDto;
import com.example.bankcards.dto.CardUpdateDto;
import com.example.bankcards.util.CardMapper;
import com.example.bankcards.entity.Card;
import com.example.bankcards.service.CardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cards")
@Tag(name = "Card Controller", description = "Операции с картами")
public class CardController {

    public static final int DEFAULT_PAGE_SIZE = 5;
    private static final String DEFAULT_PAGE_SORT = "id";
    private final CardService service;
    private final CardMapper mapper;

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
    public Page<CardDto> getAllCards(
            @PageableDefault(size = DEFAULT_PAGE_SIZE, sort = DEFAULT_PAGE_SORT) Pageable pageable) {
        return service.getAllCards(pageable).map(mapper::toDto);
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
    public Page<CardDto> getAllMyCards(
            @PageableDefault(size = DEFAULT_PAGE_SIZE, sort = DEFAULT_PAGE_SORT) Pageable pageable){
        return service.getAllMyCards(pageable).map(mapper::toDto);
    }

    @GetMapping(params = "id")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Получить список карт принадлежащих одному пользователю по его ID")
    public Page<CardDto> getAllCardsByUserId(
            @RequestParam(name = "id") long id,
            @PageableDefault(size = DEFAULT_PAGE_SIZE, sort = DEFAULT_PAGE_SORT) Pageable pageable){
        return service.getAllCardsByUserId(id, pageable).map(mapper::toDto);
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
