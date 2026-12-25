package spring_hello.Service;



import spring_hello.Model.Assistant;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;


import java.util.concurrent.CompletableFuture;


@Service
public class AIService {



    @Autowired
    Assistant assistant;

    @Async("asyncExecution")
    public CompletableFuture<String> getAnswer(String question) {
        String answer = assistant.chat(question);
        return CompletableFuture.completedFuture(answer);
    }

}
