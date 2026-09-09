package io.github.ojoseguilherme.resource.handler;

import java.time.OffsetDateTime;

import java.util.Set;

import io.github.ojoseguilherme.exception.ProblemDetail;
import io.github.ojoseguilherme.exception.ValidationError;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ConstraintViolationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {

    @Context
    UriInfo uriInfo;

    @Override
    public Response toResponse(ConstraintViolationException exception) {
        Set<ConstraintViolation<?>> violations = exception.getConstraintViolations();

        ProblemDetail problemDetail = new ProblemDetail();
        problemDetail.setType(uriInfo.getBaseUriBuilder().path("errors/validation-error").build().toString());
        problemDetail.setTitle("Erro de validação");
        problemDetail.setStatus(422);
        problemDetail.setDetail("Um ou mais campos não passaram na validação.");
        problemDetail.setInstance("/" + uriInfo.getPath());
        problemDetail.setTimestamp(OffsetDateTime.now().toString());
        problemDetail.setErrors(violations.stream()
                .map(violation -> new ValidationError(extractField(violation), violation.getMessage()))
                .toList());

        return Response.status(422)
                .type(MediaType.valueOf("application/problem+json"))
                .entity(problemDetail)
                .build();
    }

    private String extractField(ConstraintViolation<?> violation) {
        String field = null;

        for (var node : violation.getPropertyPath()) {
            if (node.getName() != null) {
                field = node.getName();
            }
        }

        if (field == null || field.isBlank()) {
            return "campo";
        }

        return field;
    }
}