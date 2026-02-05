# 📚 README - Aulas do Desafio ScreenMatch Frases

## 🎯 Objetivo do Projeto

Criar uma API REST que fornece frases aleatórias de séries e filmes para consumo de uma aplicação front-end.

---

## 🏗️ Estrutura do Projeto Criada

```
screenmatch-frases/
├── src/
│   └── main/
│       ├── java/
│       │   └── br/com/alura/screenmatch_frases/
│       │       ├── ScreenmatchFrasesApplication.java  (Classe principal)
│       │       ├── model/
│       │       │   └── Frase.java                     (Entidade JPA)
│       │       ├── dto/
│       │       │   └── FraseDTO.java                  (Data Transfer Object)
│       │       ├── repository/
│       │       │   └── FraseRepository.java           (Acesso ao banco)
│       │       ├── service/
│       │       │   └── FraseService.java              (Lógica de negócio)
│       │       └── controller/
│       │           ├── FraseController.java           (Endpoints REST)
│       │           └── CorsConfiguration.java         (Configuração CORS)
│       └── resources/
│           └── application.properties                 (Configurações)
└── pom.xml                                            (Dependências Maven)
```

---

## 📦 Dependências Utilizadas (pom.xml)

### 1. **Spring Boot Starter Web**
- **Função**: Criar APIs REST
- **Inclui**: Spring MVC, Tomcat embutido, Jackson (JSON)

### 2. **Spring Boot Starter Data JPA**
- **Função**: Persistência de dados com JPA/Hibernate
- **Facilita**: Mapeamento objeto-relacional, queries automáticas

### 3. **PostgreSQL Driver**
- **Função**: Driver JDBC para conectar ao PostgreSQL
- **Necessário**: Para comunicação com o banco de dados
- **SUBSTITUÍDO POR**: H2 Database (banco em memória para desenvolvimento)

### 4. **Spring Boot DevTools**
- **Função**: Reinicialização automática durante desenvolvimento
- **Benefício**: Aumenta produtividade no desenvolvimento

---

## 🗂️ Camadas da Aplicação

### 1️⃣ **Model (Entidade)**
**Arquivo**: `Frase.java`

```java
@Entity - Marca como entidade JPA
@Table - Define nome da tabela
@Id - Chave primária
@GeneratedValue - Auto incremento
```

**Atributos**:
- `id`: Identificador único
- `titulo`: Nome da série/filme
- `frase`: Citação
- `personagem`: Quem disse
- `poster`: URL da imagem

---

### 2️⃣ **DTO (Data Transfer Object)**
**Arquivo**: `FraseDTO.java`

- Usa **Record** do Java (imutável)
- Transfere apenas dados necessários ao front-end
- Não expõe o ID da entidade

---

### 3️⃣ **Repository (Acesso a Dados)**
**Arquivo**: `FraseRepository.java`

```java
extends JpaRepository<Frase, Long>
```

**Métodos automáticos**: save, findAll, findById, delete, etc.

**Query customizada**:
```java
@Query("SELECT f FROM Frase f ORDER BY function('RANDOM') LIMIT 1")
```
- Busca uma frase aleatória usando função RANDOM do PostgreSQL

---

### 4️⃣ **Service (Lógica de Negócio)**
**Arquivo**: `FraseService.java`

- Contém regras de negócio
- Converte entidade `Frase` para `FraseDTO`
- Isola o controller da camada de dados

---

### 5️⃣ **Controller (Endpoints REST)**
**Arquivo**: `FraseController.java`

**Endpoint criado**:
```
GET http://localhost:8080/series/frases
```

**Anotações**:
- `@RestController`: Retorna JSON automaticamente
- `@RequestMapping("/series")`: Caminho base
- `@GetMapping("/frases")`: Endpoint específico

---

### 6️⃣ **Configuração CORS**
**Arquivo**: `CorsConfiguration.java`

**Problema**: Navegadores bloqueiam requisições entre origens diferentes (ex: front-end na porta 5500, back-end na 8080)

**Solução**: Configurar CORS para permitir requisições do front-end

```java
allowedOrigins("*") - Permite qualquer origem
allowedMethods(...) - Permite métodos HTTP
```

---

## ⚙️ Configurações (application.properties)

