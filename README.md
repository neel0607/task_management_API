# Task Management API

### 🚀 How to Run
1. Clone this repo
2. Configure database in `application.properties`
   - For H2 (in-memory DB):  
     ```
     spring.datasource.url=jdbc:h2:mem:testdb
     spring.h2.console.enabled=true
     ```
3. Run the project:  
   `mvn spring-boot:run`
4. Visit Swagger (if added) or use Postman to test APIs.

---

### 🧠 API Endpoints
#### Tasks
| Method | Endpoint | Description |
|--------|-----------|-------------|
| POST | `/api/tasks` | Create a new task |
| GET | `/api/tasks` | Get all tasks |
| GET | `/api/tasks?status=TODO` | Filter by status |
| GET | `/api/tasks?tag=urgent` | Filter by tag |
| GET | `/api/tasks/{id}` | Get task by ID |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |

#### Users
| Method | Endpoint | Description |
|--------|-----------|-------------|
| POST | `/api/users` | Create user |
| GET | `/api/users/{userId}/tasks` | Get all tasks for user |

#### Comments
| Method | Endpoint | Description |
|--------|-----------|-------------|
| POST | `/api/tasks/{taskId}/comments` | Add comment |
| GET | `/api/tasks/{taskId}/comments` | Get comments for a task |

#### Tags
| Method | Endpoint | Description |
|--------|-----------|-------------|
| POST | `/api/tags` | Create tag |
| POST | `/api/tasks/{taskId}/tags/{tagId}` | Assign tag |
| DELETE | `/api/tasks/{taskId}/tags/{tagId}` | Remove tag |

---

### 🧩 Relationships
- **User (1) → (N) Tasks**
- **Task (1) → (N) Comments**
- **Task (N) ↔ (N) Tags**
- **Task (1) → (1) TaskMetadata** *(optional)*

---

### 🧰 Tech Stack
Java • Spring Boot • Spring Data JPA • H2/MySQL • REST APIs
