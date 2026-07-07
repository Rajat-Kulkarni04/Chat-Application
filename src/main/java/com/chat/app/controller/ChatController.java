package com.chat.app.controller;


import com.chat.app.model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChatController
{
    //handle all incoming msgs and broadcast to clients
    @MessageMapping("/sendMessage") //maps websocket msg to dest
    @SendTo("/topic/messages") //subscribe ti receive
    public ChatMessage sendMessage(ChatMessage message)
    {
        return message;
    }

    @GetMapping("chat")
    public String chat()
    {
        return "chat";
    }
}