### Conexão com PostgreSQL
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/screenmatch_frases
spring.datasource.username=postgres
spring.datasource.password=postgres
```

### Hibernate/JPA
```properties
spring.jpa.show-sql=true              # Mostra SQL no console
spring.jpa.hibernate.ddl-auto=none    # Não altera o schema
```

---

## 🗄️ Configuração do Banco de Dados H2

### ✅ Banco em Memória - Automático!

O H2 é um banco de dados em memória que:
- **Não precisa instalar nada**
- **Cria a tabela automaticamente** baseado na entidade `Frase.java`
- **Popula os dados automaticamente** através do arquivo `data.sql`
- **Reinicia a cada execução** (dados são perdidos ao parar a aplicação)

### Como funciona:

1. **Ao iniciar a aplicação**:
   - Spring Boot detecta a dependência H2
   - Cria o banco em memória
   - Hibernate cria a tabela `frases` baseado na entidade
   - Executa o arquivo `data.sql` para popular os dados

2. **Console H2** (opcional para visualizar dados):
   - URL: `http://localhost:8080/h2-console`
   - JDBC URL: `jdbc:h2:mem:screenmatch_frases`
   - Username: `sa`
   - Password: (deixar em branco)

### Arquivos importantes:

**application.properties**:
```properties
spring.jpa.hibernate.ddl-auto=update  # Cria tabelas automaticamente
spring.jpa.defer-datasource-initialization=true  # Executa data.sql após criar tabelas
```

**data.sql**: Contém os 10 INSERTs com frases de séries e filmes

---

## 🚀 Como Executar

### 1. Pré-requisitos
- Java 17+
- Maven
- **Nenhum banco de dados externo necessário!** (H2 em memória)

### 2. Executar a aplicação
```bash
mvn spring-boot:run
```

Ou executar a classe `ScreenmatchFrasesApplication.java` pela IDE

### 3. Testar o endpoint
Abrir no navegador ou Postman:
```
http://localhost:8080/series/frases
```

**Resposta esperada (JSON)**:
```json
{
  "titulo": "Breaking Bad",
  "frase": "I am the one who knocks!",
  "personagem": "Walter White",
  "poster": "https://..."
}
```

---

## 🔗 Integração com Front-end

O front-end está na pasta:
```
C:\1. Guilherme\00. Dataprev\0000. projeto conta\cursoSpringboot\2. java-screenmatch-web-desafio
```

### Para executar o front-end:
1. Abrir o arquivo `index.html` com Live Server (VS Code)
2. O front-end fará requisições para `http://localhost:8080/series/frases`
3. A cada clique no botão, uma nova frase aleatória será exibida

---

## 🎓 Conceitos Aplicados

### ✅ Spring Boot
- Configuração automática
- Injeção de dependências (@Autowired)
- Componentes (@Service, @RestController, @Repository)

### ✅ Spring Data JPA
- Mapeamento objeto-relacional
- Queries JPQL customizadas
- Repositories com métodos prontos

### ✅ API REST
- Endpoints HTTP
- Serialização JSON automática
- Verbos HTTP (GET)

### ✅ Arquitetura em Camadas
- **Controller**: Recebe requisições
- **Service**: Processa lógica de negócio
- **Repository**: Acessa dados
- **Model**: Representa entidades
- **DTO**: Transfere dados

### ✅ CORS
- Permite comunicação entre front-end e back-end em portas diferentes

---

## 🐛 Possíveis Erros e Soluções

### Erro: "Unable to connect to database"
**Solução**: Verificar se PostgreSQL está rodando e credenciais estão corretas

### Erro: "Table 'frases' doesn't exist"
**Solução**: Executar o script SQL para criar a tabela

### Erro: CORS bloqueando requisições
**Solução**: Verificar se `CorsConfiguration.java` está configurado corretamente

### Erro: "Port 8080 already in use"
**Solução**: Alterar a porta no `application.properties`:
```properties
server.port=8081
```

---

## 📝 Próximos Passos (Melhorias)

- [ ] Adicionar tratamento de exceções
- [ ] Criar endpoint para buscar frases por série
- [ ] Adicionar paginação
- [ ] Implementar cache para melhorar performance
- [ ] Adicionar testes unitários e de integração
- [ ] Documentar API com Swagger/OpenAPI

---

## 🎉 Conclusão

Projeto completo e funcional! Todos os arquivos foram criados seguindo as boas práticas do Spring Boot e arquitetura em camadas. A aplicação está pronta para ser executada e integrada com o front-end.

**Bom desafio! 🚀**
