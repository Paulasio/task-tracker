Task Tracker

A Spring Boot application that allows caseworkers to create and track tasks.
The system exposes both a REST API and a simple server-rendered frontend for task creation.

Features

Create tasks with:

Title

Description

Status (TODO, IN_PROGRESS, DONE)

Due date/time

Input validation with clear error messages

REST API documented through Swagger UI

HTML form frontend built with Spring MVC + Thymeleaf

Data persistence using H2 in-memory database

Unit tests for service and API layers

Technology Stack

Java 17+

Spring Boot 3

Spring MVC / Thymeleaf

Spring Data JPA / H2 Database

Bean Validation (Jakarta Validation)

Maven

JUnit & MockMvc

OpenAPI/Swagger

Running the Application
IntelliJ IDEA

Open the project folder.

Allow Maven to import dependencies.

Run TaskTrackerApplication

Application Endpoints
Purpose	URL
Task creation form	http://localhost:8080/tasks/new

REST API	POST http://localhost:8080/api/tasks

Swagger UI	http://localhost:8080/swagger-ui.html

H2 Console	http://localhost:8080/h2-console