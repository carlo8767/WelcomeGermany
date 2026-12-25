package spring_hello.controller;



import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.*;
import spring_hello.Model.ChatMessageBro;
import spring_hello.Service.AIService;


import java.util.Map;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/helloAI")
@CrossOrigin(origins = "*")
public class ControllerAIService {



    @Autowired
    AIService aiService;



    @GetMapping("/hello")
    public CompletableFuture<Map<String, String>> helloAI(@RequestParam("message") String question) {
        return aiService.getAnswer(question)
                .thenApply(answer -> Map.of("reply", answer));
    }

    // STOMP MESSAGE SERVICE



    @MessageMapping("/send")
    @SendTo("/topic/messages")
    public ChatMessageBro processMessage(ChatMessageBro message) throws Exception {
        System.out.println("Server received: " + message.getContent());

        // Wait for AI answer
        String aiAnswer = aiService.getAnswer(message.getContent()).get(); // blocks until done

        // Build reply
        ChatMessageBro reply = new ChatMessageBro();
        reply.setSender("AI");
        reply.setContent(aiAnswer);

        return reply;
    }









}
