# Agentic Software Engineering System – URL Shortener

## 1. Project Overview

### Assignment Objective

Build an Agentic Software Engineering System that uses Large Language Models (LLMs) and specialized agents to 
transform software requirements into reviewable engineering outcomes.

The system should demonstrate controlled autonomy across the software development lifecycle (SDLC).

The assignment uses a URL Shortener application as the example application that the agentic system will build.

**Important distinction:** The primary objective is not simply to build a URL Shortener. The primary objective is to 
build the agentic system that can understand requirements, plan work, generate and modify code, test results, and 
coordinate software development activities.

### Main Capabilities Expected

The system should demonstrate:

- Requirement understanding and analysis.
- Task decomposition and planning.
- Codebase inspection and reasoning.
- Dependency-based task orchestration.
- Sequential and parallel execution.
- Agent coordination and shared context.
- Human approval gates.
- Bounded retries and error handling.
- Failure recovery and rollback.
- Dynamic replanning when requirements or execution results change.
- Testing, code review, and documentation generation.
- Execution history, auditability, and observability.

The prototype should demonstrate three scenarios:

1. Greenfield development.
2. Brownfield enhancement of an existing application.
3. Ambiguous requirements requiring clarification.

---

## 2. Mandatory Technology Requirements

**The entire project must use Java and Spring Boot. Python is explicitly excluded.**

The developer has more than 15 years of Java backend development experience and wants to implement the complete system 
using familiar Java technologies.

### Required Technology Stack

- Programming Language: Java 21
- Application Framework: Spring Boot 4.2.1
- AI Integration: Spring AI 2.1.1
- LLM Provider: OpenAI
- Build Tool: Maven
- Database: H2 for initial development
- Testing: JUnit 5 and Spring Boot Test
- IDE: IntelliJ IDEA
- Development Environment: Windows with WSL2

### Implementation Constraints

All components must be implemented using Java/Spring Boot, including:

- Requirement Analysis Agent
- Design Agent
- Coding Agent
- Testing Agent
- Review Agent
- Documentation Agent
- Orchestration Layer
- Workflow and task management
- File management and code execution services

The generated URL Shortener application must also use Java/Spring Boot.

Python must not be introduced as an implementation language or required runtime dependency.

---

## 3. Development Environment

### Project Location

WSL2/Linux:

`/mnt/c/Users/micro/AI/url-shortener-agentic`

### GitHub Repository

https://github.com/davethekay/agentic-url-shortener

### Development Tools

- Windows
- WSL2
- IntelliJ IDEA (Community edition)
- Maven through WSL2 terminal
- Git through WSL2
- GitHub CLI for GitHub authentication

The developer prefers WSL2/Linux commands for Java, Maven, and Git instructions.

---

## 4. Completed Technical Setup

The following work has been completed:

1. Created the Spring Boot project.
2. Configured Java 21.
3. Configured Spring Boot 4.2.1.
4. Added Spring AI 2.1.1 dependencies.
5. Configured Maven.
6. Configured the H2 in-memory database.
7. Configured Spring Data JPA.
8. Enabled the H2 console.
9. Configured Spring Boot Actuator.
10. Successfully compiled the application.
11. Successfully started the Spring Boot application.
12. Verified the Actuator health endpoint.
13. Successfully connected to the H2 database through the H2 console.

### Existing Database Configuration

- Database: H2
- JDBC URL: `jdbc:h2:mem:urlshortener`
- Driver: `org.h2.Driver`
- Username: `sa`
- Password: blank

The database is currently in-memory, so data is lost when the application restarts. This is acceptable for initial 
development.

### Existing Actuator Configuration

The following endpoints are exposed:

- health
- info
- metrics

The health endpoint was tested successfully.

---

## 5. OpenAI and Spring AI Integration

### Billing

OpenAI API billing has been created and funded.

API billing is separate from the ChatGPT subscription.

The API key is configured as a WSL2 environment variable:

`OPENAI_API_KEY`

### Spring AI Configuration

The application uses Spring AI to communicate with OpenAI.

The configuration is maintained in:

`src/main/resources/application.properties`

The API key is referenced through the environment variable rather than hardcoded.

### Successful LLM Test

A Java controller named `LlmTestController` was created.

It uses Spring AI's `ChatClient` to send a prompt to the language model.

Endpoint:

`GET /api/llm-test`

Test prompt:

"Explain what a URL shortener does in one sentence."

Successful response:

"A URL shortener turns a long web address into a shorter link that redirects people to the original page."

This confirms that:

- The Spring Boot application can communicate with OpenAI.
- Spring AI is functioning.
- The API key is being read successfully.
- An actual LLM request was sent.
- The application received a response from the model.

