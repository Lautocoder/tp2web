package ht.lafleur.tp2weblafleur.llm;

import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.anthropic.AnthropicChatModel;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.enterprise.context.Dependent;

import java.io.Serializable;

@Dependent
public class LlmClientPourClaude implements Serializable {


    private String systemRole;

    private Assistant assistant;

    private ChatMemory chatMemory;


    public LlmClientPourClaude() {
        String claudeKey = System.getenv("CLAUDE_KEY");
        ChatModel model = AnthropicChatModel.builder()
                .apiKey(claudeKey)
                .modelName("claude-sonnet-4-6")
                .temperature(0.3)
                //.logRequests(true)
                //.logResponses(true)
                .build();

        this.chatMemory = MessageWindowChatMemory.withMaxMessages(20);
        this.assistant = AiServices.builder(Assistant.class)
                .chatModel(model)
                .chatMemory(chatMemory)
                .build();
    }

    public void setSystemRole(String systemRole) {
        this.systemRole = systemRole;
        this.chatMemory.clear(); // vider la mémoire avant de changer de rôle
        this.chatMemory.add(SystemMessage.from(this.systemRole));
    }
    public String envoyerRequete(String question){
        return assistant.chat(question);
    }

}
