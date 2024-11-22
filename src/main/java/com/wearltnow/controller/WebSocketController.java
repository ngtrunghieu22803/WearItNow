package com.wearltnow.controller;

import com.wearltnow.dto.request.MessageRequest;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class WebSocketController {

    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/send-message")
    public void sendMessageToAdmin(@RequestBody MessageRequest messageRequest) {
        String adminTopic = "/topic/admin";

        messagingTemplate.convertAndSend(adminTopic, messageRequest.getMessage());
    }
}