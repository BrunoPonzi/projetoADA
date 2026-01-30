
package br.com.projeto.model;

import br.com.projeto.DTO.FilmeRequestDTO;
import jakarta.persistence.*;

@Entity
public class Filme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private String duracao;

    private Double nota;

    private Integer anoLancamento;

    public Filme() {
    }

    public Filme(FilmeRequestDTO dto){
        this.nome = dto.getNome();
        this.duracao = dto.getDuracao();
        this.nota = dto.getNota();
        this.anoLancamento = dto.getAnoLancamento();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDuracao() {
        return duracao;
    }

    public void setDuracao(String duracao) {
        this.duracao = duracao;
    }

    public Double getNota() {
        return nota;
    }

    public void setNota(Double nota) {
        this.nota = nota;
    }

    public Integer getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(Integer anoLancamento) {
        this.anoLancamento = anoLancamento;
    }
}
