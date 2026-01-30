package br.com.projeto.DTO;

import br.com.projeto.model.Filme;

public class FilmeResponseDTO {
    private Long id;
    private String nome;
    private String duracao;
    private Double nota;
    private Integer anoLancamento;

    public FilmeResponseDTO() {}

    public FilmeResponseDTO(Filme filme) {
        this.id = filme.getId();
        this.nome = filme.getNome();
        this.duracao = filme.getDuracao();
        this.nota = filme.getNota();
        this.anoLancamento = filme.getAnoLancamento();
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
