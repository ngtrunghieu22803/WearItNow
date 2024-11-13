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

    // Client gửi tin nhắn tới endpoint "/app/send-message"
    @MessageMapping("/send-message")
    public void sendMessageToAdmin(@RequestBody MessageRequest messageRequest) {
        String adminTopic = "/topic/admin"; // Admin sẽ subscribe vào topic này

        // Xử lý tin nhắn (ví dụ: lưu vào database, xác thực, v.v.)
        // Sau đó gửi tin nhắn tới admin qua WebSocket
        messagingTemplate.convertAndSend(adminTopic, messageRequest.getMessage());
    }
}