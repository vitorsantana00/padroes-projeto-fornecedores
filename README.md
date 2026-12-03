# Padrões de Projeto com Spring: Cadastro de Fornecedores

API REST para cadastrar fornecedores. Você informa só o CEP e o endereço completo é preenchido automaticamente pela API [ViaCEP](https://viacep.com.br).

Projeto feito para o desafio de **Padrões de Projeto** da DIO.

## Padrões de projeto usados

| Padrão | Onde está | Como funciona |
|---|---|---|
| **Singleton** | `@Service`, `@RestController`, repositórios + `@Autowired` | O Spring cria uma única instância de cada bean e reutiliza em toda a aplicação. |
| **Strategy** | `FornecedorService` (interface) e `FornecedorServiceImpl` | O controller depende só da interface. A implementação pode ser trocada sem alterar o controller. |
| **Facade** | `FornecedorServiceImpl` | Oferece métodos simples (`inserir`, `atualizar`...) e esconde a integração com o banco (Spring Data JPA + H2) e com a API ViaCEP (OpenFeign). |

## Tecnologias

- Java 17
- Spring Boot 3 (Web, Data JPA)
- Spring Cloud OpenFeign
- H2 (banco em memória)
- Swagger / OpenAPI (springdoc)

## Como rodar

Pré-requisitos: JDK 17+ e Maven.

```bash
mvn spring-boot:run
```

- Swagger: http://localhost:8080/swagger-ui.html
- Console do H2: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:fornecedores`, usuário `sa`, senha vazia)

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| GET | `/fornecedores` | Lista todos |
| GET | `/fornecedores/{id}` | Busca por id |
| POST | `/fornecedores` | Cadastra |
| PUT | `/fornecedores/{id}` | Atualiza |
| DELETE | `/fornecedores/{id}` | Remove |

Exemplo de corpo para POST/PUT:

```json
{
  "nome": "Distribuidora Exemplo",
  "cnpj": "12.345.678/0001-90",
  "telefone": "(11) 99999-0000",
  "endereco": { "cep": "01001000" }
}
```
