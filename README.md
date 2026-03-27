# Social Snap

Production-ready mini social media app built with React + Vite, Tailwind CSS, Spring Boot, JWT security, MySQL, Docker, and GitHub Actions.

## Project Structure

```text
social-media-app/
|-- backend/
|   |-- Dockerfile
|   |-- pom.xml
|   `-- src/
|       |-- main/java/com/socialmedia/app/
|       |   |-- config/
|       |   |-- controller/
|       |   |-- dto/
|       |   |-- entity/
|       |   |-- exception/
|       |   |-- repository/
|       |   |-- security/
|       |   `-- service/
|       |-- main/resources/application.properties
|       `-- test/java/com/socialmedia/app/SocialMediaApplicationTests.java
|-- frontend/
|   |-- Dockerfile
|   |-- nginx.conf
|   |-- package.json
|   |-- tailwind.config.js
|   |-- vite.config.js
|   `-- src/
|       |-- components/
|       |-- context/
|       |-- layouts/
|       |-- pages/
|       |-- services/
|       `-- utils/
|-- .github/workflows/ci.yml
|-- docker-compose.yml
|-- .env.example
`-- docs/database-schema.md
```

## Demo Login

A demo user is created automatically when the backend starts.

- Email: `demo@example.com`
- Password: `password123`
- Username: `demo_user`
- Full name: `Demo User`

You can change or disable the seeded account with these environment variables:
- `APP_DEMO_USER_ENABLED`
- `APP_DEMO_USER_USERNAME`
- `APP_DEMO_USER_EMAIL`
- `APP_DEMO_USER_PASSWORD`
- `APP_DEMO_USER_FULL_NAME`
- `APP_DEMO_USER_BIO`
- `APP_DEMO_USER_PROFILE_PICTURE_URL`

## API Highlights
- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/users/me`
- `PUT /api/users/me`
- `POST /api/users/{userId}/follow`
- `POST /api/users/{userId}/unfollow`
- `GET /api/users/search?query=jane`
- `POST /api/posts`
- `GET /api/posts/feed?page=0&size=10`
- `POST /api/posts/{postId}/like`
- `POST /api/posts/{postId}/unlike`
- `POST /api/posts/{postId}/comments`
- `GET /api/messages`
- `GET /api/messages/{userId}`
- `POST /api/messages`
- `GET /api/notifications`

## Local Setup

### 1. Environment
- Copy `.env.example` to `.env`.
- Adjust MySQL credentials, JWT secret, or demo-user settings if needed.
- Copy `frontend/.env.example` to `frontend/.env` for local frontend-only runs.

### 2. Run with Docker
```bash
docker compose --env-file .env up --build
```

App URLs:
- Frontend: `http://localhost:3000`
- Backend API: `http://localhost:8080/api`
- MySQL: `localhost:3306`

### 3. Run Without Docker
Backend:
```bash
cd backend
mvn spring-boot:run
```

Frontend:
```bash
cd frontend
npm install
npm run dev
```

## Notes
- Uploaded post/profile images are stored on the backend filesystem and exposed under `/uploads/**`.
- JWT authentication is stateless and enforced by a custom Spring Security filter.
- Feed supports pagination through Spring Data `Page`.
