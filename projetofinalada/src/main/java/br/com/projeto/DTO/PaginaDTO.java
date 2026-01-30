package br.com.projeto.DTO;

import java.util.List;

public class PaginaDTO<T> {
    private int totalPaginas;
    private long totalElementos;
    private int quantidadeItensPorPagina;
    private int pagina;
    private List<T> itens;

    public PaginaDTO(int totalPaginas, long totalElementos, int quantidadeItensPorPagina, int pagina, List<T> itens) {
        this.totalPaginas = totalPaginas;
        this.totalElementos = totalElementos;
        this.quantidadeItensPorPagina = quantidadeItensPorPagina;
        this.pagina = pagina;
        this.itens = itens;
    }

    public int getTotalPaginas() {
        return totalPaginas;
    }

    public void setTotalPaginas(int totalPaginas) {
        this.totalPaginas = totalPaginas;
    }

    public long getTotalElementos() {
        return totalElementos;
    }

    public void setTotalElementos(long totalElementos) {
        this.totalElementos = totalElementos;
    }

    public int getQuantidadeItensPorPagina() {
        return quantidadeItensPorPagina;
    }

    public void setQuantidadeItensPorPagina(int quantidadeItensPorPagina) {
        this.quantidadeItensPorPagina = quantidadeItensPorPagina;
    }

    public int getPagina() {
        return pagina;
    }

    public void setPagina(int pagina) {
        this.pagina = pagina;
    }

    public List<T> getItens() {
        return itens;
    }

    public void setItens(List<T> itens) {
        this.itens = itens;
    }
}
