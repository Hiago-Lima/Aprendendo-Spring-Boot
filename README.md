# aprendendo-spring

Projeto pessoal desenvolvido para estudo de Spring Boot, Spring Security, Spring Data JPA, JWT (JSON Web Token) e PostgreSQL, implementando uma API REST para gerenciamento de usuários com autenticação.

## Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 4.1.2**
  - Spring Web
  - Spring Data JPA
  - Spring Security
- **JJWT 0.13.0** (`jjwt-api`, `jjwt-impl`, `jjwt-jackson`)
- **PostgreSQL**
- **Lombok**
- **Maven** (com Maven Wrapper incluso)

## Pré-requisitos

- [JDK 21](https://adoptium.net/) ou superior
- [PostgreSQL](https://www.postgresql.org/) em execução
- Maven (opcional, pois o projeto inclui `mvnw` e `mvnw.cmd`)

## Configuração

1. Crie um banco de dados no PostgreSQL chamado `db-usuario`:

```sql
CREATE DATABASE "db-usuario";
```

2. Verifique as configurações em `src/main/resources/application.properties` e ajuste usuário/senha do PostgreSQL conforme o seu ambiente:

```properties
spring.application.name=aprendendo-spring

spring.datasource.url=jdbc:postgresql://localhost:5432/db-usuario
spring.datasource.username=postgres
spring.datasource.password=1234

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

server.port=8080
```

## Como Executar

No diretório raiz do projeto, execute:

**Windows (PowerShell / CMD):**
```powershell
.\mvnw.cmd spring-boot:run
```

**Linux / macOS:**
```bash
./mvnw spring-boot:run
```

A aplicação ficará disponível em `http://localhost:8080`.

## Estrutura do Projeto

```text
src/main/java/com/javateste/aprendendospring/
├── AprendendoSpringApplication.java
├── business/
│   └── UsuarioService.java              # Regras de negócio de usuário
├── controller/
│   ├── UsuarioController.java           # Endpoints REST (/usuario)
│   └── dtos/
│       └── UsuarioDTO.java              # DTO para login (email e senha)
└── infrastructure/
    ├── entity/
    │   ├── Usuario.java                 # Entidade Usuário (implementa UserDetails)
    │   ├── Endereco.java                # Entidade Endereço
    │   └── Telefone.java                # Entidade Telefone
    ├── exceptions/
    │   ├── ConflictException.java       # Exceção para conflitos (ex: e-mail já cadastrado)
    │   └── ResourceNotFoundException.java
    ├── repository/
    │   ├── UsuarioRepository.java
    │   ├── EnderecoRepository.java
    │   └── TelefoneRepository.java
    └── security/
        ├── JwtRequestFilter.java        # Filtro de validação do token JWT
        ├── JwtUtil.java                 # Geração e validação de tokens JWT
        ├── SecurityConfig.java          # Configuração de segurança stateless
        └── UserDetailsServiceImpl.java  # Carregamento de usuário para autenticação
```

## Autenticação e Segurança

- As senhas são criptografadas com **BCrypt** (`BCryptPasswordEncoder`) antes de serem persistidas.
- A API utiliza política de sessão **stateless** (`SessionCreationPolicy.STATELESS`).
- O token JWT gerado no login utiliza assinatura **HS256** e possui validade de **1 hora**.
- Endpoints protegidos exigem o cabeçalho:
  ```http
  Authorization: Bearer <seu-token-jwt>
  ```

## Endpoints da API

| Método | Rota | Autenticação | Descrição |
| :--- | :--- | :--- | :--- |
| `POST` | `/usuario` | Pública | Cadastra um novo usuário (com endereços e telefones) |
| `POST` | `/usuario/login` | Pública | Autentica o usuário e retorna o token JWT (`Bearer ...`) |
| `GET` | `/usuario?email={email}` | JWT obrigatório | Busca um usuário pelo e-mail |
| `DELETE` | `/usuario/{email}` | JWT obrigatório | Remove um usuário pelo e-mail |

### Exemplos de Requisição

#### Cadastrar usuário (`POST /usuario`)

```json
{
  "nome": "Maria Silva",
  "email": "maria@exemplo.com",
  "senha": "123456",
  "enderecos": [
    {
      "rua": "Rua das Flores",
      "numero": 100,
      "complemento": "Apto 12",
      "cidade": "São Paulo",
      "estado": "SP",
      "cep": "01001-000"
    }
  ],
  "telefones": [
    {
      "ddd": "11",
      "numero": "999999999"
    }
  ]
}
```

#### Login (`POST /usuario/login`)

```json
{
  "email": "maria@exemplo.com",
  "senha": "123456"
}
```

Resposta: string no formato `Bearer <token-jwt>`.
