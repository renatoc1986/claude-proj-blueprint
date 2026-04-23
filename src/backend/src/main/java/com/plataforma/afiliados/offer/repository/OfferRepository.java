package com.plataforma.afiliados.offer.repository;

import com.plataforma.afiliados.offer.domain.Offer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OfferRepository extends JpaRepository<Offer, Long> {
}
