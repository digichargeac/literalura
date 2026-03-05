# 📚 Literalura

Projeto desenvolvido como parte dos estudos da plataforma **Alura**, com o objetivo de construir uma aplicação em **Java com Spring Boot** capaz de consumir a API do **Gutendex (Project Gutenberg)** para buscar livros e armazená-los em um banco de dados.

---

# 🚀 Tecnologias Utilizadas

- **Java 25**
- **Spring Boot 4**
- **Spring Data JPA**
- **Hibernate**
- **PostgreSQL**
- **Maven**
- **Jackson (JSON Parser)**
- **API Gutendex**
- **IntelliJ IDEA**
- **Git e GitHub**

---

# 🧠 Conceitos Aplicados

Durante o desenvolvimento do projeto foram aplicados diversos conceitos importantes:

- Consumo de **API REST**
- Desserialização de **JSON utilizando Jackson**
- Persistência de dados com **JPA / Hibernate**
- Arquitetura em camadas (**Controller / Service / Repository / Domain**)
- Uso de **DTOs**
- Injeção de dependências com **Spring Boot**
- Configuração de **variáveis de ambiente**
- Versionamento com **Git**

---

# 📂 Estrutura do Projeto

literalura
│
├── src/main/java/com/alura/literalura
│
├── domain
│ ├── Autor
│ └── Livro
│
├── repository
│ ├── AutorRepository
│ └── LivroRepository
│
├── service
│ ├── LivroService
│ └── GutendexService
│
├── infra
│ └── ConsoleMenu
│
└── LiteraluraApplication

---

# ⚙️ Configuração do Ambiente

Antes de executar o projeto, é necessário ter instalado:

- Java 21 ou superior
- Maven
- PostgreSQL
- Git

---

# 🗄️ Configuração do Banco de Dados

Crie um banco de dados PostgreSQL chamado:

No arquivo **application.properties**, configure:

spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true


Utilize **variáveis de ambiente** para as credenciais.

### Windows (PowerShell)


setx DB_USERNAME postgres
setx DB_PASSWORD sua_senha


Depois reinicie o terminal.

---

# ▶️ Executando o Projeto

Clone o repositório:

git clone https://github.com/digichargeac/literalura.git


Entre na pasta do projeto:
