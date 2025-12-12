# 🎓 EduQuiz Backend

A Spring Boot REST API for an educational quiz platform where users can take quizzes, track scores, bookmark favorites, and leave comments/ratings.

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.6-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.x-blue)
![License](https://img.shields.io/badge/License-MIT-yellow)

---

## 📋 Table of Contents

- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Architecture](#-architecture)
- [Getting Started](#-getting-started)
- [API Documentation](#-api-documentation)
- [Database Schema](#-database-schema)
- [Security](#-security)
- [Project Structure](#-project-structure)
- [Design Patterns](#-design-patterns)

---

## ✨ Features

### For Users
- 🔐 **Authentication** - Register and login with JWT tokens
- 📝 **Take Quizzes** - Answer multiple-choice questions
- 📊 **Track Scores** - View personal score history and progress
- ⭐ **Bookmarks** - Save favorite quizzes
- 💬 **Comments** - Leave comments on quizzes
- ⭐ **Ratings** - Rate quizzes (1-5 stars)
- 🏆 **Leaderboard** - View top scores per quiz

### For Admins
- ➕ **Manage Quizzes** - Create, update, delete quizzes
- ❓ **Manage Questions** - Add/edit/remove questions with 4 options
- 📁 **Manage Categories** - Organize quizzes by category

---

## 🛠 Tech Stack

| Category | Technology |
|----------|------------|
| **Language** | Java 17 |
| **Framework** | Spring Boot 3.2.6 |
| **Security** | Spring Security + JWT |
| **Database** | MySQL 8.x |
| **ORM** | Spring Data JPA / Hibernate |
| **Documentation** | SpringDoc OpenAPI (Swagger) |
| **Build Tool** | Maven |

---

## 🏗 Architecture

The project follows a **layered architecture** based on the MVC pattern:

```
┌─────────────────────────────────────────────────────┐
│                    CLIENT                           │
└─────────────────────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────┐
│              CONTROLLER LAYER                       │
│         (REST endpoints, request handling)          │
└─────────────────────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────┐
│               SERVICE LAYER                         │
│            (Business logic)                         │
└─────────────────────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────┐
│              REPOSITORY LAYER                       │
│           (Data access with JPA)                    │
└─────────────────────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────┐
│                   DATABASE                          │
│                   (MySQL)                           │
└─────────────────────────────────────────────────────┘
```

---

## 🚀 Getting Started

### Prerequisites

- **Java 17** or higher
- **Maven 3.6+**
- **MySQL 8.x**

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/eduquiz-backend.git
   cd eduquiz-backend
   ```

2. **Create MySQL database**
   ```sql
   CREATE DATABASE eduquiz;
   CREATE USER 'eduquiz_user'@'localhost' IDENTIFIED BY 'eduquiz_pass';
   GRANT ALL PRIVILEGES ON eduquiz.* TO 'eduquiz_user'@'localhost';
   FLUSH PRIVILEGES;
   ```

3. **Configure application**
   
   Edit `src/main/resources/application.yml`:
   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/eduquiz?useSSL=false&serverTimezone=UTC
       username: eduquiz_user
       password: eduquiz_pass
     jpa:
       hibernate:
         ddl-auto: update
   
   eduquiz:
     jwt:
       secret: your-256-bit-secret-key-here
       expiration-ms: 86400000  # 24 hours
   ```

4. **Build and run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

5. **Access the API**
   - API Base URL: `http://localhost:8080/api`
   - Swagger UI: `http://localhost:8080/swagger-ui.html`

---

## 📖 API Documentation

### Authentication

| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| POST | `/api/auth/register` | Register new user | Public |
| POST | `/api/auth/login` | Login & get JWT token | Public |

### Quizzes

| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| GET | `/api/quizzes` | List all quizzes | Public |
| GET | `/api/quizzes?categoryId=1` | Filter by category | Public |
| GET | `/api/quizzes?difficulty=Easy` | Filter by difficulty | Public |
| GET | `/api/quizzes/{id}` | Get quiz with questions | Public |
| POST | `/api/quizzes` | Create quiz | Admin |
| PUT | `/api/quizzes/{id}` | Update quiz | Admin |
| DELETE | `/api/quizzes/{id}` | Delete quiz | Admin |

### Questions

| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| GET | `/api/quizzes/{quizId}/questions` | List questions | Public |
| POST | `/api/quizzes/{quizId}/questions` | Add question | Admin |
| PUT | `/api/quizzes/{quizId}/questions/{id}` | Update question | Admin |
| DELETE | `/api/quizzes/{quizId}/questions/{id}` | Delete question | Admin |

### Categories

| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| GET | `/api/categories` | List all categories | Public |
| POST | `/api/categories` | Create category | Admin |
| PUT | `/api/categories/{id}` | Update category | Admin |
| DELETE | `/api/categories/{id}` | Delete category | Admin |

### Scores

| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| POST | `/api/quizzes/{id}/play` | Submit answers & get score | User |
| GET | `/api/quizzes/{id}/top-scores` | Get leaderboard | Public |

### Comments & Ratings

| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| GET | `/api/quizzes/{id}/comments` | Get comments | Public |
| POST | `/api/quizzes/{id}/comments` | Add comment | User |
| GET | `/api/quizzes/{id}/rating` | Get rating summary | Public |
| POST | `/api/quizzes/{id}/rating` | Rate quiz (1-5) | User |

### Bookmarks

| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| POST | `/api/quizzes/{id}/bookmark` | Add to bookmarks | User |
| DELETE | `/api/quizzes/{id}/bookmark` | Remove bookmark | User |
| GET | `/api/users/{id}/bookmarks` | Get user bookmarks | User |

---

### Request/Response Examples

#### Register
```http
POST /api/auth/register
Content-Type: application/json

{
  "username": "john_doe",
  "email": "john@example.com",
  "password": "securePassword123"
}
```

#### Login
```http
POST /api/auth/login
Content-Type: application/json

{
  "email": "john@example.com",
  "password": "securePassword123"
}
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "user": {
    "id": 1,
    "username": "john_doe",
    "email": "john@example.com",
    "role": "USER"
  }
}
```

#### Create Quiz (Admin)
```http
POST /api/quizzes
Authorization: Bearer <token>
Content-Type: application/json

{
  "title": "French History Quiz",
  "categoryId": 2,
  "difficulty": "Medium"
}
```

#### Add Question (Admin)
```http
POST /api/quizzes/1/questions
Authorization: Bearer <token>
Content-Type: application/json

{
  "text": "When was the French Revolution?",
  "optionA": "1789",
  "optionB": "1889",
  "optionC": "1689",
  "optionD": "1589",
  "correctAnswer": "A",
  "explanation": "The French Revolution began in 1789 with the storming of the Bastille."
}
```

#### Play Quiz
```http
POST /api/quizzes/1/play
Authorization: Bearer <token>
Content-Type: application/json

{
  "answers": [
    {"questionId": 1, "answer": "A"},
    {"questionId": 2, "answer": "C"},
    {"questionId": 3, "answer": "B"}
  ]
}
```

Response:
```json
{
  "score": 2,
  "maxScore": 3,
  "percentage": 66.67,
  "details": [
    {"questionId": 1, "correct": true},
    {"questionId": 2, "correct": true},
    {"questionId": 3, "correct": false, "correctAnswer": "D"}
  ]
}
```

---

## 🗄 Database Schema

```
┌─────────────┐       ┌─────────────┐       ┌─────────────┐
│   users     │       │  categories │       │   quizzes   │
├─────────────┤       ├─────────────┤       ├─────────────┤
│ id          │       │ id          │       │ id          │
│ username    │       │ name        │       │ title       │
│ email       │       │ description │       │ category_id │──┐
│ password    │       └─────────────┘       │ difficulty  │  │
│ role        │              │              │ created_at  │  │
│ avatar_url  │              │ 1            └─────────────┘  │
│ score_total │              │                    │          │
│ level       │              ▼                    │ 1        │
│ created_at  │       ┌─────────────┐            │          │
└─────────────┘       │   quizzes   │◄───────────┘          │
       │              └─────────────┘                        │
       │                    │                                │
       │ 1                  │ 1                              │
       │                    ▼                                │
       │              ┌─────────────┐                        │
       │              │  questions  │                        │
       │              ├─────────────┤                        │
       │              │ id          │                        │
       │              │ quiz_id     │────────────────────────┘
       │              │ text        │
       │              │ option_a    │
       │              │ option_b    │
       │              │ option_c    │
       │              │ option_d    │
       │              │ correct_ans │
       │              │ explanation │
       │              └─────────────┘
       │
       │ *            ┌─────────────┐
       └─────────────►│ user_scores │
                      ├─────────────┤
                      │ id          │
                      │ user_id     │
                      │ quiz_id     │
                      │ score       │
                      │ max_score   │
                      │ percentage  │
                      │ created_at  │
                      └─────────────┘

Additional tables: comments, ratings, bookmarks
```

---

## 🔐 Security

### JWT Authentication Flow

```
1. User sends credentials to /api/auth/login
2. Server validates credentials
3. Server generates JWT token (valid 24h)
4. Client stores token
5. Client sends token in Authorization header for protected routes
6. Server validates token on each request
```

### Role-Based Access Control

| Role | Permissions |
|------|-------------|
| **PUBLIC** | View quizzes, categories, comments, ratings |
| **USER** | Play quizzes, submit scores, add comments/ratings/bookmarks |
| **ADMIN** | All USER permissions + Create/Update/Delete quizzes, questions, categories |

### Password Security
- Passwords are hashed using **BCrypt** before storage
- Never stored in plain text

---

## 📁 Project Structure

```
src/main/java/com/eduquiz/
│
├── EduQuizApplication.java      # Main entry point
│
├── config/
│   └── SecurityConfig.java      # Spring Security + JWT config
│
├── controller/                  # REST Controllers
│   ├── AuthController.java
│   ├── QuizController.java
│   ├── QuestionController.java
│   ├── CategoryController.java
│   ├── ScoreController.java
│   ├── BookmarkController.java
│   ├── QuizCommentController.java
│   └── QuizRatingController.java
│
├── service/                     # Business Logic
│   ├── QuizService.java
│   ├── QuestionService.java
│   ├── CategoryService.java
│   ├── BookmarkService.java
│   ├── CommentService.java
│   └── CustomUserDetailsService.java
│
├── repository/                  # Data Access (JPA)
│   ├── QuizRepository.java
│   ├── QuestionRepository.java
│   ├── UserRepository.java
│   ├── CategoryRepository.java
│   ├── UserScoreRepository.java
│   ├── BookmarkRepository.java
│   ├── CommentRepository.java
│   └── RatingRepository.java
│
├── model/                       # JPA Entities
│   ├── User.java
│   ├── Quiz.java
│   ├── Question.java
│   ├── Category.java
│   ├── UserScore.java
│   ├── Bookmark.java
│   ├── Comment.java
│   ├── Rating.java
│   ├── Role.java                # Enum
│   └── Difficulty.java          # Enum
│
├── dto/                         # Data Transfer Objects
│   ├── QuizRequest.java
│   ├── QuestionRequest.java
│   ├── BookmarkRequest.java
│   ├── CommentRequest.java
│   ├── RatingRequest.java
│   └── PlayQuizRequest.java
│
└── security/                    # Security Components
    ├── JwtUtil.java
    └── JwtAuthenticationFilter.java
```

---

## 🎨 Design Patterns

| Pattern | Where Used | Description |
|---------|------------|-------------|
| **Singleton** | `@Service`, `@Repository`, `@Controller` | One instance per bean |
| **Factory Method** | `@Bean` methods in `SecurityConfig` | Creates and returns objects |
| **Proxy** | JPA Repositories | Dynamic implementation at runtime |
| **Adapter** | `CustomUserDetailsService` | Adapts `User` to `UserDetails` |
| **DTO** | `dto/` package | Separates API contract from entities |
| **Repository** | `repository/` interfaces | Abstracts data access |
| **Dependency Injection** | Constructor injection everywhere | Loose coupling |

---

## 🧪 Testing

```bash
# Run all tests
mvn test

# Run with coverage
mvn test jacoco:report
```

---

## 📝 Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| `SPRING_DATASOURCE_URL` | Database URL | `jdbc:mysql://localhost:3306/eduquiz` |
| `SPRING_DATASOURCE_USERNAME` | DB username | `eduquiz_user` |
| `SPRING_DATASOURCE_PASSWORD` | DB password | `eduquiz_pass` |
| `JWT_SECRET` | JWT signing key | - |
| `JWT_EXPIRATION` | Token validity (ms) | `86400000` |

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit changes (`git commit -m 'Add amazing feature'`)
4. Push to branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

---

## 📄 License

This project is licensed under the MIT License.

---

## 👤 Author

**EduQuiz Team**

---

<p align="center">
  Made with ❤️ using Spring Boot
</p>
