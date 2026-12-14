# Arquitetura

## Visão Geral

O projeto segue os princípios de **Domain-Driven Design (DDD)** com uma arquitetura em camadas, organizada em bounded contexts.

## Estrutura de Diretórios

```
src/main/java/br/com/fiap/techchallenge/sistema_oficina/
├── config/              # Configurações (Security, etc)
├── shared/              # Classes compartilhadas (Exceptions, Converters)
├── auth/                # Módulo de Autenticação
│   ├── api/             # Controllers REST
│   └── application/     # Use Cases e DTOs
├── cadastro/            # Módulo de Cadastro
│   ├── clientes/        # Subdomínio de Clientes
│   │   ├── api/
│   │   ├── application/
│   │   ├── domain/
│   │   └── infra/
│   └── veiculos/        # Subdomínio de Veículos
│       ├── api/
│       ├── application/
│       ├── domain/
│       └── infra/
├── estoque/             # Módulo de Estoque (Peças e Insumos)
│   ├── api/
│   ├── application/
│   ├── domain/
│   └── infra/
├── servicos/            # Módulo de Serviços
│   ├── api/
│   ├── application/
│   ├── domain/
│   └── infra/
├── orcamento/           # Módulo de Orçamento
│   ├── api/
│   ├── application/
│   ├── domain/
│   └── infra/
└── ordemservico/        # Módulo de Ordens de Serviço
    ├── api/
    ├── application/
    ├── domain/
    └── infra/
```

## Camadas

### API Layer
- Controllers REST
- Exception Handlers
- Validação de entrada

### Application Layer
- Use Cases (casos de uso)
- DTOs (Data Transfer Objects)
- Converters

### Domain Layer
- Entidades e Agregados
- Value Objects
- Regras de negócio
- Interfaces de repositório

### Infrastructure Layer
- Implementação de repositórios
- Entidades JPA
- Configurações de persistência

## Bounded Contexts

| Context | Responsabilidade |
|---------|------------------|
| **Cadastro** | Gestão de clientes e veículos |
| **Estoque** | Controle de peças e insumos |
| **Serviços** | Catálogo de serviços oferecidos |
| **Orçamento** | Criação e aprovação de orçamentos |
| **Ordem de Serviço** | Fluxo completo de atendimento |
| **Auth** | Autenticação e autorização |

---

## Banco de Dados

### Escolha: PostgreSQL 16

**Justificativa:**

| Critério | Benefício |
|----------|-----------|
| **Robustez** | ACID compliant, ideal para dados transacionais |
| **UUID nativo** | Suporte nativo ao tipo UUID, usado como ID em todas as entidades |
| **JSON** | Suporte a campos JSONB para dados flexíveis |
| **Adoção** | Ampla adoção no mercado e excelente documentação |
| **Flyway** | Integração nativa para versionamento de schema |
| **Performance** | Excelente performance para operações de leitura e escrita |

### Migrações Flyway

As migrações estão em `src/main/resources/db/migration/`:

| Versão | Descrição |
|--------|-----------|
| V1 | Criação da tabela clientes |
| V2 | Adição de timestamps em clientes |
| V3 | Criação da tabela veiculos |
| V4 | Criação da tabela ordens_servico |
| V5 | Criação da tabela pecas |
| V6 | Criação da tabela insumos |
| V7 | Criação da tabela servicos |
| V8 | Criação da tabela movimentacoes_estoque |
| V9 | Adição de itens_ordem_servico |
| V10 | Criação das tabelas de orçamento |
| V11 | Adição de CNPJ em clientes |
| V12 | Padronização dos nomes de colunas de data |

### Diagrama ER Simplificado

```
┌─────────────┐       ┌─────────────┐
│   Cliente   │───────│   Veiculo   │
└─────────────┘       └─────────────┘
       │                     │
       └──────────┬──────────┘
                  │
           ┌──────▼──────┐
           │ OrdemServico │
           └──────────────┘
                  │
    ┌─────────────┼─────────────┐
    │             │             │
┌───▼───┐   ┌─────▼─────┐   ┌───▼───┐
│ Peca  │   │  Servico  │   │Insumo │
└───────┘   └───────────┘   └───────┘
    │                           │
    └───────────┬───────────────┘
                │
        ┌───────▼───────┐
        │  Movimentacao │
        │    Estoque    │
        └───────────────┘
```

---

## Segurança

### Autenticação

- **Keycloak** como Identity Provider
- **JWT** para autenticação stateless
- Tokens validados via OAuth2 Resource Server

### Autorização

- Baseada em roles: `admin` e `cliente`
- `@PreAuthorize` em todos os endpoints
- Configuração centralizada em `SecurityConfig`

### Validações

| Campo | Validação |
|-------|-----------|
| CPF | Validação de dígitos verificadores |
| CNPJ | Validação de dígitos verificadores |
| Placa | Formato brasileiro (ABC-1234 ou ABC1D23) |

---

## Tecnologias

| Tecnologia | Versão | Uso |
|------------|--------|-----|
| Java | 21 | Linguagem |
| Spring Boot | 3.4.3 | Framework |
| PostgreSQL | 16 | Banco de dados |
| Keycloak | 26.0 | Autenticação |
| Flyway | - | Migrações |
| JUnit 5 | - | Testes |
| JaCoCo | - | Cobertura de testes |
| Springdoc OpenAPI | - | Documentação API |
