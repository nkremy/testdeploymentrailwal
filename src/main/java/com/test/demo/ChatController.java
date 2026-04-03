package com.test.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class ChatController {

    @GetMapping("/chats")
    public List<String> getChats() {
        return List.of(
            "Chat 1 : Bonjour !",
            "Chat 2 : Comment ca va ?",
            "Chat 3 : Railway fonctionne !",
            "Chat 4 : Spring Boot deploye avec succes !"
        );
    }

    @GetMapping("/")
    public String home() {
        return "Backend Spring Boot fonctionne sur Railway !";
    }
}
