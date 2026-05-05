package com.example.onexai.service;

import com.example.onexai.models.ConversationState;
import com.example.onexai.models.Step;

public class FlowHandler {
    public String handle(String userMessage, ConversationState state){
        switch (state.getStep()){
            case START:
                state.setStep(Step.ASK_NAME);
                return "Welcome to OnexAI, What is your name?";

            case ASK_NAME:
                state.setName(userMessage);
                state.setStep(Step.ASK_PHONE);
                return "Please enter your registered phone number";

            case ASK_PHONE:
                state.setPhone(userMessage);
                state.setStep(Step.ASK_PRODUCT);
                return "Which product do you need help with today";

            case ASK_PRODUCT:
                state.setProduct(userMessage);
                if("GPS".equalsIgnoreCase(userMessage)){
                    state.setStep(Step.SEND_OTP);
                    return "An OTP has been generated for your phone number";
                }else{
                    return "Currently we provide support for GPS devices";
                }

            case SEND_OTP:
                state.setStep(Step.VERIFY_OTP);
                return "Please enter the OTP sent to your phone";


            case VERIFY_OTP:
                state.setOtp(userMessage);
                state.setStep(Step.FETCH_DEVICES);
                return "OTP verified successfully. Fetching your devices...";
            case FETCH_DEVICES:
                state.setStep(Step.DONE);
                return "Here are your devices: [Dev1,Dev2]";

            case DONE:
                return "Thanks for chatting";

            default:
                return "Internal Issue";
        }
    }
}
