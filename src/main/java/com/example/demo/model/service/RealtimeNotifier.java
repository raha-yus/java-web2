package com.example.demo.model.service;
import com.example.demo.model.dto.Notification;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

import com.example.demo.model.dto.SeatMessage;

@Component // [12주차] 단계 3 : 커밋 뒤에 실시간 메시지 전송
public class RealtimeNotifier {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @TransactionalEventListener
    public void sendSeats(SeatMessage message) {
        messagingTemplate.convertAndSend("/topic/seats", message);
    }

    @TransactionalEventListener // 단계 4 : 개인 알림도 커밋 뒤에
    public void sendNotification(Notification notification) {
        messagingTemplate.convertAndSendToUser(
                notification.to(),
                "/queue/notifications",
                notification
        );
    }
}