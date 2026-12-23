
I had a recruiter send me a PDF that involved doing Agentic AI. I have never done this before. I need assistance on what needs to be done to satisfy what is needed. Here is the Text:
======================================================================================================
Interview Assignment: Build an Agentic
Software Engineering System- URL Shortener

1. Objective
Build a working prototype that transforms a requirement into a reviewable engineering
outcome using an agentic execution model. Demonstrate requirement understanding, task

decomposition, multi-step execution, and output generation/validation. Focus on end-to-
end SDLC automation with controlled autonomy.

2. Scenario
You will build a URL shortener service from scratch with core APIs, analytics, and reliability
features.
Your task is to complete and improve it over 2-3 days using AI assistance
(Copilot/Claude/etc.) while demonstrating engineering judgment.

3. Scope
 Greenfield scenarios (new systems/features)
 Brownfield scenarios (enhancements, refactors, bug fixes)
 Test and documentation improvements
 Well-defined and ambiguous requirements

4. Core Requirements
1) Requirement Understanding: Interpret intent, identify ambiguity, normalize into a clear
engineering problem.
2) Task Decomposition: Convert high-level requirements into actionable tasks with
dependencies and sequencing.
3) Codebase Reasoning (Brownfield): Identify impacted modules/services/APIs/data flows
and demonstrate architectural understanding.
4) Workflow Orchestration (Critical Differentiator): Design and implement an agentic
orchestration layer that coordinates the full SDLC lifecycle across requirements,
architecture/design, implementation, testing, documentation, release readiness, and
demonstrates non-linear, stateful execution with governance rather than simple linear task
chaining. The orchestration must use an explicit dependency graph with entry/exit gates,

Classification: Schwab Internal

support sequential and parallel paths with synchronization, preserve cross-stage context
and decision lineage, enforce human approval checkpoints for high-impact actions, and
include bounded retries, fallback, rollback, and safe-stop controls. It must also embed policy
guardrails for security, compliance, and change control, provide audit-grade observability
and traceability, track reliability metrics such as success rate, retry/rollback frequency,
MTTR, and end-to-end latency, and dynamically re-plan when upstream outputs change
while maintaining governance and controlled agent autonomy.
5) Engineering Output Generation: Produce production-quality code, API/schema
definitions, unit/integration tests, and supporting documentation with clean design and
maintainability.
6) Validation and Risk Control: Identify risks/trade-offs/failure scenarios and define
validation and safety guardrails.
7) Controlled Autonomy: Agents execute multi-step work; humans provide oversight,
approvals, and final quality control.
8) Final Engineering Summary: Include plan/rationale, artifacts, risks/trade-offs/validation,
assumptions, and limitations.

5. Deliverables
 Working prototype (runnable end-to-end)
 Architecture overview (components, orchestration model, control flow, key decisions)
 Three scenarios: greenfield, brownfield, ambiguous (each shows decomposition,
orchestration, validation)
 Setup instructions
 Testing approach, limitations, and trade-offs

6. Evaluation Criteria
 Effectiveness of agentic orchestration
 Architecture/system design quality
 Depth of decomposition and execution quality
 Realism/quality of outputs
 Validation and risk management rigor
 Clarity and defensibility of decisions
 Core engineering principles: modular, testable, reliable, secure, scalable code with safe
change management
 Engineering judgment

Classification: Schwab Internal
7. Expectation
Treat as production-grade engineering work. Demonstrate strong design fundamentals,
lifecycle orchestration capability, output ownership, and defensible reasoning. Principle:
Agents execute under defined autonomy boundaries; humans own oversight, approvals, and
final quality.

========================================================================================================================

First, I want to reassure you about something: You do not need to be an experienced Agentic AI developer to complete this assignment. Your existing Java backend, Spring Boot, REST API, microservices, and software engineering experience give you a good foundation.

However, this assignment is considerably more involved than simply building a URL shortener using AI.

The recruiter is evaluating whether you can design a system in which AI agents perform software engineering activities, coordinate with one another, make decisions, validate their work, and involve a human when necessary.

I would approach this as an opportunity to demonstrate that your existing software engineering experience can be applied to AI-assisted development.

Let's break it down.

1. What are they actually asking you to build?
There are two systems involved in this assignment.

System 1: The URL Shortener

This is the actual application that you are developing.

REST API

Accepts URLs, generates short links, redirects users.

Database

Stores original URLs, short codes, creation dates and usage information.

Analytics

Tracks clicks, timestamps and other usage statistics.

System 2: The Agentic Software Engineering System

This is the more important part of the assignment.

It is an orchestration system that uses AI agents to perform different software development activities.

AI Orchestrator

Coordinates the work, tracks dependencies, makes decisions about what happens next, and controls agent execution.

Requirements Agent

Design Agent

