# RampUp — AI RAG Onboarding & Training Assistant

**RampUp** is an original full-stack RAG onboarding and training assistant built with a **Java 21 + Spring Boot 3.4 backend** (`backend/`) and a **Google Stitch frontend** (`frontend/`) deployed live on **Vercel**.

## Structure
- `backend/` — Spring Boot 3.4 REST API (`KnowledgeController`, `KnowledgeBaseService`, `TextChunker`, `EmbeddingService`, OpenAPI/Swagger, JUnit 5 tests)
- `frontend/` — Alabaster + Deep Plum + Electric Violet + Teal web portal (`index.html`, `sources.html`, `chat.html`, `quizzes.html`, `app.js`)
- `docker-compose.yml` — Containerized backend startup

## Quick Start
```bash
# Backend
cd backend && mvn spring-boot:run

# Frontend
cd frontend && npx serve .
```
