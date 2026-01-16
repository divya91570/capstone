FinalProject – Frontend (Angular)
1. Project Description

This is the frontend application for the FinalProject – Corporate Banking System.
It is built using Angular and communicates with the Spring Boot backend via REST APIs.

The application provides role-based dashboards for:

Admin

Relationship Manager (RM)

Analyst

2. Tech Stack

Framework: Angular

Language: TypeScript

Styling: CSS / Bootstrap

HTTP Client: Angular HttpClient

Build Tool: Angular CLI

Web Server: Nginx (Docker)

3. Features

Login & JWT-based authentication

Role-based dashboards:

Admin Dashboard

RM Dashboard

Analyst Dashboard

Client management

Credit request creation & status updates

Secure API communication with backend

4. Folder Structure
src/
 ├── app/
 │   ├── components/
 │   ├── services/
 │   ├── guards/
 │   ├── models/
 │   └── app-routing.module.ts
 ├── assets/
 └── environments/

5. Backend Integration

Backend Base URL:

http://localhost:8080


API communication handled using Angular services

JWT token stored in browser localStorage

Auth Guard protects secured routes

6. Production Build

Generate Angular production build:

ng build --configuration production


Output folder:

dist/finalproject_frontend/browser

7. Dockerization

The Angular production build is served using Nginx.

Docker Build
docker build -t finalproject-frontend .

Run Container
docker run -p 4200:80 finalproject-frontend


Access application:

http://localhost:4200

8. Docker Hub

Frontend Docker Image:

gollapallidivya/finalproject-frontend

Run the container:

docker run -p 80:80 gollapallidivya/finalproject-frontend:latest


9. 🧪 Frontend Testing (Jasmine & Karma)

This frontend application uses Jasmine and Karma for unit testing to ensure component reliability, correctness, and maintainability.

🔹 Jasmine

Jasmine is a behavior-driven development (BDD) testing framework.

It is used to write unit test cases for:

Components

Services

Pipes

Utility functions

Test files follow the naming convention:

*.spec.ts

🔹 Karma

Karma is a test runner that executes Jasmine tests.

It launches a real browser (Chrome) and displays:

Number of test cases executed

Passed / failed tests

Code coverage summary (if enabled)

▶️ Running Unit Tests

To execute frontend unit tests, run:

ng test


This command:

Runs all Jasmine test cases using Karma

Opens a browser window

Shows real-time test results in the terminal

10. Prerequisites

Node.js (v20+)

Angular CLI

Docker

Backend service running on port 8080