Coding Agent

Testing Agent

Documentation Agent

Review Agent

Think of the orchestrator as a project manager, and the agents as specialized software engineers.

The orchestrator doesn't necessarily write code itself. It determines what work needs to be done, assigns work to the appropriate agents, checks their results, and determines whether the next step can proceed.

This distinction is extremely important for your interview.

2. What does Agentic AI actually mean?
You may already have used AI tools such as ChatGPT, Copilot, or Claude.

There is an important difference between using AI to generate code and using AI agents.

Traditional AI-assisted development:

You ask Copilot:

"Create a REST controller for shortening URLs."

It generates code. You review it and decide what to do next.

Agentic development:

You give an orchestrator a requirement:

"Build a URL shortening service with analytics."

The orchestrator then:

Sends the requirement to a requirements agent.

Gets a normalized requirement and identifies missing information.

Sends the requirement to a design agent.

Gets an architecture and implementation plan.

Creates tasks and their dependencies.

Sends implementation tasks to coding agents.

Sends completed code to testing agents.

Reviews test results.

Requests corrections if tests fail.

Requests human approval before high-impact actions.

Produces documentation and a final engineering report.

The important difference is that the system maintains state and determines what should happen next.

It can go backward, retry, re-plan, or stop when something goes wrong.

That is what makes it agentic rather than simply a sequence of AI prompts.

3. Technology stack I recommend
Given your Java and Spring Boot experience, I would avoid introducing several unfamiliar technologies unnecessarily.

I recommend the following:

Component

Technology

Backend application

Java 17+

REST APIs

Spring Boot

Database

H2 initially

Persistence

Spring Data JPA

Agent orchestration

Java-based orchestration engine

AI integration

LLM API through an adapter

Testing

JUnit 5, Mockito

API documentation

Springdoc / OpenAPI

Build

Maven

Version control

Git

Containerization

Docker (optional)

You do not need Kubernetes, Kafka, multiple microservices, or a complicated cloud deployment for this prototype.

Why a Java-based orchestrator?
You already know Java and Spring Boot. You can implement the orchestration layer using:

An Agent interface.

Specialized agent implementations.

A workflow execution engine.

A dependency graph.

A workflow state repository.

An approval mechanism.

An audit log.

You can use an LLM integration behind the agent interface without making your entire application dependent on one AI provider.

For example:

public interface Agent {

    AgentResult execute(AgentContext context);

}

Then implement specialized agents:

public class RequirementAgent implements Agent {
    // Analyze requirements
}

public class DesignAgent implements Agent {
    // Generate architecture and design
}

public class CodingAgent implements Agent {
    // Generate or modify code
}

public class TestingAgent implements Agent {
    // Execute and evaluate tests
}

Initially, you can implement deterministic behavior for some agents and connect an actual LLM to the agents where it adds value.

Be transparent about which operations use an LLM and which use deterministic application logic.

4. The most important part: Designing the orchestration engine
This is where I believe you should spend the majority of your effort.

The assignment specifically calls this the "Critical Differentiator."

They do not want to see six AI agents that simply execute one after another. They want to see an orchestrator that manages a workflow intelligently.

Let's look at what that means.

A. Create a dependency graph
The orchestrator needs to know which activities depend on other activities.

For example:

Requirement Analysis

Architecture / Design

API Implementation

Database Implementation

Synchronization barrier

Integration and Testing

Human Review and Approval

Documentation and Release Readiness

Notice something important.

API implementation and database implementation can happen independently.

Testing cannot start until both are completed.

This is called parallel execution with synchronization.

You should implement this dependency graph explicitly, rather than simply hardcoding a series of method calls.

B. Give each task a state
For example:

State

Meaning

PENDING

Not started

READY

Dependencies satisfied

RUNNING

Agent executing

COMPLETED

Successful

FAILED

Execution failed

BLOCKED

Waiting for approval or dependency

RETRYING

Attempting another execution

ROLLED_BACK

Changes reverted

CANCELLED

Execution stopped

This makes the workflow stateful.

Your orchestrator should persist these states so that a workflow can resume after a failure or application restart.

C. Implement failure handling
Suppose the coding agent generates a REST controller, but the testing agent discovers that the endpoint returns the wrong HTTP status.

The orchestrator should:

Record the test failure.

Determine which implementation task is affected.

Send the failure information back to the coding agent.

Allow a bounded retry.

Run the tests again.

Stop and request human intervention if retries are exhausted.

You could configure a maximum of two retries.

This demonstrates controlled autonomy.

D. Implement human approval
This is particularly important.

Imagine the coding agent wants to modify an existing database schema.

You should not automatically allow that change.

Instead:

The agent proposes the change.

The orchestrator evaluates its risk.

The task is placed into an approval-required state.

A human reviews the proposed change.

