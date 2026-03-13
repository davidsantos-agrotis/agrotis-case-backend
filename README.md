# 🌾 Agrotis Safras API — Teste Prático Backend Java

API REST para gerenciamento de safras agrícolas, desenvolvida em Spring Boot.

---

## 📋 Requisitos

| Requisito | Versão mínima |
|-----------|---------------|
| Java JDK  | 17            |
| Maven     | 3.8+          |

> Não é necessário banco de dados externo. A aplicação utiliza **H2 in-memory** configurado automaticamente.

---

## 🚀 Como executar

```bash
# 1. Compile o projeto
mvn clean install

# 2. Execute a aplicação
mvn spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

Console H2: `http://localhost:8080/h2-console`  
(JDBC URL: `jdbc:h2:mem:agrotisdb`, usuário: `sa`, senha: ` `)

---

## 📡 Endpoints disponíveis

| Método | Endpoint                | Descrição                        |
|--------|-------------------------|----------------------------------|
| GET    | `/api/safras`           | Lista todas as safras            |
| GET    | `/api/safras/{id}`      | Busca uma safra pelo ID          |
| POST   | `/api/safras`           | Cadastra uma nova safra          |
| PUT    | `/api/safras/{id}`      | Atualiza uma safra existente     |
| DELETE | `/api/safras/{id}`      | Remove uma safra                 |
| GET    | `/api/safras/filtrar`   | Filtra safras por data           |

### Exemplo de payload (POST/PUT)

```json
{
  "name": "Soja 2024",
  "cropType": "Soja",
  "area": 320.5,
  "expectedYield": 58.0,
  "startDate": "2024-10-01",
  "endDate": "2025-02-28"
}
```

---

## 📝 Estórias do Product Owner

As estórias abaixo foram registradas pelo time de produto com base em relatos de usuários e problemas observados em ambiente de produção. O candidato deve analisar o código, identificar a causa raiz de cada problema e realizar as correções necessárias.

---

### 📌 Estória 1 — A aplicação não sobe

> **Como** membro do time de DevOps,  
> **quero** que a aplicação inicialize corretamente após o build,  
> **para que** o ambiente de produção esteja disponível para os usuários.

**Problema relatado:**  
Após o build e execução da aplicação, ela encerra imediatamente com um erro de inicialização do Spring. O log indica uma falha na injeção de dependência. Nenhum endpoint está acessível.

**Critério de aceite:** A aplicação deve inicializar completamente sem erros e todos os endpoints devem responder normalmente.

---

### 📌 Estória 2 — Busca de safra por ID retorna erro interno ao não encontrar registro

> **Como** usuário do sistema,  
> **quero** receber uma resposta adequada quando busco uma safra que não existe,  
> **para que** eu entenda que o registro não foi encontrado e não que houve uma falha no sistema.

**Problema relatado:**  
Ao buscar uma safra com um ID que não existe no banco de dados, a API retorna HTTP 500 com uma mensagem genérica de erro interno, em vez de um HTTP 404 indicando que o recurso não foi localizado. Isso confunde os consumidores da API.

**Critério de aceite:** A API deve retornar HTTP 404 com uma mensagem clara quando a safra não for encontrada.

---

### 📌 Estória 3 — Listagem de safras retorna erro inesperado

> **Como** agrônomo,  
> **quero** visualizar a lista completa de safras cadastradas,  
> **para que** eu possa acompanhar o planejamento da temporada.

**Problema relatado:**  
Ao acessar o endpoint de listagem de safras, a API retorna HTTP 500. O erro ocorre mesmo quando há safras cadastradas no banco. A mensagem de erro menciona algo relacionado a "sessão" e "inicialização".

**Critério de aceite:** O endpoint de listagem deve retornar todas as safras cadastradas com seus dados (incluindo insumos), sem erros.

---

### 📌 Estória 4 — Alteração de safra não persiste os dados

> **Como** gerente de produção,  
> **quero** atualizar as informações de uma safra já cadastrada,  
> **para que** os dados reflitam as mudanças no planejamento da safra.

**Problema relatado:**  
Ao enviar uma requisição de atualização (PUT) para uma safra existente, a API retorna HTTP 200 com sucesso, mas ao buscar a safra novamente, os dados ainda estão com os valores anteriores. A alteração não é salva no banco de dados.

**Critério de aceite:** Após uma atualização bem-sucedida (HTTP 200), os novos dados devem ser persistidos e retornados em consultas subsequentes.

---

### 📌 Estória 5 — Cadastro de safra apresenta comportamento inconsistente com o banco de dados

> **Como** operador do sistema,  
> **quero** que o cadastro de uma safra seja completamente revertido em caso de falha,  
> **para que** o banco de dados nunca fique em um estado inconsistente.

**Problema relatado:**  
Ao cadastrar uma nova safra, a API retorna erro HTTP 500 (falha no serviço de notificação). Porém, ao verificar o banco de dados, a safra foi persistida mesmo assim. O comportamento esperado é que, em caso de qualquer falha durante o processo de cadastro, nenhuma alteração deva ser salva no banco de dados.

**Critério de aceite:** Se qualquer etapa do cadastro falhar, a transação deve ser completamente revertida. Nenhum dado parcial deve ser salvo.

---

### 📌 Estória 6 — Filtro por data falha de forma intermitente em produção

> **Como** analista de dados,  
> **quero** filtrar safras por data de início de forma confiável,  
> **para que** eu possa gerar relatórios precisos por período.

**Problema relatado:**  
O endpoint de filtro por data funciona corretamente em ambiente de desenvolvimento, mas em produção apresenta falhas e resultados incorretos de forma intermitente, especialmente em horários de pico com alto volume de requisições simultâneas. O problema não é reproduzível com uma única requisição isolada.

**Critério de aceite:** O endpoint de filtro por data deve retornar resultados corretos e consistentes independentemente do número de requisições simultâneas.

---

## 🏗️ Estrutura do projeto

```
agrotis-test/
├── src/main/java/com/agrotis/safras/
│   ├── SafrasApplication.java
│   ├── controller/
│   │   ├── SafraController.java
│   │   └── SafraRequest.java
│   ├── domain/
│   │   ├── Safra.java
│   │   └── Insumo.java
│   ├── repository/
│   │   └── SafraRepository.java
│   └── service/
│       ├── SafraService.java
│       └── NotificationService.java
└── src/main/resources/
    └── application.properties
```
