# Sistema de Gestão de Cooperados e Propriedades

![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.x-brightgreen)
![Maven](https://img.shields.io/badge/Maven-4.0.0-red)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue)
![License](https://img.shields.io/badge/License-MIT-green)

API RESTful desenvolvida em Java com Spring Boot para o gerenciamento de cooperados e suas respectivas propriedades rurais, simulando um cenário comum em cooperativas agroindustriais. Este projeto foi criado como parte de um portfólio de desenvolvimento, demonstrando habilidades em modelagem de domínio, criação de APIs REST, persistência de dados e boas práticas de desenvolvimento de software.

## 🎯 Funcionalidades

-   ✅ Gerenciamento completo de **Cooperados** (CRUD - Criar, Ler, Atualizar, Deletar).
-   ✅ Gerenciamento completo de **Propriedades Rurais** (CRUD).
-   ✅ Vínculo entre Cooperados e suas Propriedades (relacionamento 1-N).
-   ✅ API com endpoints seguindo as melhores práticas REST.
-   ✅ Separação de responsabilidades em camadas (Controller, Service, Repository).

## 🛠️ Tecnologias Utilizadas

-   **Linguagem:** Java 17
-   **Framework:** Spring Boot 3.3.x
-   **Persistência:** Spring Data JPA / Hibernate
-   **Banco de Dados:** PostgreSQL
-   **Build Tool:** Apache Maven

## ⚙️ Pré-requisitos

Antes de começar, você vai precisar ter instalado em sua máquina:
-   [JDK 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html) ou superior.
-   [Apache Maven](https://maven.apache.org/download.cgi).
-   [PostgreSQL](https://www.postgresql.org/download/).
-   Um cliente de API como [Insomnia](https://insomnia.rest/download) ou [Postman](https://www.postman.com/downloads/).

## 🚀 Como Executar o Projeto

Siga os passos abaixo para executar o projeto localmente:

1.  **Clone o repositório:**
    ```bash
    git clone [https://github.com/DJerowd/gestao-cooperados-api.git](https://github.com/DJerowd/gestao-cooperados-api.git)
    cd gestao-cooperados-api
    ```

2.  **Configure o Banco de Dados:**
    -   Crie um banco de dados no seu PostgreSQL com o nome `cooperados_db`.

3.  **Configure as variáveis de ambiente:**
    -   Na pasta `src/main/resources/`, renomeie o arquivo `application.properties.example` para `application.properties`.
    -   Abra o novo arquivo `application.properties` e preencha com as suas credenciais do PostgreSQL:
      ```properties
      spring.datasource.url=jdbc:postgresql://localhost:5432/gestao_cooperados_db
      spring.datasource.username=seu_usuario_aqui
      spring.datasource.password=sua_senha_aqui
      ```

4.  **Execute a aplicação:**
    -   Abra um terminal na raiz do projeto e execute o seguinte comando Maven:
    ```bash
    mvn spring-boot:run
    ```
    -   A API estará disponível em `http://localhost:8080`.

## 📖 Documentação da API

A seguir estão os endpoints disponíveis na aplicação.

### Cooperados
| Funcionalidade              | Método HTTP | Endpoint                  | Corpo da Requisição (JSON)             |
| --------------------------- | ----------- | ------------------------- | -------------------------------------- |
| Criar um novo cooperado     | `POST`      | `/api/cooperados`         | `{ "nomeCompleto": "...", "cpf": "..." }` |
| Listar todos os cooperados  | `GET`       | `/api/cooperados`         | -                                      |
| Buscar cooperado por ID     | `GET`       | `/api/cooperados/{id}`    | -                                      |
| Atualizar um cooperado      | `PUT`       | `/api/cooperados/{id}`    | `{ "nomeCompleto": "...", "cpf": "..." }` |
| Deletar um cooperado        | `DELETE`    | `/api/cooperados/{id}`    | -                                      |

### Propriedades
| Funcionalidade                | Método HTTP | Endpoint                                        | Corpo da Requisição (JSON)                           |
| ----------------------------- | ----------- | ----------------------------------------------- | ---------------------------------------------------- |
| Criar propriedade para um cooperado | `POST`      | `/api/cooperados/{cooperadoId}/propriedades`    | `{ "nomePropriedade": "...", "cadastroAmbientalRural": "..." }` |
| Listar propriedades de um cooperado | `GET`       | `/api/cooperados/{cooperadoId}/propriedades`    | -                                                    |
| Buscar propriedade por ID     | `GET`       | `/api/cooperados/{cooperadoId}/propriedades/{propriedadeId}` | -                                                    |
| Atualizar uma propriedade     | `PUT`       | `/api/cooperados/{cooperadoId}/propriedades/{propriedadeId}` | `{ "nomePropriedade": "...", "cadastroAmbientalRural": "..." }` |
| Deletar uma propriedade       | `DELETE`    | `/api/cooperados/{cooperadoId}/propriedades/{propriedadeId}` | -                                                    |

## 👨‍💻 Autor

Feito por **Djerowd Alexsander Ruiz Moreschi Faria**

[![linkedin](https://img.shields.io/badge/linkedin-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/djerowd-moreschi/)
[![github](https://img.shields.io/badge/github-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/DJerowd)