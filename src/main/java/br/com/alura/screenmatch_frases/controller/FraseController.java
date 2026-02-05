package br.com.alura.screenmatch_frases.controller;

import br.com.alura.screenmatch_frases.dto.FraseDTO;
import br.com.alura.screenmatch_frases.service.FraseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller REST para expor endpoints da API
 * @RestController - Combina @Controller e @ResponseBody (retorna JSON automaticamente)
 * @RequestMapping - Define o caminho base para todos os endpoints deste controller
 */
@RestController
@RequestMapping("/series")
public class FraseController {

    @Autowired // Injeta automaticamente a dependência do service
    private FraseService service;

    /**
     * Endpoint GET que retorna uma frase aleatória
     * URL: http://localhost:8080/series/frases
     * @return FraseDTO em formato JSON
     */
    @GetMapping("/frases")
    public FraseDTO obterFraseAleatoria() {
        return service.obterFraseAleatoria();
    }
}
