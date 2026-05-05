package com.example.onexai.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConversationState {
    private Step step;
    private String name;
    private String phone;
    private String product;
    private String otp;
    private String authToken;


    public ConversationState(){
        this.step = Step.START;
    }


}
