# 🏨 Hotel Nebula API

API RESTful desenvolvida para o gerenciamento de um hotel, cobrindo desde o cadastro de hóspedes e quartos até reservas, hospedagens, serviços e o dashboard financeiro.

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Kotlin
- **Framework:** Spring Boot (v3.3.5)
- **Banco de Dados:** MongoDB (via Spring Data MongoDB)
- **Gerenciador de Dependências:** Gradle
- **Java:** JDK 17

---

## 🚀 Como Executar o Projeto

1. Certifique-se de que o MongoDB está rodando e acessível (localmente ou via MongoDB Atlas).
2. Verifique se as configurações de conexão no arquivo `src/main/resources/application.properties` estão corretas:
   ```properties
   spring.data.mongodb.uri=sua_uri_do_mongo_aqui
   server.port=8083
   ```
3. No terminal, na raiz do projeto, execute:
   ```bash
   ./gradlew bootRun
   ```
   *A API estará disponível em `http://localhost:8083` (ou na porta configurada).*

---

## ⚠️ Aviso Importante sobre os IDs

Os IDs dos documentos neste projeto estão mapeados como **String** no MongoDB (exemplo: `"ObjectId('hsp001')"`). 
Portanto, **todas as rotas que exigem um ID na URL devem receber uma String**. 

*Nota: Ao testar no Insomnia ou Postman, se a URL contiver caracteres especiais como parênteses `()` e aspas `'`, use a codificação de URL (URL Encode) para evitar erros de rota.*
*Exemplo: `GET /hospedes/ObjectId%28%27hsp001%27%29`*

---

## 📡 Endpoints da API

Abaixo estão listadas todas as requisições possíveis divididas por categorias.

### 👤 Hóspedes (`/hospedes`)

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/hospedes` | Lista todos os hóspedes. |
| `GET` | `/hospedes/{id}` | Busca um hóspede pelo seu ID no MongoDB. |
| `GET` | `/hospedes/email/{email}` | Busca um hóspede pelo e-mail. |
| `GET` | `/hospedes/historico/{id}` | Retorna o perfil do hóspede e seu histórico completo (reservas, hospedagens e avaliações). |
| `POST` | `/hospedes` | Cadastra um novo hóspede. |
| `PUT` | `/hospedes/{id}` | Atualiza os dados de um hóspede existente. |
| `DELETE` | `/hospedes/{id}` | Deleta um hóspede. |

### 🛏️ Quartos (`/quartos`)

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/quartos` | Lista todos os quartos. |
| `GET` | `/quartos/disponiveis` | Lista apenas os quartos com status `"disponivel"`. |
| `GET` | `/quartos/{id}` | Busca um quarto pelo ID. |
| `POST` | `/quartos` | Cadastra um novo quarto. |
| `PUT` | `/quartos/{id}` | Atualiza os dados de um quarto. |
| `DELETE` | `/quartos/{id}` | Deleta um quarto. |

### 📅 Reservas (`/reservas`)

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/reservas` | Lista todas as reservas. |
| `GET` | `/reservas/ativas` | Lista reservas com status `"ativa"` ou `"confirmada"`. |
| `GET` | `/reservas/{id}` | Busca uma reserva pelo ID. |
| `POST` | `/reservas` | Cria uma nova reserva. |
| `PUT` | `/reservas/{id}` | Atualiza uma reserva. |
| `DELETE` | `/reservas/{id}` | Deleta uma reserva. |

### 🏨 Hospedagens (`/hospedagens`)

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/hospedagens` | Lista todas as hospedagens (check-ins realizados). |
| `GET` | `/hospedagens/{id}` | Busca uma hospedagem pelo ID. |
| `POST` | `/hospedagens` | Registra uma nova hospedagem. |
| `PUT` | `/hospedagens/{id}` | Atualiza os dados de uma hospedagem. |
| `DELETE` | `/hospedagens/{id}` | Deleta uma hospedagem. |

### 🛎️ Serviços (`/servicos`)

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/servicos` | Lista todos os serviços do hotel. |
| `GET` | `/servicos/disponiveis` | Lista apenas os serviços disponíveis. |
| `GET` | `/servicos/{id}` | Busca um serviço pelo ID. |
| `POST` | `/servicos` | Cadastra um novo serviço. |
| `PUT` | `/servicos/{id}` | Atualiza um serviço. |
| `DELETE` | `/servicos/{id}` | Deleta um serviço. |

### ⭐ Avaliações / Feedbacks (`/avaliacoes`)

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/avaliacoes` | Lista todas as avaliações. |
| `GET` | `/avaliacoes/resumo` | Retorna a média geral, total de avaliações e distribuição por notas. |
| `GET` | `/avaliacoes/{id}` | Busca uma avaliação pelo ID. |
| `POST` | `/avaliacoes` | Cria uma nova avaliação. |
| `PUT` | `/avaliacoes/{id}` | Atualiza uma avaliação. |
| `DELETE` | `/avaliacoes/{id}` | Deleta uma avaliação. |

### 📊 Dashboard (`/dashboard`)

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/dashboard/faturamento` | Consolida métricas financeiras (faturamento total, receita de serviços) e de ocupação (quartos disponíveis). |

---

## 📦 Exemplos de Payload (JSON)

Para os métodos `POST` e `PUT`, utilize o cabeçalho `Content-Type: application/json`.

**Exemplo de Hóspede (`POST /hospedes`):**
```json
{
  "nome": "João Silva",
  "cpf": "111.222.333-44",
  "email": "joao.silva@email.com",
  "telefone": "+55 11 99999-9999",
  "data_nascimento": "1990-01-01",
  "nacionalidade": "Brasileiro",
  "endereco": {
    "logradouro": "Av. Paulista, 1000",
    "cidade": "São Paulo",
    "estado": "SP",
    "cep": "01310-100",
    "pais": "Brasil"
  },
  "preferencias": {
    "tipo_quarto": "executivo",
    "andar_alto": true,
    "fumante": false,
    "cama": "king"
  },
  "data_cadastro": "2026-11-30T10:00:00Z",
  "ativo": true
}
```

**Exemplo de Avaliação (`POST /avaliacoes`):**
```json
{
  "hospede_id": "ObjectId('hsp001')",
  "hospedagem_id": "ObjectId('hpd2025001')",
  "quarto_id": "ObjectId('qrt101')",
  "data_avaliacao": "2026-11-30T12:00:00Z",
  "nota_geral": 5.0,
  "notas_detalhadas": {
    "limpeza": 5,
    "atendimento": 5,
    "conforto": 5,
    "custo_beneficio": 5,
    "localizacao": 5
  },
  "comentario": "Excelente estadia! Recomendo muito.",
  "visivel": true
}
```

**Exemplo de Resposta do Dashboard (`GET /dashboard/faturamento`):**
```json
{
  "faturamentoTotalConfirmado": 15380.0,
  "receitaServicosExtras": 1750.0,
  "totalHospedagensRegistradas": 10,
  "totalReservas": 10,
  "quartosDisponiveis": 7,
  "totalQuartos": 10
}
```