**Milestone completed: Actual LLM connectivity from Java/Spring Boot.**

---

## 6. Git and GitHub

Git was configured through WSL2.

GitHub repository:

https://github.com/davethekay/agentic-url-shortener

The project has been committed and pushed to GitHub.

The `PROJECT_STATUS.md` document is also maintained in the repository to preserve project history and facilitate 
continuation across ChatGPT conversations.

### Standard Git Workflow

```bash
git status
git add .
git commit -m "Describe the change"
git push
```

The developer learned that:

- `git add` stages files for a commit.
- `git commit -m` supplies the commit message.
- Running `git commit` without `-m` opens the configured editor (Vim).
- Lines beginning with `#` in the Vim commit editor are comments and are ignored.
- A new file must be staged before it can be committed.

The developer successfully committed and pushed the updated project files.

---

## 7. Architecture and Design Decisions

### Overall Architecture

The system will consist of a deterministic Java Orchestrator and multiple specialized LLM-powered agents.

The Orchestrator is responsible for controlling execution.

The agents are responsible for specialized reasoning and engineering tasks.

Spring AI provides the communication mechanism between Java and the LLM.

### Proposed Agents

1. Requirement Analysis Agent
    - Analyzes user requirements.
    - Identifies functional and non-functional requirements.
    - Identifies assumptions.
    - Identifies ambiguities and open questions.
    - Identifies potential risks.

2. Design Agent
    - Proposes application architecture.
    - Identifies components and dependencies.
    - Produces technical design information.

3. Coding Agent
    - Generates and modifies Java/Spring Boot source code.
    - Uses controlled file-management capabilities.

4. Testing Agent
    - Generates and executes tests.
    - Validates generated code.
    - Reports failures.

5. Review Agent
    - Reviews generated code.
    - Identifies defects and potential improvements.

6. Documentation Agent
    - Generates technical documentation.
    - Documents APIs, setup, and implementation decisions.

### Orchestrator Responsibilities

The Orchestrator will:

- Receive a software development request.
- Initiate the appropriate agents.
- Maintain workflow state.
- Manage task dependencies.
- Determine which tasks can execute in parallel.
- Coordinate sequential execution.
- Maintain shared context.
- Manage retries and failures.
- Enforce approval gates.
- Trigger replanning when necessary.
- Maintain execution and audit history.

The Orchestrator must be implemented using deterministic Java logic rather than relying on an LLM to control every 
execution decision.

The LLM provides reasoning and generated outputs. Java controls what happens next.

---

## 8. URL Shortener Application

The URL Shortener is the example application that the agentic system will generate and enhance.

The proposed functionality includes:

- Accept a long URL.
- Generate a unique short code.
- Store the original URL and short code.
- Return the shortened URL.
- Redirect visitors to the original URL.
- Track clicks and provide basic analytics.

### Proposed API Endpoints

- `POST /api/urls` – Create a shortened URL.
- `GET /r/{code}` – Redirect to the original URL.
- `GET /api/urls/{code}` – Retrieve URL information.
- `GET /api/urls/{code}/analytics` – Retrieve click statistics.
- `DELETE /api/urls/{code}` – Delete or deactivate a shortened URL.

These are proposed design decisions, not necessarily requirements explicitly mandated by the assignment.

### Proposed Database Design

A URL mapping entity could contain:

- id
- shortCode
- originalUrl
- createdAt
- expiresAt
- active

A separate click-recording entity/table could store click events.

For the initial demonstration, counting total clicks is sufficient.

The URL shortening algorithm itself will use ordinary Java logic. An LLM is not needed to generate short identifiers.

---

## 9. Important Concepts Discussed

### What is an LLM?

A Large Language Model is trained on large amounts of information and learns patterns, concepts, and relationships in 
language.

It can use that learned knowledge to respond to prompts.

The LLM does not automatically know the contents of our specific Java project. The system must provide relevant project 
information and context.

### What is an Agent?

An agent is a specialized component that uses an LLM to perform a defined responsibility.

For example, the Requirement Analysis Agent receives a requirement and returns an analysis.

### What is an Orchestrator?

The Orchestrator is the Java component that coordinates the agents and controls the workflow.

It determines which agent should run, when it should run, and what should happen with its results.

### What is Click Analysis?

Click analytics tracks how often a shortened URL is used.

The first implementation can simply record and report the total number of clicks.

Click analytics is a URL Shortener application feature, not an AI-agent feature.

---

## 10. Current Project Status

### Completed

