# Dicionário de Linguagem Ubíqua

Glossário de termos do domínio do Sistema de Oficina Mecânica, organizado por Contexto Delimitado (Bounded Context).

---

## Cadastro de Clientes

| Termo | Definição |
|-------|-----------|
| **Cliente** | Pessoa física ou jurídica que solicita serviços na oficina |
| **CPF** | Cadastro de Pessoa Física - documento de identificação de pessoa física (11 dígitos) |
| **CNPJ** | Cadastro Nacional de Pessoa Jurídica - documento de identificação de empresa (14 dígitos) |
| **Email** | Endereço eletrônico para contato com o cliente |
| **Telefone** | Número de telefone para contato com o cliente |

---

## Cadastro de Veículos

| Termo | Definição |
|-------|-----------|
| **Veículo** | Automóvel do cliente que será atendido na oficina |
| **Placa** | Identificação única do veículo no padrão Mercosul ou antigo |
| **Marca** | Fabricante do veículo (ex: Fiat, Volkswagen, Toyota) |
| **Modelo** | Nome comercial do veículo (ex: Uno, Gol, Corolla) |
| **Ano** | Ano de fabricação do veículo |

---

## Ordem de Serviço

| Termo | Definição |
|-------|-----------|
| **Ordem de Serviço (OS)** | Documento que registra o atendimento de um veículo na oficina |
| **Item da OS** | Serviço, peça ou insumo incluído na ordem de serviço |
| **Status da OS** | Estado atual da ordem de serviço no fluxo de atendimento |
| **Recebida** | Status inicial - OS foi criada e registrada no sistema |
| **Em Diagnóstico** | Veículo está sendo avaliado pelo mecânico |
| **Aguardando Aprovação** | Orçamento enviado, aguardando resposta do cliente |
| **Em Execução** | Serviço está sendo realizado |
| **Finalizada** | Serviço foi concluído |
| **Entregue** | Veículo foi devolvido ao cliente |
| **Tempo de Execução** | Duração entre início e fim da execução do serviço |
| **Valor Total** | Soma dos valores de todos os itens da OS |

---

## Orçamento

| Termo | Definição |
|-------|-----------|
| **Orçamento** | Proposta de preço enviada ao cliente para aprovação |
| **Item do Orçamento** | Serviço, peça ou insumo incluído no orçamento com seu valor |
| **Status do Orçamento** | Estado atual do orçamento no fluxo de aprovação |
| **Rascunho** | Orçamento em elaboração, ainda não enviado |
| **Enviado** | Orçamento enviado ao cliente, aguardando resposta |
| **Aprovado** | Cliente autorizou a execução dos serviços |
| **Rejeitado** | Cliente não autorizou a execução dos serviços |
| **Expirado** | Prazo de validade do orçamento venceu sem resposta |
| **Cancelado** | Orçamento foi cancelado pela oficina |
| **Autorização** | Registro da decisão do cliente (aprovação ou rejeição) |
| **Validade** | Prazo em dias para o cliente responder ao orçamento |

---

## Estoque

| Termo | Definição |
|-------|-----------|
| **Estoque** | Controle de quantidade disponível de peças e insumos |
| **Quantidade em Estoque** | Número de unidades disponíveis de um item |
| **Estoque Mínimo** | Quantidade mínima que deve ser mantida em estoque |
| **Movimentação** | Registro de entrada ou saída de itens do estoque |
| **Entrada** | Movimentação que aumenta a quantidade em estoque |
| **Saída** | Movimentação que diminui a quantidade em estoque |

### Peças

| Termo | Definição |
|-------|-----------|
| **Peça** | Componente físico utilizado na manutenção do veículo |
| **Código** | Identificador único da peça (código de barras ou interno) |
| **Categoria** | Classificação da peça (ex: Motor, Suspensão, Freios) |
| **Garantia por KM** | Quilometragem máxima coberta pela garantia da peça |
| **Garantia por Tempo** | Período em meses coberto pela garantia da peça |
| **Compatibilidade** | Modelos de veículos compatíveis com a peça |

### Insumos

| Termo | Definição |
|-------|-----------|
| **Insumo** | Material de consumo utilizado nos serviços (ex: óleo, fluidos) |
| **Viscosidade** | Classificação de fluidez do óleo (ex: 5W30, 10W40) |
| **Tipo Base** | Composição do insumo (Mineral, Semi-Sintético, Sintético) |
| **Especificação** | Normas técnicas que o insumo atende (ex: API SN, ACEA) |

---

## Serviços

| Termo | Definição |
|-------|-----------|
| **Serviço** | Trabalho realizado pela oficina no veículo |
| **Nome do Serviço** | Identificação do serviço (ex: Troca de Óleo, Alinhamento) |
| **Categoria** | Classificação do serviço (ex: Manutenção Preventiva, Reparos) |
| **Preço** | Valor cobrado pelo serviço |
| **Tempo Estimado** | Duração prevista para execução do serviço em minutos |
| **Descrição** | Detalhamento do que está incluído no serviço |

---

## Autenticação

| Termo | Definição |
|-------|-----------|
| **Usuário** | Pessoa que acessa o sistema (funcionário ou cliente) |
| **Token JWT** | Credencial de acesso gerada após autenticação |
| **Realm** | Domínio de autenticação no Keycloak |
| **Role** | Papel do usuário que define suas permissões (admin, cliente) |

---

## Termos Gerais

| Termo | Definição |
|-------|-----------|
| **Oficina** | Estabelecimento que realiza manutenção de veículos |
| **Mecânico** | Profissional que executa os serviços nos veículos |
| **Atendimento** | Processo completo desde a recepção até a entrega do veículo |
| **Diagnóstico** | Avaliação do veículo para identificar problemas e necessidades |
| **Manutenção Preventiva** | Serviços realizados para evitar problemas futuros |
| **Manutenção Corretiva** | Serviços realizados para corrigir problemas existentes |
