
package br.com.projeto.service;

import br.com.projeto.client.JsonServerClient;
import br.com.projeto.DTO.FilmeRequestDTO;
import br.com.projeto.DTO.FilmeResponseDTO;
import br.com.projeto.DTO.PaginaDTO;
import br.com.projeto.model.Filme;
import br.com.projeto.repository.FilmeRepository;
import io.quarkus.cache.CacheInvalidateAll;
import io.quarkus.cache.CacheResult;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.panache.common.Page;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class FilmeService {

    @Inject
    @RestClient
    JsonServerClient jsonServerClient;

    @Inject
    FilmeRepository repo;

    @Transactional
    public FilmeResponseDTO buscarPorId(Long id) {
        Filme filme = repo.findById(id);

        if (filme == null) {
            throw new WebApplicationException("Filme não encontrado", 404);
        }

        return new FilmeResponseDTO(filme);
    }

    @Transactional
    @CacheResult(cacheName = "filmes-cache")
    public PaginaDTO<FilmeResponseDTO> listarTodos(int pagina, int tamanho) {
        PanacheQuery<Filme> query = repo.findAll().page(Page.of(pagina, tamanho));

        List<FilmeResponseDTO> list = query.list().stream()
                .map(FilmeResponseDTO::new)
                .collect(Collectors.toList());

        return new PaginaDTO<>(query.pageCount(), query.count(), tamanho, pagina, list);
    }

    @Transactional
    @CacheInvalidateAll(cacheName = "filmes-cache")
    public FilmeResponseDTO criar(FilmeRequestDTO dto) {
        if (repo.existsByNomeAndAno(dto.getNome(), dto.getAnoLancamento())) {
            throw new WebApplicationException("Filme já está cadastrado", 409);
        }

        Filme filme = new Filme(dto);

        repo.persist(filme);
        return new FilmeResponseDTO(filme);
    }

    @Transactional
    @CacheInvalidateAll(cacheName = "filmes-cache")
    public FilmeResponseDTO atualizar(Long id, FilmeRequestDTO dto) {
        Filme filme = repo.findById(id);
        if (filme == null) {
            throw new WebApplicationException("Filme não encontrado", 404);
        }

        filme.setNome(dto.getNome());
        filme.setDuracao(dto.getDuracao());
        filme.setNota(dto.getNota());
        filme.setAnoLancamento(dto.getAnoLancamento());

        return new FilmeResponseDTO(filme);
    }

    @Transactional
    @CacheInvalidateAll(cacheName = "filmes-cache")
    public void deletar(Long id) {
        boolean deletado = repo.deleteById(id);
        if (!deletado) {
            throw new WebApplicationException("Filme não encontrado", 404);
        }
    }

    @Transactional
    @CacheInvalidateAll(cacheName = "filmes-cache")
    public int importarDoJsonServer() {
        List<JsonServerClient.FilmeExterno> externos = jsonServerClient.getFilmes();

        List<Filme> novosFilmes = externos.stream().map(e -> {
            Filme f = new Filme();
            f.setNome(e.nome);
            f.setDuracao(e.duracao);
            f.setNota(e.nota);
            f.setAnoLancamento(e.anoLancamento);
            return f;
        }).toList();

        repo.persist(novosFilmes);
        return novosFilmes.size();
    }
}
