package spring_hello.Model;

import dev.langchain4j.service.SystemMessage;

public interface Assistant {

    @SystemMessage("You are an experts student. The format reply should be clean and without any asterisk. ")
    String chat(String userMessage);
}
