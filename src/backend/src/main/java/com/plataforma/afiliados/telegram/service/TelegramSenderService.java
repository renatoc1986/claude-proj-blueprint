package com.plataforma.afiliados.telegram.service;

import com.plataforma.afiliados.offer.domain.Offer;
import com.plataforma.afiliados.telegram.config.TelegramBotProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.bots.AbsSender;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Slf4j
@Service
@RequiredArgsConstructor
@ConditionalOnProperty(name = "telegram.bot.enabled", havingValue = "true", matchIfMissing = true)
public class TelegramSenderService {

    private final AbsSender bot;
    private final TelegramBotProperties botProperties;

    public boolean sendOffer(Long telegramChatId, Offer offer) {
        String text = formatOffer(offer);
        SendMessage message = SendMessage.builder()
                .chatId(telegramChatId.toString())
                .text(text)
                .parseMode("HTML")
                .build();
        try {
            bot.execute(message);
            return true;
        } catch (TelegramApiException e) {
            log.error("Failed to send offer {} to chatId {}: {}", offer.getId(), telegramChatId, e.getMessage());
            return false;
        }
    }

    public void sendText(Long telegramChatId, String text) {
        SendMessage message = SendMessage.builder()
                .chatId(telegramChatId.toString())
                .text(text)
                .build();
        try {
            bot.execute(message);
        } catch (TelegramApiException e) {
            log.error("Failed to send message to chatId {}: {}", telegramChatId, e.getMessage());
        }
    }

    private String formatOffer(Offer offer) {
        StringBuilder sb = new StringBuilder();
        sb.append("<b>").append(offer.getTitle()).append("</b>\n\n");
        if (offer.getDescription() != null && !offer.getDescription().isBlank()) {
            sb.append(offer.getDescription()).append("\n\n");
        }
        sb.append("<a href=\"").append(offer.getAffiliateLink()).append("\">Ver oferta</a>\n\n");
        sb.append("<i>Conteudo promocional — link de afiliado.</i>");
        return sb.toString();
    }
}
