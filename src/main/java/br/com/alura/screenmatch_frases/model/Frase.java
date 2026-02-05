package br.com.alura.screenmatch_frases.model;

import jakarta.persistence.*;

/**
 * Entidade JPA que representa uma frase de série/filme no banco de dados
 * @Entity - Marca a classe como uma entidade JPA
 * @Table - Define o nome da tabela no banco
 */
@Entity
@Table(name = "frases")
public class Frase {

    @Id // Define o campo como chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto incremento gerenciado pelo banco
    private Long id;

    private String titulo; // Título da série/filme
    private String frase; // A frase propriamente dita
    private String personagem; // Personagem que disse a frase
    private String poster; // URL do poster da série/filme

    // Construtor padrão necessário para o JPA
    public Frase() {
    }

    // Getters e Setters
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

    public String getFrase() {
        return frase;
    }

    public void setFrase(String frase) {
        this.frase = frase;
    }

    public String getPersonagem() {
        return personagem;
    }

    public void setPersonagem(String personagem) {
        this.personagem = personagem;
    }

    public String getPoster() {
        return poster;
    }

    public void setPoster(String poster) {
        this.poster = poster;
    }
}
