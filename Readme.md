# Algo Lens Coding Platform

Algo Lens is a full-stack coding platform designed for solving programming problems, running submissions, and reviewing code quality in a clean LeetCode-style workspace.

## Overview

The platform combines problem-solving, code execution, submissions, and post-solution quality analysis in one workflow. It is built to give users both correctness feedback and code-quality feedback, making it useful for interview prep, DSA practice, and structured coding improvement.

## Features

- Problem list with structured coding challenges
- Dedicated problem workspace with description, examples, constraints, and public test cases
- Monaco-based code editor with multi-language support
- Run and submit workflow for code execution
- Accepted / wrong-answer style submission feedback
- Code quality scoring after successful submission
- Metrics such as readability, naming, convention, indentation, and maintainability
- Copy, reset, and focus mode editor controls
- Resizable workspace panels for problem view, editor, and result console
- Modern UI built for an interview-practice experience

## Tech Stack

### Frontend

- React
- React Router
- TanStack Query
- Monaco Editor
- Tailwind CSS
- Lucide React
- React Hot Toast

### Backend

- Spring Boot
- Spring Data JPA
- MySQL
- REST APIs
- JWT authentication (if enabled in deployment)

### Code Execution and Analysis

- Submission execution service
- Problem-specific wrapper generation for supported languages
- Code quality evaluation service for accepted solutions

## Core Modules

### 1. Problem Management

Users can browse problems and open a detailed workspace for each challenge. Each problem can include a title, description, examples, constraints, starter code, function signature, and test cases.

### 2. Coding Workspace

The workspace is the central part of Algo Lens. It includes:

- Left panel for description and test cases
- Center editor powered by Monaco
- Bottom panel for execution result and code quality report
- Language selector
- Run & Submit action
- Editor utilities such as copy, reset, and fullscreen/focus mode

### 3. Submission System

When a user submits code, the backend prepares the solution for execution, evaluates it against expected outputs, and returns a result such as Accepted or Wrong Answer.

### 4. Code Quality Review

After an accepted submission, the platform can generate a code-quality review. This helps users move beyond correctness and improve code style and maintainability.

Typical quality dimensions include:

- Readability
- Naming
- Convention
- Indentation
- Maintainability
- Strengths, issues, and suggestions

## Project Structure

```text
algo-lens/
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   └── App.jsx
│   └── package.json
├── backend/
│   ├── src/main/java/
│   │   ├── controller/
│   │   ├── service/
│   │   ├── repository/
│   │   ├── entity/
│   │   └── dto/
│   └── pom.xml
└── README.md
```

## How It Works

1. The user opens a coding problem.
2. Starter code is loaded into the Monaco editor.
3. The user writes a solution in the selected language.
4. The solution is submitted through the backend.
5. The backend executes and judges the submission.
6. The result is displayed in the output panel.
7. If the solution is accepted, a code quality review can also be shown.

## Installation

### Prerequisites

- Node.js and npm
- Java 17+ 
- Maven
- MySQL

### Frontend Setup

```bash
cd frontend
npm install
npm run dev
```

### Backend Setup

```bash
cd backend
mvn spring-boot:run
```

### Database Setup

Create a MySQL database and configure credentials in the Spring Boot configuration file.

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/algolens
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

## Environment Configuration

Depending on deployment, the backend may require API keys or execution-service credentials for code execution and code-quality analysis. These secrets should always be stored in environment variables or secure configuration files and must never be exposed in frontend code.

## API Examples

### Submit Code

```http
POST /submissions/submit/{problemId}
Content-Type: application/json

{
  "code": "public class Solution { }",
  "language": "java"
}
```

### Check Code Quality

```http
POST /code-quality/score
Content-Type: application/json

{
  "code": "public class Solution { }",
  "language": "java",
  "problemId": 1
}
```

## Use Cases

- Data structures and algorithms practice
- Interview preparation
- Classroom coding assignments
- Code review training
- Full-stack portfolio project

## Future Improvements

- Contest mode
- Custom test case execution
- User profiles and progress dashboards
- Saved submissions history
- Discussion section per problem
- AI-assisted hints
- Ranking and streak systems

## Why Algo Lens

Algo Lens is designed not just to check whether code works, but also to show how well it is written. That combination makes it stronger than a basic judge-only platform and more useful as a learning product.

## License

This project can be released under the MIT License or another license chosen by the maintainer.
