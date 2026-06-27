package com.example.chat.controller;

import com.example.chat.entity.Message;
import com.example.chat.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.time.LocalDateTime;

@Controller
@CrossOrigin
public class ChatController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private MessageRepository messageRepository;

    @MessageMapping("/chat.sendMessage")
    public void sendMessage(@Payload Message chatMessage) {
        chatMessage.setTime(LocalDateTime.now());
        chatMessage.setStatus("DELIVERED");
        
        // Save to database
        Message savedMessage = messageRepository.save(chatMessage);
        
        // Send to the specific user's queue
        messagingTemplate.convertAndSendToUser(
                String.valueOf(chatMessage.getReceiverId()), 
                "/queue/messages", 
                savedMessage
        );
    }
}
