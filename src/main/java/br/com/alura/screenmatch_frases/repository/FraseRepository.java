package br.com.alura.screenmatch_frases.repository;

import br.com.alura.screenmatch_frases.model.Frase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Repository para acesso aos dados de Frase no banco
 * JpaRepository - Interface do Spring Data JPA que fornece métodos CRUD prontos
 * 
 * @Query - Define uma consulta JPQL customizada
 * function('RANDOM') - Chama a função RANDOM do PostgreSQL
 * LIMIT 1 - Retorna apenas um registro
 */
public interface FraseRepository extends JpaRepository<Frase, Long> {

    @Query("SELECT f FROM Frase f ORDER BY function('RANDOM') LIMIT 1")
    Frase buscarFraseAleatoria();
}
