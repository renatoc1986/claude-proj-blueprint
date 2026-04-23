package com.plataforma.afiliados.user.repository;

import com.plataforma.afiliados.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByTelegramUserId(Long telegramUserId);
    List<User> findAllByActiveTrue();
}
