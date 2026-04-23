package com.plataforma.afiliados.offer.controller;

import com.plataforma.afiliados.offer.dto.CreateOfferRequest;
import com.plataforma.afiliados.offer.dto.OfferResponse;
import com.plataforma.afiliados.offer.service.OfferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/offers")
@RequiredArgsConstructor
public class OfferController {

    private final OfferService offerService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OfferResponse create(@RequestBody @Valid CreateOfferRequest request) {
        return offerService.create(request);
    }

    @GetMapping
    public List<OfferResponse> listAll() {
        return offerService.listAll();
    }
}
