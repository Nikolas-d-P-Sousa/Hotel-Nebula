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
