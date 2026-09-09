package io.github.ojoseguilherme.exception;

public class ValidationException extends RuntimeException {

    private final int status;
    private final String type;
    private final String title;
    private final String field;

    public ValidationException(String detail) {
        this(detail, "campo");
    }

    public ValidationException(String detail, String field) {
        this(detail, 422, "http://localhost:8080/errors/validation-error", "Erro de validacao", field);
    }

    public ValidationException(String detail, int status, String type, String title, String field) {
        super(detail);
        this.status = status;
        this.type = type;
        this.title = title;
        this.field = field;
    }

    public int getStatus() {
        return status;
    }

    public String getType() {
        return type;
    }

    public String getTitle() {
        return title;
    }

    public String getField() {
        return field;
    }
}