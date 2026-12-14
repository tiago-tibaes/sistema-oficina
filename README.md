# Sistema de Oficina Mecânica

Sistema integrado de atendimento e execução de serviços para oficina mecânica, desenvolvido como parte do Tech Challenge da Pós-Graduação em Arquitetura de Software da FIAP.

## Tecnologias

- Java 21
- Spring Boot 3.4.3
- PostgreSQL 16
- Keycloak 26.0
- Docker & Docker Compose

## Executando o Projeto

### Com Docker (Recomendado)

```bash
docker-compose up -d
```

Serviços disponíveis:
- **API**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **Keycloak**: http://localhost:8180

### Desenvolvimento Local

```bash
# Inicia banco e Keycloak
docker-compose up -d db keycloak

# Executa a aplicação
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

> Para configuração completa, veja [docs/setup-inicial.md](docs/setup-inicial.md)

## Documentação

| Documento | Descrição |
|-----------|-----------|
| [Setup Inicial](docs/setup-inicial.md) | Configuração do ambiente, Keycloak e testes |
| [API Endpoints](docs/api-endpoints.md) | Documentação completa de todos os endpoints |
| [Arquitetura](docs/arquitetura.md) | Estrutura do projeto, DDD e banco de dados |
| [Relatório de Vulnerabilidades](docs/relatorio-vulnerabilidades.md) | Análise de segurança do código |

## Funcionalidades

- CRUD de Clientes, Veículos, Serviços, Peças e Insumos
- Controle de estoque com movimentações
- Ordens de Serviço com fluxo de 6 status
- Orçamentos com aprovação do cliente
- Monitoramento de tempo médio de execução
- Autenticação JWT via Keycloak
- Validação de CPF/CNPJ e placas de veículos

## Autenticação Rápida

```bash
# Obter token
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "admin", "password": "admin123"}'
```

## Licença

Este projeto foi desenvolvido para fins educacionais como parte do programa de pós-graduação da FIAP.
