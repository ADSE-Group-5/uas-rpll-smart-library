package com.smartlibrary.ai;

import com.smartlibrary.entity.ChatMessage;
import com.smartlibrary.entity.ChatSession;
import com.smartlibrary.service.ChatHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatbotService {

    private final ChatClient chatClient;
    private final LibraryTools libraryTools;
    private final VectorStore vectorStore;
    private final ChatHistoryService chatHistoryService;

    public String chat(String sessionId, String userMessage) {
        ChatSession session = chatHistoryService.getOrCreateSession(sessionId);

        chatHistoryService.saveMessage(session, ChatMessage.MessageRole.USER, userMessage);

        QuestionAnswerAdvisor ragAdvisor = QuestionAnswerAdvisor.builder(vectorStore)
                .searchRequest(SearchRequest.builder()
                        .similarityThreshold(0.25)
                        .topK(4)
                        .build())
                .build();

        String response = chatClient.prompt()
                .user(userMessage)
                .tools(libraryTools)
                .advisors(ragAdvisor)
                .advisors(advisor -> advisor.param(ChatMemory.CONVERSATION_ID, sessionId))
                .call()
                .content();

        chatHistoryService.saveMessage(session, ChatMessage.MessageRole.ASSISTANT, response);

        return response;
    }
}