- [x] Java 21 / Spring Boot project created.
- [x] Maven configured.
- [x] H2 configured and tested.
- [x] Actuator configured and tested.
- [x] GitHub repository created.
- [x] Git configured through WSL2.
- [x] Project pushed to GitHub.
- [x] OpenAI API billing configured.
- [x] Spring AI integration configured.
- [x] Actual LLM request successfully tested.
- [x] `LlmTestController` created.
- [x] Project status documentation established.
- [x] Java/Spring Boot-only implementation requirement clarified.

### Not Yet Implemented

- [ ] Requirement Analysis Agent in the current project.
- [ ] Design Agent.
- [ ] Coding Agent.
- [ ] Testing Agent.
- [ ] Review Agent.
- [ ] Documentation Agent.
- [ ] Orchestration Layer.
- [ ] Workflow persistence and task management.
- [ ] Human approval gates.
- [ ] Retry, rollback, and recovery mechanisms.
- [ ] Audit and observability.
- [ ] Greenfield, brownfield, and ambiguous-requirement demonstrations.
- [ ] Generated URL Shortener application.

---

## 11. Immediate Next Steps

### Next Milestone: Requirement Analysis Agent

Build the first actual specialized LLM-powered agent.

Its responsibility will be to receive a software requirement and produce a structured analysis.

Example input:

"Build a URL shortener application that allows users to create shortened URLs and track clicks."

Expected output should include:

- Project type (GREENFIELD, BROWNFIELD, or AMBIGUOUS).
- Requirement summary.
- Functional requirements.
- Non-functional requirements, where identifiable.
- Assumptions.
- Open questions.
- Potential risks.

The output should be structured so the future Orchestrator can consume it programmatically.

The implementation should use Java, Spring Boot, and Spring AI.

The existing LLM test controller can remain temporarily as a connectivity test. It should not be confused with the 
actual Requirement Analysis Agent.

---

## 12. Development and Learning Instructions

The developer has more than 15 years of Java backend development experience, including Java, Spring Boot, REST APIs, 
and microservices.

However, the developer is new to agentic AI architecture.

All implementation guidance must follow these rules:

1. Explain what we are building before providing code.
2. Explain why it is needed.
3. Explain how it fits into the overall architecture.
4. Proceed incrementally, one step at a time.
5. Do not assume familiarity with agentic AI concepts.
6. Explain implementation decisions and trade-offs.
7. Verify each step before moving forward.
8. Avoid providing large amounts of code without explanation.
9. Help the developer understand the implementation well enough to discuss it in a recruiter interview.
10. Use WSL2/Linux commands for Maven and Git instructions.
11. Keep Java/Spring Boot as the implementation technology throughout the assignment.
12. Do not introduce Python.

The developer wants to learn the architecture, not merely copy and paste code.

**Continuation instruction:** Read this document and continue with the Requirement Analysis Agent. Do not restart the 
Spring Boot project, repeat the OpenAI setup, or redo the successful LLM connectivity test.

## ====================================================================================================================

## Project Status Update – December 27, 2026

### Requirement Analysis Agent – Implementation Complete, Testing in Progress

The first agent in the Agentic Software Engineering System has been implemented: the **Requirement Analysis Agent**.

Its purpose is to interpret a user's software request and produce a structured requirements analysis that the 
orchestrator can use to determine the next stage of the engineering workflow.

#### Implementation completed

The following components have been created:

- `RequirementAnalysisRequest.java` – DTO for receiving the user's software request.
- `RequirementAnalysisResult.java` – DTO for the structured analysis returned by the agent.
- `RequirementAnalysisAgent.java` – Spring component responsible for invoking the LLM and converting its response into 
the result DTO.
- `RequirementAnalysisController.java` – REST controller exposing the analysis endpoint.
- `requirement-analysis.st` – External system prompt containing the agent's instructions.

The agent uses Spring AI's `ChatClient` and structured output conversion through:

```java
.entity(RequirementAnalysisResult.class)
```

The system prompt is loaded from the classpath and sent separately from the user's request. This keeps the agent's 
instructions separate from the content it analyzes.

#### Requirement Analysis Result

The agent returns the following fields:

- `projectType` – GREENFIELD, BROWNFIELD, or AMBIGUOUS.
- `summary` – Summary of the requested work.
- `functionalRequirements` – Identified functional requirements.
- `nonFunctionalRequirements` – Identified non-functional requirements.
- `assumptions` – Assumptions that may need confirmation.
- `openQuestions` – Information that is missing or requires clarification.
- `risks` – Potential risks identified from the request.
- `scopeOut` – Items explicitly outside the requested scope.

