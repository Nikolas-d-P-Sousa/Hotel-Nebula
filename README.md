# 🏨 Hotel Nebula - Projeto de Banco de Dados NoSQL & API

Este repositório contém a entrega completa do projeto de banco de dados NoSQL para o **Hotel Nebula**, englobando a modelagem, implementação e as consultas de extração de dados (Radar de Comando), além da API RESTful desenvolvida em Kotlin e Spring Boot.

---

# 📘 Parte 1: Origem do Sistema e Modelagem

## 1.1 Núcleos Principais de Informação
O sistema foi estruturado para contemplar os seguintes núcleos: **Hóspedes, Quartos, Reservas, Hospedagens, Pagamentos, Funcionários e Avaliações (Feedbacks)**.

## 1.2 Justificativa da Modelagem (Documentos Embutidos vs. Referências)
Como o MongoDB é um banco NoSQL orientado a documentos, a modelagem foi pensada para otimizar a leitura e garantir a integridade histórica dos dados:

*   **Uma reserva deve guardar dados do hóspede embutidos ou referenciados?**
    *   **Decisão:** **Híbrida**. Utilizamos a referência (`hospede_id`) para manter o vínculo atual, mas também embutimos um `hospede_snapshot` (nome, e-mail, telefone) e `quarto_snapshot` dentro da reserva. **Justificativa:** Se o hóspede mudar de telefone no futuro, a reserva antiga não deve ser alterada. O snapshot garante a integridade do dado no momento da compra.
*   **Avaliações ficam dentro do documento do quarto ou em coleção própria?**
    *   **Decisão:** **Coleção própria (`feedbacks`)**. **Justificativa:** As avaliações crescem indefinidamente. Se ficassem dentro do documento do quarto, o documento ultrapassaria o limite de 16MB do MongoDB rapidamente, além de deixar a busca pelos dados do quarto muito lenta.
*   **Serviços consumidos ficam dentro da hospedagem?**
    *   **Decisão:** **Embutidos (Array de subdocumentos)**. **Justificativa:** A conta final da hospedagem precisa ser lida rapidamente no checkout. Os serviços consumidos pertencem exclusivamente àquela hospedagem e não fazem sentido soltos em outra coleção. Usamos um *array* `servicos_consumidos`.
*   **Como representar o histórico sem perder flexibilidade?**
    *   **Decisão:** Uso de **Snapshots** e campos flexíveis. Dados como `caracteristicas` e `comodidades` dos quartos são armazenados como arrays, permitindo adicionar novas comodidades (ex: "carregador elétrico") sem quebrar o banco.

## 1.3 Esquema Inicial das Coleções
*   `hospedes`: Dados cadastrais, endereço (embutido) e preferências (embutido).
*   `quartos`: Dados do quarto, características (embutido) e histórico de limpeza.
*   `reservas`: Vínculo entre hóspede e quarto, contendo snapshots e valores previstos.
*   `hospedagens`: O check-in real. Contém os serviços consumidos (array) e totais.
*   `feedbacks`: Notas detalhadas (embutidas), comentários e respostas do hotel.
*   `servicos`: Catálogo de serviços do hotel (spa, alimentação, etc).
*   `pagamentos`: Detalhes financeiros, parcelas e transações.
*   `funcionarios`: Dados da equipe e permissões de acesso.

*(Os exemplos de JSON de cada coleção estão disponíveis na pasta de importação deste repositório).*

---

# ⚙️ Parte 2: Montagem do Núcleo (Implementação)

O banco foi implementado no MongoDB. Abaixo, a explicação da arquitetura adotada na prática:

*   **Escalabilidade e Flexibilidade:** A estrutura permite que um quarto ganhe novas `comodidades` sem alterar o schema de outros quartos.
*   **Uso Intencional de Arrays:** O array `servicos_consumidos` dentro de `hospedagens` evita a necessidade de fazer *joins* complexos na hora de fechar a conta do hóspede.
*   **Consistência Mínima:** O uso de IDs no formato String (ex: `"ObjectId('hsp001')"`) garante que as referências entre coleções (ex: `hospede_id` na reserva) sejam sempre rastreáveis.

*(Para executar o banco, basta importar os arquivos JSON disponibilizados nas coleções do MongoDB Compass).*

---

# 🚀 Como Executar a API (Spring Boot)

1. Certifique-se de que o MongoDB está rodando.
2. Configure a URI no arquivo `src/main/resources/application.properties`.
3. No terminal, execute: `./gradlew bootRun`
4. A API estará disponível em `http://localhost:8083`.

---

# 📡 Documentação da API (Endpoints)

*(Aviso: Os IDs no MongoDB são Strings, ex: `"ObjectId('hsp001')"`. Use URL Encode se necessário).*

