package com.plataforma.afiliados.messaging.controller;

import com.plataforma.afiliados.messaging.dto.MessageLogResponse;
import com.plataforma.afiliados.messaging.dto.SendMessageRequest;
import com.plataforma.afiliados.messaging.service.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/messages")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService messageService;

    @PostMapping("/send")
    public List<MessageLogResponse> send(@RequestBody @Valid SendMessageRequest request) {
        return messageService.sendToAll(request.offerId());
    }
}
