
package com.example.url_shortener_agentic.agent;

import com.example.url_shortener_agentic.dto.RequirementAnalysisResult;
import com.example.url_shortener_agentic.dto.RequirementReadinessResult;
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
public class RequirementReadinessValidator {

    private final ChatClient chatClient;
    private final Resource promptResource;

    public RequirementReadinessValidator(
            ChatClient.Builder chatClientBuilder,
            ResourceLoader resourceLoader) {

        this.chatClient = chatClientBuilder.build();

        this.promptResource = resourceLoader.getResource(
                "classpath:prompts/requirement-readiness.st");
    }

    public RequirementReadinessResult validate(
            String userRequest,
            RequirementAnalysisResult analysisResult) {

        SystemPromptTemplate systemPromptTemplate =
                new SystemPromptTemplate(promptResource);

        Message systemMessage =
                systemPromptTemplate.createMessage();

        String analysisJson = """
                Project type: %s
                Summary: %s
                Functional requirements: %s
                Non-functional requirements: %s
                Assumptions: %s
                Open questions: %s
                Blocking questions identified by analyst: %s
                Risks: %s
                """.formatted(
                analysisResult.getProjectType(),
                analysisResult.getSummary(),
                analysisResult.getFunctionalRequirements(),
                analysisResult.getNonFunctionalRequirements(),
                analysisResult.getAssumptions(),
                analysisResult.getOpenQuestions(),
                analysisResult.getBlockingQuestions(),
                analysisResult.getRisks()
        );

        String validationRequest = """
                ORIGINAL USER REQUEST:
                %s

                REQUIREMENT ANALYSIS:
                %s

                Independently evaluate whether these requirements are
                ready for engineering planning.
                """.formatted(userRequest, analysisJson);

        UserMessage userMessage = new UserMessage(validationRequest);

        Prompt prompt = new Prompt(
                List.of(systemMessage, userMessage));

        return chatClient.prompt(prompt)
                .call()
                .entity(RequirementReadinessResult.class);
    }
}
