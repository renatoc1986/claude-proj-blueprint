package com.plataforma.afiliados.messaging.repository;

import com.plataforma.afiliados.messaging.domain.MessageLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageLogRepository extends JpaRepository<MessageLog, Long> {
}
