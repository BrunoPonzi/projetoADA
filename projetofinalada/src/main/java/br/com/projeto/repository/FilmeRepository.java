
package br.com.projeto.repository;

import br.com.projeto.model.Filme;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class FilmeRepository implements PanacheRepository<Filme> {
    public boolean existsByNomeAndAno(String nome, Integer anoLancamento) {
        return find("lower(nome) = ?1 and anoLancamento = ?2", nome.toLowerCase(), anoLancamento).count() > 0;
    }
}
