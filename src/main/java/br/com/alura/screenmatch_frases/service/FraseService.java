package br.com.alura.screenmatch_frases.service;

import br.com.alura.screenmatch_frases.dto.FraseDTO;
import br.com.alura.screenmatch_frases.model.Frase;
import br.com.alura.screenmatch_frases.repository.FraseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service - Camada de serviço que contém a lógica de negócio
 * @Service - Marca a classe como um componente de serviço do Spring
 */
@Service
public class FraseService {

    @Autowired // Injeta automaticamente a dependência do repository
    private FraseRepository repository;

    /**
     * Busca uma frase aleatória no banco e converte para DTO
     * @return FraseDTO com os dados da frase
     */
    public FraseDTO obterFraseAleatoria() {
        Frase frase = repository.buscarFraseAleatoria();
        return new FraseDTO(
                frase.getTitulo(),
                frase.getFrase(),
                frase.getPersonagem(),
                frase.getPoster()
        );
    }
}
