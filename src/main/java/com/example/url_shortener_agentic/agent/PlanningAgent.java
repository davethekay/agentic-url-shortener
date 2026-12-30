
package com.example.url_shortener_agentic.agent;

import com.example.url_shortener_agentic.dto.EngineeringPlan;
import com.example.url_shortener_agentic.dto.RequirementAnalysisResult;
//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fasterxml.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;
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
public class PlanningAgent {

    private final ChatClient chatClient;
    private final Resource promptResource;
    private final ObjectMapper objectMapper;

    public PlanningAgent(
            ChatClient.Builder chatClientBuilder,
            ResourceLoader resourceLoader,
            ObjectMapper objectMapper) {

        this.chatClient = chatClientBuilder.build();

        this.promptResource = resourceLoader.getResource(
                "classpath:prompts/planning-agent.st");

        this.objectMapper = objectMapper;
    }

    public EngineeringPlan createPlan(
            RequirementAnalysisResult analysisResult) {

        String requirementJson =
                objectMapper.writeValueAsString(analysisResult);

        SystemPromptTemplate systemPromptTemplate =
                new SystemPromptTemplate(promptResource);

        Message systemMessage =
                systemPromptTemplate.createMessage();

        UserMessage userMessage = new UserMessage(requirementJson);

        Prompt prompt = new Prompt(
                List.of(systemMessage, userMessage));

        return chatClient.prompt(prompt)
                .call()
                .entity(EngineeringPlan.class);
    }}
