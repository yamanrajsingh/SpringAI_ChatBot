package com.springAI.ChatBoot;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class Controller {
    private ChatClient chatClient;

    public Controller(ChatClient.Builder builder)
    {
        this.chatClient=builder.build();
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(required = true,value = "q") String text)
    {
        String res = chatClient.prompt(text).call().content();
        return ResponseEntity.ok(res);
    }
}