The human approves or rejects it.

The orchestrator resumes or terminates the workflow accordingly.

For your prototype, implement an approval API:

POST /api/workflows/{workflowId}/approvals/{approvalId}
Example request:

{
  "decision": "APPROVED",
  "comments": "Schema change reviewed."
}

You can use the same approach for release approval.

E. Implement audit logging and metrics
The assignment explicitly asks for audit-grade observability.

At a minimum, record:

Workflow ID.

Task ID.

Agent name.

Execution start and end times.

Input and output references.

Task status.

Retry count.

Approval decisions.

Failure details.

Changes to workflow plans.

Also calculate:

Metric

What it tells you

Success rate

Percentage of successful tasks/workflows

Retry frequency

How often agents need another attempt

Rollback frequency

How often changes need reverting

MTTR

Average time to recover from failures

End-to-end latency

Total workflow execution time

For a prototype, these can be calculated from your persisted workflow execution records. You don't need a full monitoring platform.

5. What should the URL Shortener actually do?
Keep the application straightforward. You need enough functionality to demonstrate good backend engineering.

Here is the API design I recommend.

HTTP method

Endpoint

Purpose

POST

/api/urls

Create a shortened URL

GET

/api/urls/{code}

Retrieve original URL information

GET

/r/{code}

Redirect to original URL

GET

/api/urls/{code}/analytics

Retrieve click analytics

DELETE

/api/urls/{code}

Deactivate a shortened URL

Example URL creation request:

{
  "originalUrl": "https://www.example.com/products/123"
}

Example response:

{
  "shortCode": "aB123x",
  "shortUrl": "http://localhost:8080/r/aB123x",
  "originalUrl": "https://www.example.com/products/123"
}

Your database could contain two tables:

URL_MAPPING

Column

Purpose

id

Primary key

short_code

Unique short identifier

original_url

Original URL

created_at

Creation timestamp

active

Whether link is active

URL_CLICK

Column

Purpose

id

Primary key

short_code

Associated short link

clicked_at

Click timestamp

Use a unique database constraint on short_code, validate input URLs, and handle duplicate-code collisions.

You should also address invalid URLs, missing codes, inactive links, and basic abuse prevention.

6. The three scenarios you must demonstrate
This is another important part of the assignment.

They want to see the orchestration system handling different types of software engineering work.

You should implement three sample workflows using the same orchestrator.

Scenario 1: Greenfield development
New development
Input:

"Create a URL shortening service with REST APIs and click analytics."

Your orchestrator should:

Analyze the requirement.

Generate a technical design.

Create implementation tasks.

Implement the database and APIs.

Generate unit and integration tests.

Execute tests.

Generate documentation.

Prepare a release-readiness report.

This demonstrates building something from scratch.

Scenario 2: Brownfield development
Existing application
This means making changes to an existing codebase.

For example:

"Add expiration dates to existing shortened URLs."

The agents must first examine the existing application.

They should identify:

Which entities need modification.

Which database changes are needed.

Which services are affected.

Which REST APIs need modification.

Which existing tests may be affected.

Then they create a modification plan.

This is where you demonstrate that the agents understand existing software rather than blindly generating new code.

You can use your greenfield URL shortener as the starting codebase for this scenario.

Scenario 3: Ambiguous requirements
Unclear requirements
Input:

"Make the URL shortener more secure."

This is intentionally vague.

What does more secure mean?

Prevent malicious URLs?

Prevent unauthorized access?

Add rate limiting?

Prevent abuse?

Add authentication?

Protect against enumeration of short codes?

Your requirements agent should identify the ambiguity and propose clarification questions.

For example:

"Should security improvements include rate limiting, URL validation, authentication, or all three?"

The system should not silently assume that the requirement means all of these things.

For your prototype, you can implement a clarification state in the workflow. The human supplies an answer, and the orchestrator updates the plan and resumes execution.

This demonstrates an important characteristic of agentic systems: knowing when not to act.

7. How I would organize the project
I would use a modular Spring Boot application rather than multiple independently deployed services.

A possible package structure:

url-shortener-agentic/
│
├── src/main/java/com/example/
│   │
│   ├── url/
│   │   ├── controller/
│   │   ├── service/
│   │   ├── repository/
│   │   ├── entity/
│   │   └── dto/
│   │
│   ├── orchestration/
│   │   ├── WorkflowEngine.java
│   │   ├── WorkflowDefinition.java
│   │   ├── DependencyGraph.java
│   │   ├── TaskExecutor.java
│   │   ├── WorkflowContext.java
│   │   └── WorkflowStateManager.java
│   │
│   ├── agents/
│   │   ├── Agent.java
│   │   ├── RequirementAgent.java
│   │   ├── DesignAgent.java
│   │   ├── CodingAgent.java
│   │   ├── TestingAgent.java
│   │   ├── DocumentationAgent.java
│   │   └── ReviewAgent.java
│   │
│   ├── governance/
│   │   ├── ApprovalService.java
│   │   ├── PolicyEngine.java
│   │   └── AuditService.java
│   │
│   ├── metrics/
│   │   └── WorkflowMetricsService.java
│   │
│   └── UrlShortenerApplication.java
│
└── src/test/
This is a starting structure, not a requirement to create every class immediately.

