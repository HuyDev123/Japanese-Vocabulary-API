# Japanese Vocabulary API

## Description
A simple Spring Boot REST API for managing Japanese vocabulary.

## Tech Stack
- Java 17/21
- Spring Boot
- Spring Web
- Postman

## Features
- Get all vocabularies
- Get vocabulary by id
- Create vocabulary
- Update vocabulary
- Delete vocabulary
- Search by keyword
- Filter by JLPT level
- Mark vocabulary as learned

## API Endpoints
GET    /api/vocabularies
GET    /api/vocabularies/{id}
POST   /api/vocabularies
PUT    /api/vocabularies/{id}
DELETE /api/vocabularies/{id}
GET    /api/vocabularies/search?keyword=...
GET    /api/vocabularies/level/{level}
PATCH  /api/vocabularies/{id}/learned
