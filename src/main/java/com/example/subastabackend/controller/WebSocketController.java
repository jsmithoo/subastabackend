package com.example.subastabackend.controller;

import com.example.subastabackend.service.params.PujaCreationParams;
import lombok.AllArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@AllArgsConstructor
public class WebSocketController {

    private final SimpMessagingTemplate simpMessagingTemplate;

    @MessageMapping("/puja")
    @SendTo("/topic/messages")
    public PujaCreationParams send(PujaCreationParams pujaCreationParams) {
        simpMessagingTemplate.convertAndSend("/topic/messages", pujaCreationParams);
        return pujaCreationParams;
    }


}