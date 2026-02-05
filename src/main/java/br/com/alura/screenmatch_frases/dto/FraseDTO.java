package br.com.alura.screenmatch_frases.dto;

/**
 * DTO (Data Transfer Object) para transferir dados de frases para o front-end
 * Record - Classe imutável do Java que gera automaticamente:
 *   - Construtor com todos os parâmetros
 *   - Getters para todos os campos
 *   - equals(), hashCode() e toString()
 */
public record FraseDTO(
        String titulo,
        String frase,
        String personagem,
        String poster
) {
}
