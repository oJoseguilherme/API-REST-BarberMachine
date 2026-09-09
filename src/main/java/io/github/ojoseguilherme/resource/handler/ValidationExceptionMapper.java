package io.github.ojoseguilherme.resource.handler;

import java.time.OffsetDateTime;
import java.util.List;

import io.github.ojoseguilherme.exception.ProblemDetail;
import io.github.ojoseguilherme.exception.ValidationError;
import io.github.ojoseguilherme.exception.ValidationException;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ValidationExceptionMapper implements ExceptionMapper<ValidationException> {

    @Context
    UriInfo uriInfo;

    @Override
    public Response toResponse(ValidationException exception) {
        ProblemDetail problemDetails = new ProblemDetail(
                exception.getType(),
                exception.getTitle(),
                exception.getStatus(),
                exception.getMessage(),
                uriInfo.getRequestUri().toString(),
                OffsetDateTime.now().toString(),
                List.of(new ValidationError(exception.getField(), exception.getMessage())));

        return Response
                .status(exception.getStatus())
                .type(MediaType.valueOf("application/problem+json"))
                .entity(problemDetails)
                .build();
    }
}