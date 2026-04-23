package com.plataforma.afiliados.telegram.bot;

import com.plataforma.afiliados.telegram.config.TelegramBotProperties;
import com.plataforma.afiliados.telegram.service.TelegramSenderService;
import com.plataforma.afiliados.user.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;

@Slf4j
@Component
@ConditionalOnProperty(name = "telegram.bot.enabled", havingValue = "true", matchIfMissing = true)
public class AfiliadosBot extends TelegramLongPollingBot {

    private final TelegramBotProperties botProperties;
    private final UserService userService;
    private final TelegramSenderService senderService;

    public AfiliadosBot(
            TelegramBotProperties botProperties,
            UserService userService,
            @Lazy TelegramSenderService senderService
    ) {
        super(botProperties.getToken());
        this.botProperties = botProperties;
        this.userService = userService;
        this.senderService = senderService;
    }

    @Override
    public String getBotUsername() {
        return botProperties.getUsername();
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            return;
        }

        Message message = update.getMessage();
        Long telegramUserId = message.getFrom().getId();
        Long telegramChatId = message.getChatId();
        String text = message.getText();

        if ("/start".equals(text)) {
            handleStart(telegramUserId, telegramChatId);
        } else if ("/stop".equals(text)) {
            handleStop(telegramUserId, telegramChatId);
        }
    }

    private void handleStart(Long telegramUserId, Long telegramChatId) {
        userService.registerFromTelegram(telegramUserId, telegramChatId);
        senderService.sendText(telegramChatId,
                "Bem-vindo! Voce sera notificado sobre ofertas selecionadas.\n\n" +
                "Para parar de receber mensagens, envie /stop a qualquer momento.");
        log.info("User {} registered via /start (chatId={})", telegramUserId, telegramChatId);
    }

    private void handleStop(Long telegramUserId, Long telegramChatId) {
        userService.deactivateByTelegramUserId(telegramUserId);
        senderService.sendText(telegramChatId,
                "Voce foi removido da lista. Nao recebera mais ofertas.\n\n" +
                "Para se inscrever novamente, envie /start.");
        log.info("User {} deactivated via /stop", telegramUserId);
    }
}
