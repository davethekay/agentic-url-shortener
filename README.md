## 1. Assignment Guidance - Initial analysis of overall project

# Agentic URL Shortener – Project Status

## Assignment
Build an Agentic Software Engineering System that uses actual LLM-powered agents to build and maintain a URL Shortener application.

The focus is not simply building a URL shortener. The main objective is demonstrating an agentic orchestration system.

## Development Environment
- Java 21
- Spring Boot 4.2.1
- Spring AI 2.1.1
- Maven
- H2 database
- IntelliJ IDEA
- Windows with WSL2
- OpenAI API

## Project Location
`/mnt/c/Users/micro/AI/url-shortener-agentic`

## GitHub Repository
https://github.com/davethekay/agentic-url-shortener

## Completed Work
1. Generated the Spring Boot project.
2. Configured Maven dependencies.
3. Configured H2 database.
4. Configured Spring Boot Actuator.
5. Successfully started the Spring Boot application.
6. Created and configured the GitHub repository.
7. Configured Git through WSL2.
8. Successfully pushed project files to GitHub.
9. Configured OpenAI API billing.
10. Configured Spring AI to communicate with OpenAI.
11. Created `LlmTestController`.
12. Successfully tested an actual LLM request using `/api/llm-test`.

The test returned:
"A URL shortener turns a long web address into a shorter link that redirects people to the original page."

## Important Concepts Already Discussed
- The URL Shortener is the application that the agentic system will generate.
- LLM-powered agents will analyze requirements, plan, generate code, test, review, and document.
- The Orchestrator is deterministic Java code that coordinates the agents.
- Spring AI provides the connection between Java and the LLM.
- The URL shortening algorithm itself is ordinary Java logic, not something that requires an LLM.

## Proposed Agents
- Requirement Analysis Agent
- Design Agent
- Coding Agent
- Testing Agent
- Documentation Agent
- Review Agent

## Next Step
Commit the working LLM connection milestone to GitHub.

Then begin implementing the Requirement Analysis Agent.

##====================================================================================================================

## 2. Build Requirement Analysis Agent

# Agentic Software Engineering System – Project Handoff

**GitHub:** [https://github.com/davethekay/agentic-url-shortener](https://github.com/davethekay/agentic-url-shortener)

**Technology stack:**

- Java 21
- Spring Boot 4.2.1
- Spring AI 2.1.1
- OpenAI
- Maven
- H2
- Spring Data JPA

## Current implementation

Base package:
`com.example.url_shortener_agentic`

Created packages:

- agent
- controller
- dto
- orchestrator

Implemented classes:

**dto**

- RequirementAnalysisRequest.java
- RequirementAnalysisResult.java

**agent**

- RequirementAnalysisAgent.java

**controller**

- RequirementAnalysisController.java

**Prompt resource**
`src/main/resources/prompts/requirement-analysis.st`

The RequirementAnalysisResult contains:

- projectType
- summary
- functionalRequirements
- nonFunctionalRequirements
- assumptions
- openQuestions
- risks
- scopeOut

The RequirementAnalysisAgent:

- Is a Spring `@Component`.
- Uses constructor injection of `ChatClient.Builder`.
- Loads its system prompt from the classpath resource.
- Separates system instructions from the user's request.
- Uses Spring AI `.entity(RequirementAnalysisResult.class)` for structured output.

The REST endpoint is:

`POST /api/requirements/analyze`

It accepts a RequirementAnalysisRequest and returns RequirementAnalysisResult.

## Completed testing

The application successfully:

- Starts.
- Connects to OpenAI.
- Loads the external prompt.
- Analyzes a greenfield URL-shortener request.
- Converts the LLM response into RequirementAnalysisResult.
- Returns populated JSON with HTTP 200.

An earlier empty `{}` response was caused by accidentally changing the wrong Java file. The DTO was restored and structured output now works correctly.

## Assignment scenarios

The assignment requires three scenarios:

1. Greenfield — tested successfully.
2. Brownfield — next test to perform.
3. Ambiguous requirements — still needs testing.

## Immediate next step

Continue with the brownfield test using this request:

"We have an existing URL shortener application built with Java and Spring Boot. We want to enhance it to provide link usage analytics. The application should
track how many times each shortened URL is accessed and provide users with a way to view those statistics. Do not replace the existing application."

Evaluate whether the agent correctly classifies this as BROWNFIELD.

Afterward, test the ambiguous scenario.

Then assess whether the Requirement Analysis Agent needs improvements before proceeding to the orchestrator and subsequent agents.

## Correction to Project Status 

# Mandatory Technology Requirements

The Agentic Software Engineering System must be implemented using Java 21 and Spring Boot.
Python is explicitly excluded from this project because the developer has no Python experience and wants to work entirely within the Java ecosystem.

# Required Technology Stack

Programming Language: Java 21
Application Framework: Spring Boot 4.2.1
AI Integration: Spring AI 2.1.1
LLM Provider: OpenAI
Build Tool: Maven
Database: H2 (initial development)
Testing: JUnit 5 and Spring Boot Test

# Implementation Constraints
All components of the Agentic Software Engineering System must use Java/Spring Boot, including:

Requirement Analysis Agent
Design Agent
Coding Agent
Testing Agent
Review Agent
Documentation Agent
Orchestration Layer
Workflow and task management
File management and code execution services

The system must generate and validate application code consistent with the selected Java/Spring Boot technology stack.

Python must not be introduced as an implementation language or as a required runtime dependency.

These requirements apply to the prototype and final demonstration.