### 👤 Hóspedes (`/hospedes`)
*   `GET /hospedes` - Lista todos.
*   `GET /hospedes/{id}` - Busca por ID.
*   `GET /hospedes/historico/{id}` - Retorna perfil + reservas + hospedagens + avaliações.
*   `POST /hospedes` - Cadastra novo.
*   `PUT /hospedes/{id}` - Atualiza.
*   `DELETE /hospedes/{id}` - Deleta.

### 🛏️ Quartos (`/quartos`)
*   `GET /quartos` - Lista todos.
*   `GET /quartos/disponiveis` - Lista apenas os disponíveis.
*   `GET /quartos/{id}` - Busca por ID.
*   `POST`, `PUT`, `DELETE` (Rotas padrão).

### 📅 Reservas (`/reservas`)
*   `GET /reservas` - Lista todas.
*   `GET /reservas/ativas` - Lista ativas/confirmadas.
*   `GET /reservas/{id}` - Busca por ID.
*   `POST`, `PUT`, `DELETE` (Rotas padrão).

### 🏨 Hospedagens (`/hospedagens`)
*   `GET /hospedagens` - Lista todas.
*   `GET /hospedagens/{id}` - Busca por ID.
*   `POST`, `PUT`, `DELETE` (Rotas padrão).

### 🛎️ Serviços (`/servicos`)
*   `GET /servicos` - Lista todos.
*   `GET /servicos/disponiveis` - Lista apenas os disponíveis.
*   `GET /servicos/{id}` - Busca por ID.
*   `POST`, `PUT`, `DELETE` (Rotas padrão).

### ⭐ Avaliações (`/avaliacoes`)
*   `GET /avaliacoes` - Lista todas.
*   `GET /avaliacoes/resumo` - Média geral e distribuição por notas.
*   `GET /avaliacoes/{id}` - Busca por ID.
*   `POST`, `PUT`, `DELETE` (Rotas padrão).

### 📊 Dashboard
*   `GET /dashboard/faturamento` - Consolida métricas financeiras e de ocupação.

---

# 🕵️‍♂️ Parte 3: Radar de Comando (Consultas MongoDB)

As consultas abaixo respondem às perguntas de negócio solicitadas e podem ser executadas diretamente no `mongosh` (terminal do MongoDB) ou no MongoDB Compass (aba "Aggregations").

### 1. Quais quartos possuem determinadas características? (Ex: Vista para o mar e banheira)
**Objetivo:** Encontrar quartos de luxo com vista para o mar e banheira.
```javascript
db.quartos.find({
  "caracteristicas.vista": "mar",
  "caracteristicas.banheira": true,
  "status": "disponivel"
})
```

### 2. Quais hóspedes reservaram mais de uma vez?
**Objetivo:** Fidelidade e clientes recorrentes.
```javascript
db.reservas.aggregate([
  {
    $group: {
      _id: "$hospede_id",
      totalReservas: { $sum: 1 }
    }
  },
  {
    $match: {
      totalReservas: { $gt: 1 } // Maior que 1
    }
  },
  {
    $lookup: {
      from: "hospedes",
      localField: "_id",
      foreignField: "_id",
      as: "dados_hospede"
    }
  },
  { $unwind: "$dados_hospede" },
  {
    $project: {
      _id: 1,
      totalReservas: 1,
      "nome_hospede": "$dados_hospede.nome",
      "email": "$dados_hospede.email"
    }
  }
])
```

### 3. Quanto o hotel faturou em um período? (Ex: Abril de 2025)
**Objetivo:** Somar o faturamento das hospedagens encerradas em um mês específico.
```javascript
db.pagamentos.aggregate([
  {
    $match: {
      status: "pago",
      data_pagamento: {
        $gte: "2025-04-01T00:00:00Z",
        $lte: "2025-04-30T23:59:59Z"
      }
    }
  },
  {
    $group: {
      _id: null,
      faturamentoTotal: { $sum: "$valor_total" }
    }
  }
])
```

### 4. Quais períodos têm mais ocupação? (Quais meses têm mais reservas?)
**Objetivo:** Descobrir a sazonalidade do hotel extraindo o mês da data de check-in.
```javascript
db.reservas.aggregate([
  {
    $project: {
      mes: { $month: { $dateFromString: { dateString: "$data_checkin" } } }
    }
  },
  {
    $group: {
      _id: "$mes",
      quantidadeReservas: { $sum: 1 }
    }
  },
  {
    $sort: { quantidadeReservas: -1 } // Do mês mais movimentado para o menos
  }
])
```

### 5. Quais dias da semana são mais movimentados?
**Objetivo:** Extrair o dia da semana do check-in real.
```javascript
db.hospedagens.aggregate([
  {
    $project: {
      diaDaSemana: { $dayOfWeek: { $dateFromString: { dateString: "$checkin_real" } } }
    }
  },
  {
    $group: {
      _id: "$diaDaSemana",
      totalCheckins: { $sum: 1 }
    }
  },
  { $sort: { totalCheckins: -1 } }
])
```
