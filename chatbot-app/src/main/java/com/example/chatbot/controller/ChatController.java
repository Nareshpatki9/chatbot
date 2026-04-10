package com.example.chatbot.controller;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class ChatController {

    @PostMapping("/webhook")
    public Map<String, String> handleMessage(@RequestBody Map<String, String> request) {

        String message = request.get("message");

        // Logging message
        System.out.println("Received message: " + message);

        String reply;

        if (message == null) {
            reply = "Invalid message";
        } else {
            switch (message.toLowerCase()) {
                case "hi":
                    reply = "Hello";
                    break;
                case "bye":
                    reply = "Goodbye";
                    break;
                default:
                    reply = "I don't understand";
            }
        }

        Map<String, String> response = new HashMap<>();
        response.put("reply", reply);

        return response;
    }
}