The prompt instructs the agent not to invent requirements, treat assumptions as confirmed facts, or silently introduce 
technologies and features that the user did not request.

#### REST API

The agent is accessible through:

`POST /api/requirements/analyze`

The endpoint accepts a `RequirementAnalysisRequest` and returns a `RequirementAnalysisResult`.

#### Testing completed

**Greenfield scenario – Successful**

Tested with a request to build a new URL shortener that accepts a long URL, returns a shortened URL, and redirects
visitors to the original destination.

The agent correctly classified the request as `GREENFIELD` and returned populated structured JSON.

The response identified functional requirements, assumptions, open questions, and risks.

An earlier test returned an empty JSON object (`{}`). Investigation showed that the wrong Java file had been modified 
during debugging. Restoring the `RequirementAnalysisResult` DTO resolved the issue. Structured output conversion is now working.

#### Remaining tests

The assignment requires validation of all three scenarios.

1. **Greenfield:** Successfully tested.
2. **Brownfield:** Not yet tested. The next test will request usage analytics for an existing URL shortener and 
explicitly state that the existing application must not be replaced.
3. **Ambiguous:** Not yet tested. This will verify that the agent recognizes insufficient or unclear requirements
instead of treating them as complete.

### Architecture – Next Development Stage

The project currently has an `orchestrator` package, but the orchestration workflow has not yet been implemented.

The intended architecture is:

1. The user submits a software requirement.
2. The orchestrator receives the request.
3. The orchestrator invokes the Requirement Analysis Agent.
4. The agent returns a structured analysis.
5. The orchestrator evaluates the result and determines what should happen next.
6. Subsequent specialized agents will be invoked as the workflow develops.

The orchestrator will own workflow coordination and control. Individual agents will focus on their specialized 
responsibilities. Agents should not independently decide to invoke other agents.

### Immediate Next Steps

1. Test the brownfield scenario.
2. Review the classification and quality of the returned analysis.
3. Test the ambiguous scenario.
4. Make any necessary improvements to the Requirement Analysis Agent.
5. Begin implementing the orchestration layer once the three scenarios have been validated.

**Development approach remains incremental:** Explain the purpose and architectural role of each component before 
implementing it, make one change at a time, and verify the result before proceeding.

## ====================================================================================================================

### Project Status Update – Orchestration Phase - December 29, 2026

## 1. Objective

Implement the orchestration layer for the Agentic Software Engineering System.

The objective was to coordinate the Requirement Analysis Agent, Requirement Readiness Validator, and Requirement 
Readiness Guard into a controlled workflow that determines whether submitted software requirements are ready for 
engineering planning.

This phase builds on the previously completed Requirement Analysis Agent and its clarification workflow.

## 2. Components Implemented

### EngineeringOrchestrator

Implemented the central orchestration service responsible for coordinating the requirement-analysis workflow.

Responsibilities:

- Receive the original user request.
- Invoke the Requirement Analysis Agent.
- Invoke the Requirement Readiness Validator.
- Pass the validation result through the Requirement Readiness Guard.
- Determine the appropriate workflow status.
- Return a structured WorkflowResult.
- Reassess requirements when clarification answers are submitted.

Two primary operations are supported:

- `execute(String userRequest)` – starts the requirement-analysis workflow.
- `reassessRequirements(ClarificationRequest clarificationRequest)` – incorporates clarification answers and reassesses 
readiness.

### WorkflowStatus

Implemented workflow states to represent progress through the engineering process.

Current statuses include:

- RECEIVED
- ANALYZING_REQUIREMENTS
- REQUIREMENTS_ANALYSIS_COMPLETED
- AWAITING_CLARIFICATION
- READY_FOR_PLANNING
- PLANNING
- PLAN_READY
- IMPLEMENTING
- TESTING
- AWAITING_REVIEW
- COMPLETED
- FAILED

Important distinction: `AMBIGUOUS` is a project-type classification returned by the Requirement Analysis Agent. It is 
not a workflow status.

### WorkflowResult

Implemented a response DTO containing:

- Workflow status.
- Requirement analysis results.

This provides a structured response to the API caller.

### RequirementReadinessValidator

Integrated the independent readiness-validation component into the orchestration workflow.

The validator evaluates the original user request alongside the structured requirement analysis.

It determines:

- Whether requirements are ready for engineering planning.
- Which questions genuinely prevent planning.
- The rationale behind its readiness decision.

### RequirementReadinessGuard

Implemented a safeguard around the readiness-validation result.

Responsibilities:

- Handle a null validator response safely.
- Ensure the blocking-question collection is initialized.
- Prevent a result marked ready from retaining blocking questions.
- Ensure a result marked not ready identifies at least one blocker.

