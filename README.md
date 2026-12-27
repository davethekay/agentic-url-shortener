# Agentic Software Engineering System – URL Shortener

## Overview

This project is a prototype Agentic Software Engineering System designed to demonstrate how Large Language Models (LLMs) and specialized 
AI agents can assist with the software development lifecycle.

The system uses a URL Shortener application as its example project. It is designed to analyze requirements, develop implementation plans, 
generate and modify source code, execute tests, review results, and produce documentation.

A Java-based orchestration layer coordinates agent execution and manages workflow dependencies, failures, and human approval points.

## Technology Stack

- Java 21
- Spring Boot 4.2.1
- Spring AI 2.1.1
- OpenAI API
- Maven
- H2 Database
- JUnit 5

## Key Objectives

- Requirement analysis and task decomposition.
- LLM-powered specialized agents.
- Controlled software development automation.
- Dependency-based workflow orchestration.
- Code generation and validation.
- Testing, review, and documentation.
- Human oversight and controlled execution.

## Implementation Constraint

The entire system and generated URL Shortener application will use Java and Spring Boot.

## Project Status

This project is under active development as part of a software engineering assignment.

See [PROJECT_STATUS.md](PROJECT_STATUS.md) for implementation progress and development details.

## Security

The OpenAI API key must be provided through the `OPENAI_API_KEY` environment variable. API credentials must never be committed to source control.