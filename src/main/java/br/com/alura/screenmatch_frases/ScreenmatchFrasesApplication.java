package br.com.alura.screenmatch_frases;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal da aplicação Spring Boot
 * @SpringBootApplication - Anotação que combina:
 *   - @Configuration: Define a classe como fonte de configurações
 *   - @EnableAutoConfiguration: Habilita configuração automática do Spring
 *   - @ComponentScan: Escaneia componentes no pacote e subpacotes
 */
@SpringBootApplication
public class ScreenmatchFrasesApplication {

    public static void main(String[] args) {
        SpringApplication.run(ScreenmatchFrasesApplication.class, args);
    }
}
