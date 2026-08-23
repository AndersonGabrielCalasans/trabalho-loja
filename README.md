# Projeto Loja

API REST desenvolvida para a disciplina de **Desenvolvimento Web Back-End**, utilizando Java e Spring Boot.

O projeto simula o sistema de uma pequena loja chamada **Baozi Store**, especializada na venda de pão chinês (baozi).

A API permite o gerenciamento básico de:

- Clientes
- Produtos
- Pedidos

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- REST API
- JSON

## Arquitetura

O projeto utiliza o padrão **MVC (Model-View-Controller)**, organizado nas seguintes camadas:

```text
src/main/java/com/baozi/store
│
├── controller
│   ├── ClienteController
│   ├── ProdutoController
│   └── PedidoController
│
├── model
│   ├── Cliente
│   ├── Produto
│   └── Pedido
│
├── repository
│   ├── ClienteRepository
│   ├── ProdutoRepository
│   └── PedidoRepository
│
└── service
    ├── ClienteService
    ├── ProdutoService
    └── PedidoService
```

### Fluxo da aplicação

```text
Cliente HTTP
     ↓
Controller
     ↓
Service
     ↓
Repository
     ↓
JPA / Hibernate
     ↓
Banco de Dados H2
```

## Entidades

### Cliente

| Campo | Tipo |
|---|---|
| id | Long |
| nome | String |
| clienteDesde | LocalDate |

### Produto

| Campo | Tipo |
|---|---|
| id | Long |
| nome | String |
| preco | BigDecimal |
| estoque | Boolean |

### Pedido

| Campo      | Tipo       |
|------------|------------|
| id         | Long       |
| cliente    | Cliente    |
| produto    | Produto    |
| quantidade | Integer    |
| total      | BigDeciaml |

A entidade `Pedido` possui relacionamentos `@ManyToOne` com `Cliente` e `Produto`.

## Endpoints

### Clientes

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/clientes` | Cadastrar cliente |
| GET | `/clientes` | Listar clientes |
| GET | `/clientes/{id}` | Consultar cliente por ID |
| DELETE | `/clientes/{id}` | Excluir cliente |

### Produtos

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/produtos` | Cadastrar produto |
| GET | `/produtos` | Listar produtos |
| GET | `/produtos/{id}` | Consultar produto por ID |
| DELETE | `/produtos/{id}` | Excluir produto |

### Pedidos

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/pedidos` | Registrar pedido |
| GET | `/pedidos` | Listar pedidos |
| GET | `/pedidos/{id}` | Consultar pedido por ID |
| DELETE | `/pedidos/{id}` | Excluir pedido |

## Banco de dados

O projeto utiliza o **H2 Database** como banco de dados relacional.

A configuração está localizada em:

```text
src/main/resources/application.properties
```

A console do H2 pode ser acessada em:

```text
http://localhost:8080/h2-console
```

## Como executar

### Pré-requisitos

- Java 21
- Maven

### Maven Wrapper

No Windows:

```bash
mvnw.cmd spring-boot:run
```

Linux/macOS:

```bash
./mvnw spring-boot:run
```

Após iniciar a aplicação:

```text
http://localhost:8080
```

## Testes

Os endpoints da API serão testados utilizando o **Postman**.

Serão realizados testes de:

- Cadastro de clientes
- Cadastro de produtos
- Cadastro de pedidos
- Listagem das entidades
- Consulta por ID
- Exclusão de registros

## Objetivo acadêmico

Este projeto foi desenvolvido para aplicar conceitos de:

- Desenvolvimento de APIs REST;
- Arquitetura MVC;
- Spring Boot;
- Spring Data JPA;
- Mapeamento objeto-relacional;
- Relacionamento entre entidades;
- Persistência em banco de dados relacional;
- Operações CRUD;
- Testes de APIs REST utilizando Postman.

## Autor

**Nome:** Anderson Gabriel Peixoto de Lima Calasans  
**RU:** 4591724

## Disciplina

**Desenvolvimento Web Back-End**
