# hg-email

A small, stateless Spring Boot service that sends verification emails for Hirogi Games. It has no database of its own — `hg-users` owns user data and calls this service whenever it needs an email sent.

## What it does

Exposes a single endpoint that takes a recipient, username, and a verification link, and sends a plain-text email via SMTP.

## Endpoints

### `POST /api/email/verification`

Request body:

```json
{
  "username": "player1",
  "to": "player1@example.com",
  "verificationLink": "http://localhost:8080/api/users/verify?token=..."
}
```

Response: `202 Accepted` with an empty body once the email has been handed off to the SMTP server.

## Configuration

All SMTP settings are read from environment variables (see `src/main/resources/application.yml`):

| Variable | Default | Description |
|---|---|---|
| `MAIL_HOST` | `smtp.gmail.com` | SMTP server host |
| `MAIL_PORT` | `587` | SMTP server port |
| `MAIL_USERNAME` | *(empty)* | SMTP auth username |
| `MAIL_PASSWORD` | *(empty)* | SMTP auth password (for Gmail, use an [app password](https://myaccount.google.com/apppasswords), not your normal password) |
| `MAIL_FROM` | `no-reply@hirogigames.com` | The "From" address on outgoing emails |

Nothing will actually send until `MAIL_USERNAME`/`MAIL_PASSWORD` point at a real SMTP account.

## Running locally

```bash
MAIL_USERNAME=you@gmail.com MAIL_PASSWORD=your-app-password ./gradlew bootRun
```

The service listens on port `8081` by default.

## Stack

Spring Boot 3.4, Gradle, `spring-boot-starter-mail`, Java 17.
