package com.plataforma.afiliados.messaging.service;

import com.plataforma.afiliados.messaging.domain.MessageLog;
import com.plataforma.afiliados.messaging.dto.MessageLogResponse;
import com.plataforma.afiliados.messaging.repository.MessageLogRepository;
import com.plataforma.afiliados.offer.domain.Offer;
import com.plataforma.afiliados.offer.service.OfferService;
import com.plataforma.afiliados.telegram.service.TelegramSenderService;
import com.plataforma.afiliados.user.domain.User;
import com.plataforma.afiliados.user.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MessageService {

    private final MessageLogRepository messageLogRepository;
    private final OfferService offerService;
    private final UserService userService;

    @Autowired(required = false)
    private TelegramSenderService telegramSenderService;

    @Transactional
    public List<MessageLogResponse> sendToAll(Long offerId) {
        Offer offer = offerService.findById(offerId);
        List<User> activeUsers = userService.findAllActive();

        log.info("Sending offer {} to {} active users", offerId, activeUsers.size());

        return activeUsers.stream()
                .map(user -> recordLog(user, offer))
                .toList();
    }

    private MessageLogResponse recordLog(User user, Offer offer) {
        boolean sent = telegramSenderService != null
                && telegramSenderService.sendOffer(user.getTelegramChatId(), offer);

        MessageLog messageLog = new MessageLog();
        messageLog.setUser(user);
        messageLog.setOffer(offer);
        messageLog.setSentAt(Instant.now());
        messageLog.setStatus(sent ? MessageLog.MessageStatus.SENT : MessageLog.MessageStatus.FAILED);
        return MessageLogResponse.from(messageLogRepository.save(messageLog));
    }
}
