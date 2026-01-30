package br.com.projeto.exception;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class AplicacaoException implements ExceptionMapper<WebApplicationException> {
    @Override
    public Response toResponse(WebApplicationException exception) {
        return Response.status(Response.Status.CONFLICT)
                .entity(new ErrorResponse("Erro de Aplicação", exception.getMessage()))
                .build();
    }
    public record ErrorResponse(String titulo, String detalhe) {}
}
