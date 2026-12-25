
package com.example.url_shortener_agentic.agent;

import com.example.url_shortener_agentic.dto.RequirementAnalysisResult;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RequirementAnalysisAgent {

    private final ChatClient chatClient;
    private final Resource promptResource;

    public RequirementAnalysisAgent(
            ChatClient.Builder chatClientBuilder,
            ResourceLoader resourceLoader) {

        this.chatClient = chatClientBuilder.build();

        this.promptResource = resourceLoader.getResource(
                "classpath:prompts/requirement-analysis.st");
    }

    public RequirementAnalysisResult analyze(String userRequest) {

        SystemPromptTemplate systemPromptTemplate =
                new SystemPromptTemplate(promptResource);

        Message systemMessage =
                systemPromptTemplate.createMessage();

        UserMessage userMessage = new UserMessage(userRequest);

        Prompt prompt = new Prompt(
                List.of(systemMessage, userMessage));

        return chatClient.prompt(prompt)
                .call()
                .entity(RequirementAnalysisResult.class);
    }
}
