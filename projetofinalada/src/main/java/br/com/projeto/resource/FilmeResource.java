package br.com.projeto.resource;

import br.com.projeto.DTO.FilmeRequestDTO;
import br.com.projeto.DTO.FilmeResponseDTO;
import br.com.projeto.service.FilmeService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/filmes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FilmeResource {

    @Inject
    FilmeService service;

    @GET
    @Path("/{id}")
    public FilmeResponseDTO listarPorId(@PathParam("id") Long id) {
        return service.buscarPorId(id);
    }

    @GET
    public Response listar(@QueryParam("pagina") @DefaultValue("0") int pagina,
                           @QueryParam("tamanho") @DefaultValue("10") int tamanho) {
        return Response.ok(service.listarTodos(pagina, tamanho)).build();
    }

    @POST
    public Response criar(@Valid FilmeRequestDTO dto) {
        return Response.status(Response.Status.CREATED)
                .entity(service.criar(dto))
                .build();
    }

    @PUT
    @Path("/{id}")
    public Response atualizar(@PathParam("id") Long id, @Valid FilmeRequestDTO dto) {
        return Response.ok(service.atualizar(id, dto)).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") Long id) {
        service.deletar(id);
        return Response.noContent().build();
    }

    @POST
    @Path("/import")
    public Response importar() {
        int qtd = service.importarDoJsonServer();
        return Response.ok("Importação realizada com sucesso. Total de filmes importados: " + qtd).build();
    }
}

