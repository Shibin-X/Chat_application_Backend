package com.example.chat.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "messages")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long senderId;
    private Long receiverId;
    
    @Column(columnDefinition = "TEXT")
    private String text;
    
    private String messageType; // TEXT, IMAGE, AUDIO
    private String fileUrl;
    
    private String status; // SENT, DELIVERED, READ
    
    private LocalDateTime time;
}
