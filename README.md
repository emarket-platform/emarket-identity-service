# emarket-identity-service
Регистрация, аутентификация, OAuth2/OIDC, JWT, роли и безопасность учётных записей.
Identity Service отвечает за проверку email/password и выдачу токенов.


## Внутренний контракт, а не публичный контракт для браузера.

Нельзя оставлять /internal/** открытым.

```text
    POST /internal/v1/auth/authenticate
    Content-Type: application/json
```

##  Request (e.g):
```json
    {
      "email": "alexei@example.com",
      "password": "MyStrongPassword123!"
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
