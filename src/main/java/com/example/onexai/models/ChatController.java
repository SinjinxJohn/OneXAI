package com.example.onexai.models;

import com.example.onexai.service.FlowHandler;
import com.example.onexai.service.SessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/chat")
@RequiredArgsConstructor
public class ChatController {
    private final SessionService sessionService;
    private final FlowHandler flowHandler;

    @PostMapping
    public String chat(@RequestParam String sessionId, @RequestParam String message){
        ConversationState state= sessionService.getState(sessionId);
        String response = flowHandler.handle(message,state);
        sessionService.saveState(sessionId,state);
        return response;
    }
}
