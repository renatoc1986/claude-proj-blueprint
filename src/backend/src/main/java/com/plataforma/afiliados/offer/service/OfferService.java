package com.plataforma.afiliados.offer.service;

import com.plataforma.afiliados.common.exception.ResourceNotFoundException;
import com.plataforma.afiliados.offer.domain.Offer;
import com.plataforma.afiliados.offer.dto.CreateOfferRequest;
import com.plataforma.afiliados.offer.dto.OfferResponse;
import com.plataforma.afiliados.offer.repository.OfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OfferService {

    private final OfferRepository offerRepository;

    @Transactional
    public OfferResponse create(CreateOfferRequest request) {
        Offer offer = new Offer();
        offer.setTitle(request.title());
        offer.setDescription(request.description());
        offer.setAffiliateLink(request.affiliateLink());
        return OfferResponse.from(offerRepository.save(offer));
    }

    @Transactional(readOnly = true)
    public List<OfferResponse> listAll() {
        return offerRepository.findAll().stream()
                .map(OfferResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public Offer findById(Long id) {
        return offerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Offer not found: " + id));
    }
}
