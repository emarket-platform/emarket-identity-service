# emarket-identity-service
Регистрация, аутентификация, OAuth2/OIDC, JWT, роли и безопасность учётных записей.
Identity Service отвечает за проверку email/password и выдачу токенов.

### Общая схема emarket
```text
    emarket-web
        |
        v
    emarket-api-gateway
        |
        v
    emarket-bff-web
        |
        v
    emarket-identity-service
        |
        v
    IdentityRegistrationController
        |
        v
    RegistrationService
        |
        +-- PasswordHashService
        |
        +-- VerificationService
        |
        +-- OutboxService
        |
        v
    PostgreSQL
```

## Внутренний контракт, а не публичный контракт для браузера.

Нельзя оставлять /internal/** открытым.

```text
    POST /internal/v1/auth/authenticate
    Content-Type: application/json
```

##  Request (e.g):
```json
    {
      "email": "alex@example.com",
      "password": "StrongPassword123!"
    }
```
## Успешный внутренний ответ:
```json
{
  "userId": "8d3e7c7a-5a7d-4c9d-9e2f-123456789abc",
  "accessToken": "eyJhbGciOiJSUzI1NiIs...",
  "refreshToken": "random-opaque-token",
  "tokenType": "Bearer",
  "accessTokenExpiresAt": "2026-11-29T14:00:00Z"
}
```    
## Успешный login:
```bash
curl -i -X POST \
  http://localhost:8083/internal/v1/identity/authenticate \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "email": "alex@example.com",
    "password": "StrongPassword123!"
  }'
```

## Неправильный пароль:
```bash
curl -i -X POST \
  http://localhost:8083/internal/v1/identity/authenticate \
  -H "Content-Type: application/json" \
  -d '{
    "email": "alex@example.com",
    "password": "WrongPassword123!"
  }'
```
Ожидается 401 Unauthorized, а счётчик неудачных попыток должен увеличиться в БД.


## Registration endpoint
```text
POST http://localhost:8083/internal/v1/identity/registrations
Content-Type: application/json
```

### 1. Успешный запрос (Correct request)
```bash
curl -i -X POST \
  http://localhost:8083/internal/v1/identity/registrations \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "email": "alex@example.com",
    "password": "StrongPassword123!"
  }'
```
Ожидаемый ответ:
202 Accepted

```text
HTTP/1.1 202 Accepted
Content-Type: application/json
```
```json
{
  "message": "If registration can be completed, you will receive an email with further instructions."
}
```
### 2. Некорректный email
```bash
curl -i -X POST \
  http://localhost:8083/internal/v1/identity/registrations \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "email": "invalid-email",
    "password": "StrongPassword123!"
  }'
```

Ожидаемый ответ:
400 Bad Request

### 3. Слишком короткий пароль
```bash
curl -i -X POST \
  http://localhost:8083/internal/v1/identity/registrations \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "email": "alex@example.com",
    "password": "12345"
  }'
```
Ожидаемый ответ: 400 Bad Request.

Причина: @Size(min = 12, max = 128).

### 4. Отсутствует email
```bash
curl -i -X POST \
  http://localhost:8083/internal/v1/identity/registrations \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "password": "StrongPassword123!"
  }'
```
Ожидаемый ответ: 400 Bad Request.

Причина: @NotBlank и отсутствие обязательного поля.

### Пример ответа при существующем email
409 Conflict
```text
HTTP/1.1 409 Conflict
Content-Type: application/problem+json
```

```json
{
  "type": "about:blank",
  "title": "Email already registered",
  "status": 409,
  "detail": "An account with this email address already exists."
}
```

### Проверка через curl
```json
curl -i -X POST \
  http://localhost:8083/internal/v1/identity/registrations \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "email": "alex@example.com",
    "password": "StrongPassword123!"
  }'
```
Если пользователь с таким email уже существует, получишь 409 Conflict.