# 🚀 Kaiburr Task Manager API - Task 1
 
A Spring Boot and MongoDB based REST API that allows users to safely manage and execute shell commands.  
Developed as part of the Kaiburr Assessment – Task 1 (2025) by Bharathi J.

---

## ✨ Features

- Create, update, and delete tasks  
- Search tasks by name  
- Execute shell commands securely with OS detection (Windows/Linux)  
- Store execution history (time, output, and status)  
- RESTful API design with validation and exception handling  
- Dockerized MongoDB setup  
- CORS enabled for frontend usage  

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-------------|
| Backend | Java 17, Spring Boot 3 |
| Database | MongoDB |
| Build Tool | Maven |
| Container | Docker & Docker Compose |
| Validation | Jakarta Validation |
| Logging | Lombok + SLF4J |

---

## 📁 Project Structure

```
kaiburr-task1-backend-Bharathi-J/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── kaibur/
│       │           └── taskmanager/
│       │               ├── TaskManagerApplication.java
│       │               ├── controller/
│       │               │   └── TaskController.java
│       │               ├── service/
│       │               │   └── TaskService.java
│       │               ├── model/
│       │               │   ├── Task.java
│       │               │   └── TaskExecution.java
│       │               ├── repository/
│       │               │   └── TaskRepository.java
│       │               └── exception/
│       │                   ├── ErrorResponse.java
│       │                   ├── GlobalExceptionHandler.java
│       │                   ├── ResourceNotFoundException.java
│       │                   └── UnsafeCommandException.java
│       └── resources/
│           └── application.properties
├── .gitignore
├── docker-compose.yaml
├── Dockerfile
├── pom.xml
└── README.md
```

---

## 🚀 Setup and Installation

### Step 1: Clone Repository

```bash
git clone https://github.com/jbharathi599/kaiburr-task1-backend-Bharathi-J.git
cd kaiburr-task1-backend-Bharathi-J
```

---

### Step 2: Run MongoDB via Docker 🐳

```bash
docker-compose up -d
```

---

### Step 3: Build and Run the Application ▶️

```bash
mvn clean package
cd target
java -jar task-manager-0.0.1-SNAPSHOT.jar
```

---

### Step 4: Access the API 🌐

- API Base URL → http://localhost:8080/api/tasks
- MongoDB → localhost:27017 (Database: kaiburr_taskmanager)

---

## 🔌 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/tasks | Get all tasks |
| GET | /api/tasks/{id} | Get a specific task |
| GET | /api/tasks/search?name={term} | Search tasks by name |
| PUT | /api/tasks | Create a new task |
| PUT | /api/tasks/{id} | Update an existing task |
| DELETE | /api/tasks/{id} | Delete a task |
| PUT | /api/tasks/{id}/execute | Execute a task command |

---

## 📝 Example: Create Task

### Request

```json
{
  "name": "Print Hello World",
  "owner": "Bharathi J",
  "command": "echo Hello World!"
}
```

### Response

```json
{
  "id": "68f0d8269bae1865fd30ec06",
  "name": "Print Hello World",
  "owner": "Bharathi J",
  "command": "echo Hello World!",
  "taskExecutions": []
}
```

---

## ⚡ Example: Execute Task

### Request

```
PUT /api/tasks/68f0d8269bae1865fd30ec06/execute
```

### Response

```json
{
  "id": "68f0d8269bae1865fd30ec06",
  "name": "Print Hello World",
  "owner": "Bharathi J",
  "command": "echo Hello World!",
  "taskExecutions": [
    {
      "startTime": "2025-10-16T11:34:28.591+00:00",
      "endTime": "2025-10-16T11:34:28.612+00:00",
      "output": "Hello World!"
    }
  ]
}
```

---

## ⚠️ Error Handling

All errors return a structured JSON response:

```json
{
  "timestamp": "2025-10-16T11:32:07.052+00:00",
  "status": 400,
  "error": "Unsafe Command",
  "message": "Command 'cmd' is not allowed. Allowed commands: [pwd, date, whoami, hostname, echo, cat, ls, uptime]",
  "path": "/api/tasks"
}
```

---

## 👨‍💻 Author

**Name:** Bharathi J  
**Project:** Kaiburr Assessment - Task 1  
**Date:** October 2025  
**GitHub:** https://github.com/jbharathi599

---

## 📄 License

This project is part of the Kaiburr Assessment.  
For questions or issues, please contact the author.

---

Built with Spring Boot and MongoDB for the Kaiburr Assessment 2025.