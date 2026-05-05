package com.example.onexai.service;

import com.example.onexai.models.ConversationState;

import java.util.HashMap;
import java.util.Map;

public class SessionService {
    private final Map<String, ConversationState> sessions = new HashMap<>();
    public ConversationState getState(String sessionId){
        return sessions.computeIfAbsent(sessionId,id -> new ConversationState());
    }

    public void saveState(String sessionId, ConversationState state){
        sessions.put(sessionId,state);
    }

}