8. Your 2–3 day development plan
I would be very disciplined about the time available.

Do not attempt to build a sophisticated commercial-grade autonomous software development platform in three days.

Build a small, working, defensible prototype that demonstrates the requested capabilities.

Suggested 3-day schedule
Day 1 — Backend and architecture

Create the Spring Boot project.

Implement the URL shortener APIs.

Create database entities and repositories.

Write basic unit and integration tests.

Define the agent interfaces.

Define workflow tasks and dependency relationships.

Day 2 — Agentic orchestration

Implement the workflow engine.

Implement task states and dependency checking.

Implement parallel execution and synchronization.

Add agent execution and LLM integration.

Add retries and failure handling.

Add approval checkpoints.

Add audit logging.

Day 3 — Demonstration and documentation

Execute the greenfield scenario.

Execute the brownfield scenario.

Execute the ambiguous requirements scenario.

Demonstrate failure and recovery.

Calculate workflow metrics.

Write architecture documentation.

Prepare setup instructions and final engineering summary.

9. What I would want the final demonstration to look like
When the recruiter reviews your project, they should be able to run it and see something like this:

Agentic Workflow Dashboard

Example execution
WORKFLOW

Create URL Shortener

Workflow ID: WF-001

Requirement analysis

Completed
Architecture design

Completed
API implementation

Completed
Database implementation

Completed
Integration testing

Completed
Human release approval

Pending approval
Release readiness

Blocked
Execution metrics

6/7
Completed stages
1
Approval pending
Illustrative dashboard data, not actual execution results.

The dashboard does not have to be elaborate. Even a simple REST API returning workflow status, task status, and execution history can demonstrate the functionality.

10. Things I would specifically avoid
There are several traps in this assignment.

Don't just use ChatGPT to generate a URL shortener. That misses the central evaluation criteria.

Don't implement agents that simply call one another in a fixed sequence. Implement an actual dependency graph and state management.

Don't let an AI agent execute arbitrary shell commands or deploy code without authorization.

Don't allow unlimited retries. Define retry limits and stop conditions.

Don't pretend the system is production-ready just because it runs. Document limitations and security considerations.

Don't spend most of your time building a fancy user interface. The orchestration engine is the priority.

11. How I suggest we tackle this together
I would like to approach this as an actual software development project, not just give you a collection of code snippets.

We can build it incrementally, and I can explain the reasoning behind each component so that you can discuss it intelligently during your interview.

I suggest we work in this order:

Establish the architecture: Decide how the URL shortener and orchestration engine fit together.

Build the URL shortener: Implement the basic Spring Boot application.

Build the agent framework: Create the agent interfaces and individual agent responsibilities.

Build the orchestrator: Implement the dependency graph, execution engine, task states, and context management.

Add governance: Implement approvals, retries, rollback, policy enforcement, and audit logging.

Implement the three scenarios: Greenfield, brownfield, and ambiguous requirements.

Prepare the submission: Documentation, setup instructions, test results, architecture diagrams, and engineering summary.

Before we start, I need to establish one thing.
1. What language do you want to use for the project?


Java / Spring Boot (my recommendation)

Python

Java for backend, Python for AI orchestration
2. How would you like to handle AI integration?


Use a real LLM API, with your guidance through setup

Start with simulated agents, then integrate a real LLM

Use real AI agents from the beginning
3. Where do you intend to develop this?


Locally on my Windows computer

Cloud development environment

Something else / not decided
My recommendation: Use Java/Spring Boot, start with simulated agents to establish the orchestration architecture, and then integrate a real LLM. That gives you a working foundation early while leaving enough time to demonstrate genuine AI-driven behavior.

Most importantly, I want you to understand what we build. If the interviewer asks why you chose a particular design, how the agents communicate, or what happens when an agent fails, you should be able to explain it confidently using your existing software engineering knowledge.

We've successfully:
- Created the Spring Boot project.
- Connected Spring AI to OpenAI.
- Tested an actual LLM request.
- Documented the project status.
- Pushed the changes to GitHub.

Next: Build the Requirement Analysis Agent
We'll take the existing LLM connection and give it a specific responsibility: analyzing software requirements and returning a 
structured breakdown that our future Orchestrator can use.
===============================================================================
We'll build this incrementally, just as we've done so far.
