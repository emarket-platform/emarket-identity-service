package com.gmail.alexei28.emarket.identity.service.exception;

import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final String EMAIL_UNIQUE_CONSTRAINT = "uk_identity_users_email";

    // Обычный сценарий, когда existsByEmail() обнаружил существующий email.
    @ExceptionHandler(EmailAlreadyRegisteredException.class)
    public ResponseEntity<ProblemDetail> handleEmailAlreadyRegistered(EmailAlreadyRegisteredException exception) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                exception.getMessage()
        );
        problem.setTitle("Email already registered");
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(problem);
    }

    /*-
        Защита от конкурентных запросов, когда уникальное ограничение PostgreSQL сработало во время saveAndFlush()
        Важно: мы не перехватываем DataIntegrityViolationException внутри register().
        Исключение должно выйти за пределы транзакционного метода, чтобы Spring выполнил rollback.
        После этого его обработает @RestControllerAdvice.
        Убедись, что имя уникального ограничения в PostgreSQL действительно uk_identity_users_email.
    */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ProblemDetail> handleDataIntegrityViolation(DataIntegrityViolationException exception) {
        if (isEmailUniqueConstraintViolation(exception)) {
            ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                    HttpStatus.CONFLICT,
                    "An account with this email address already exists."
            );
            problem.setTitle("Email already registered");
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(problem);
        }
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "A database error occurred.");
        problem.setTitle("Internal Server Error");
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(problem);
    }

    private boolean isEmailUniqueConstraintViolation(Throwable exception) {
        Throwable cause = exception;
        while (cause != null) {
            if (cause instanceof ConstraintViolationException violation) {
                return EMAIL_UNIQUE_CONSTRAINT.equals(violation.getConstraintName());
            }
            cause = cause.getCause();
        }
        return false;
    }
}