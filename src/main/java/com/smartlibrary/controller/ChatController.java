package com.smartlibrary.controller;

import com.smartlibrary.ai.ChatbotService;
import com.smartlibrary.service.ChatHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final ChatbotService chatbotService;
    private final ChatHistoryService chatHistoryService;

    @GetMapping("/")
    public String home() {
        return "redirect:/chat";
    }

    @GetMapping("/chat")
    public String chatPage(Model model) {
        String sessionId = chatHistoryService.createNewSessionId();
        model.addAttribute("sessionId", sessionId);
        return "chat";
    }

    @PostMapping("/api/chat")
    @ResponseBody
    public Map<String, String> chat(@RequestBody Map<String, String> request) {
        String sessionId = request.get("sessionId");
        String message = request.get("message");

        String response = chatbotService.chat(sessionId, message);

        return Map.of("response", response);
    }
}
