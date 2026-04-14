package model;

import java.time.LocalDate;

public class Livro {

    // id, titulo, isbn, anoPublicacao, quantidadeDisponivel, autor
    private Long id;
    private String titulo;
    private String isbn;
    private Integer anoPublicacao;
    private Integer quantidadeDisponivel;
    private Autor autor;

    public Livro() {
    }

    public Livro(Long id, String titulo, String isbn, Integer anoPublicacao, Integer quantidadeDisponivel, Autor autor) {
        this.id = id;
        this.titulo = titulo;
        this.isbn = isbn;
        this.anoPublicacao = anoPublicacao;
        this.quantidadeDisponivel = quantidadeDisponivel;
        this.autor = autor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public Integer getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    public void setQuantidadeDisponivel(Integer quantidadeDisponivel) {
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public void emprestarLivro() {
        if(this.quantidadeDisponivel > 0) {
            this.quantidadeDisponivel--; //this.quantidadeDisponivel = this.quantidadeDisponivel - 1;
        }
    }

    @Override
    public String toString() {
        return "Livro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", isbn='" + isbn + '\'' +
                ", anoPublicacao=" + anoPublicacao +
                ", quantidadeDisponivel=" + quantidadeDisponivel +
                ", autor=" + autor +
                '}';
    }
}
