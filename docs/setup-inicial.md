# Setup Inicial

Guia completo para configurar e executar o projeto localmente.

## Pré-requisitos

- Docker e Docker Compose
- Java 21 (para desenvolvimento local)
- Maven 3.8+

## Executando com Docker Compose (Recomendado)

1. Clone o repositório
2. Execute o comando:

```bash
docker-compose up -d
```

Isso irá iniciar:
- **PostgreSQL** na porta 5432
- **Keycloak** na porta 8180
- **Aplicação** na porta 8080

## Desenvolvimento Local

1. Realize o download da imagem da aplicação JAVA:

```bash
Para ambiente DEV:
docker pull webstuff/dev_sistema_oficina_api_jdk21:1
```

2. Inicie apenas o banco de dados e Keycloak:

```bash
docker-compose up -d db keycloak
```

2. Execute a aplicação:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

## Configuração do Keycloak

### Acessando o Console Administrativo

1. Acesse http://localhost:8180
2. Faça login com as credenciais:
   - **Usuário**: admin
   - **Senha**: admin

### Importar Configuração Pronta

1. No console do Keycloak, clique em **Create Realm**
2. Clique em **Browse** e selecione o arquivo `keycloak/realm-export-example.json`
3. Clique em **Create**

Isso criará:
- Realm `sistema-oficina`
- Roles: `admin`, `cliente`
- Cliente: `sistema-oficina-api`
- Usuários de exemplo:
  - `admin` / `admin123` (role: admin)
  - `cliente1` / `cliente123` (role: cliente)

**Importante**: Após importar, você precisa configurar o `client_secret`:
1. Acesse **Clients** > **sistema-oficina-api**
2. Vá para a aba **Credentials**
3. Copie o **Client Secret** ou gere um novo
4. Garanta que o **Client Secret** esteja configurado no arquivo `application.yml`

## Autenticação JWT

### Endpoint de Login

```bash
# Login via API
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "admin", "password": "admin123"}'

# Extrair token
TOKEN=$(curl -s -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "admin", "password": "admin123"}' \
  | jq -r '.access_token')

# Usar nas requisições
curl -X GET http://localhost:8080/api/clientes \
  -H "Authorization: Bearer ${TOKEN}"
```

## Profiles de Execução

| Profile | Descrição |
|---------|-----------|
| dev | Desenvolvimento local com PostgreSQL |
| prod | Produção (usado no Docker Compose) |
| test | Testes (H2 in-memory) |

## Testes

### Executar todos os testes

```bash
./mvnw test
```

### Executar testes com cobertura

```bash
./mvnw verify
```

O relatório de cobertura será gerado em `target/site/jacoco/index.html`.

### Cobertura Atual

- **568 testes** implementados
- **80%+ de cobertura** nos domínios críticos