An important refinement was made during testing.

The original guard treated every unresolved open question as a blocker. This proved too restrictive because some 
questions concern implementation details that can be resolved during planning.

The final implementation no longer automatically converts every open question into a blocking question.

This establishes a clearer separation of responsibilities:

- The Requirement Readiness Validator makes the readiness decision.
- The Guard enforces structural consistency.
- The Orchestrator controls workflow transitions.

## 3. API Endpoints

The existing REST controller exposes two operations:

**POST `/api/requirements/analyze`**

Accepts an initial software requirement and starts the orchestration workflow.

**POST `/api/requirements/clarify`**

Accepts the original requirement and clarification answers, then reassesses readiness.

Both endpoints return a WorkflowResult.

## 4. Testing and Verification

Tested the orchestration workflow using Postman.

### Test 1 – Initial Requirement Analysis

Submitted:

"Build a URL shortener that accepts a long URL and returns a shortened URL."

Result:

`AWAITING_CLARIFICATION`

The analysis identified missing decisions concerning:

- Redirect behavior.
- Persistent storage.
- API interaction method.

Verified that the guard correctly prevented the workflow from advancing.

### Test 2 – Requirement Clarification

Provided clarification answers establishing:

- Short URLs redirect to their original URLs.
- Short links persist across application restarts.
- No expiration for the MVP.
- Automatically generated short codes.
- HTTP and HTTPS URLs only.
- Duplicate submissions create separate short links.
- No usage limits or analytics.
- REST API interaction.

The analysis incorporated these answers into the functional requirements.

### Test 3 – API Contract

Established the following MVP API contract:

| Operation | Endpoint |
|---|---|
| Create short URL | POST `/api/urls` |
| Redirect | GET `/{shortCode}` |

The creation request uses a `longUrl` field.

The successful response contains:

- `shortCode`
- `shortUrl`
- `originalUrl`

Error responses use a consistent JSON structure containing:

- `status`
- `error`
- `message`

Expected HTTP error statuses:

- 400 – Invalid or missing URL.
- 404 – Unknown short code.
- 500 – Unexpected server error.

The base URL is configurable, with `http://localhost:8080` as the local development default.

### Test 4 – MVP Non-Functional Requirements

Established the following constraints:

- Java 21 and Spring Boot.
- File-based H2 database for persistence.
- Modest usage and demonstration purposes.
- No formal performance, throughput, or availability targets.
- No horizontal scaling or high-availability requirement.
- No cloud deployment or production infrastructure requirement.

### Test 5 – Final Readiness Verification

After refining the Requirement Readiness Guard, repeated the clarification workflow.

Final result:

`READY_FOR_PLANNING`

Verified:

- `blockingQuestions` was empty.
- `openQuestions` could still contain nonessential implementation details.
- The workflow could advance despite unresolved non-blocking questions.

This confirmed that the orchestration layer correctly distinguishes between essential requirement blockers and 
questions that can be addressed later.

The `projectType` classification remained `AMBIGUOUS` in the final response. This does not prevent planning because 
project classification and workflow readiness are separate decisions.

## 5. Architecture and Learning Outcomes

This phase established the orchestration pattern for the agentic system.

The workflow now demonstrates:

1. Requirement interpretation by a specialized agent.
2. Independent readiness assessment.
3. Guarded workflow transitions.
4. Clarification and reassessment.
5. Structured output describing the workflow state.

An important architectural lesson was learned: an agentic workflow should not automatically stop whenever an AI 
identifies an open question. It must distinguish between decisions that prevent meaningful engineering planning and 
details that can reasonably be deferred.

The implementation uses Java, Spring Boot, and Spring AI. No Python components were introduced.

## 6. Current Project Status

**Completed:**
- Initial application setup and OpenAI integration.
- Requirement Analysis Agent.
- Requirement clarification workflow.
- Requirement Readiness Validator.
- Requirement Readiness Guard.
- Engineering Orchestrator.
- Workflow status management.
- Postman testing of the orchestration workflow.
- Successful transition to `READY_FOR_PLANNING`.

**Next Phase: Planning Agent**

The next component will convert the approved requirements into a structured engineering plan.

The Planning Agent should identify:

- Development tasks.
- Dependencies between tasks.
- Components and classes likely to be required.
- Implementation sequence.
- Testing requirements.
- Expected engineering deliverables.

The Planning Agent will be the next major stage in the agentic software engineering workflow.

---

**Milestone achieved:** The Requirement Analysis and Orchestration stages are implemented and the orchestration 
workflow has been successfully tested through the `READY_FOR_PLANNING` state.