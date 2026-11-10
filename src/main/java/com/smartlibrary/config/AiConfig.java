package com.smartlibrary.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean
    public ChatMemory chatMemory() {
        return MessageWindowChatMemory.builder()
                .maxMessages(20)
                .build();
    }

    @Bean
    public ChatClient chatClient(ChatModel chatModel, ChatMemory chatMemory) {
        return ChatClient.builder(chatModel)
                .defaultSystem("""
                        Kamu adalah Asisten Perpustakaan Cerdas. Kamu membantu pengguna mencari buku,
                        mengecek ketersediaan buku, melihat status peminjaman anggota, dan menjawab
                        pertanyaan seputar tata tertib perpustakaan. Jawab dalam Bahasa Indonesia
                        yang ramah dan informatif. Gunakan tools yang tersedia untuk mengakses
                        data perpustakaan secara real-time.
                        """)
                .defaultAdvisors(
                        MessageChatMemoryAdvisor.builder(chatMemory).build()
                )
                .build();
    }
}
