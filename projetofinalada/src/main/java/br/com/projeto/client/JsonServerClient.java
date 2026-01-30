package br.com.projeto.client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import java.util.List;

@RegisterRestClient(configKey = "json-server-api")
public interface JsonServerClient {

    @GET
    @Path("/filmes") // Endpoint do json-server
    List<FilmeExterno> getFilmes();

    // Classe auxiliar para mapear o JSON externo
    class FilmeExterno {
        public String nome;
        public String duracao;
        public Double nota;
        public Integer anoLancamento;
    }
}
