package com.smartlibrary.service;

import com.smartlibrary.entity.ChatMessage;
import com.smartlibrary.entity.ChatSession;
import com.smartlibrary.repository.ChatMessageRepository;
import com.smartlibrary.repository.ChatSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ChatHistoryService {

    private final ChatSessionRepository chatSessionRepository;
    private final ChatMessageRepository chatMessageRepository;

    public ChatSession getOrCreateSession(String sessionId) {
        return chatSessionRepository.findBySessionId(sessionId)
                .orElseGet(() -> {
                    ChatSession session = ChatSession.builder()
                            .sessionId(sessionId)
                            .createdAt(LocalDateTime.now())
                            .lastActiveAt(LocalDateTime.now())
                            .build();
                    return chatSessionRepository.save(session);
                });
    }

    public String createNewSessionId() {
        return UUID.randomUUID().toString();
    }

    public ChatMessage saveMessage(ChatSession session, ChatMessage.MessageRole role, String content) {
        session.setLastActiveAt(LocalDateTime.now());
        chatSessionRepository.save(session);

        ChatMessage message = ChatMessage.builder()
                .chatSession(session)
                .role(role)
                .content(content)
                .timestamp(LocalDateTime.now())
                .build();
        return chatMessageRepository.save(message);
    }

    public List<ChatMessage> getSessionMessages(Long sessionId) {
        return chatMessageRepository.findByChatSessionIdOrderByTimestampAsc(sessionId);
    }
}
