# API de Gestão de Biblioteca 📚

Uma API RESTful desenvolvida em Java para o gerenciamento de livros em uma biblioteca. O sistema permite o cadastro, listagem, atualização e exclusão de obras, contando com autenticação de segurança básica e banco de dados em memória para testes rápidos.

## 🛠️ Tecnologias Utilizadas
* **Java**
* **Spring Boot**
* **Spring Data JPA**
* **Spring Security** (Autenticação Basic Auth)
* **Banco de Dados H2** (Em memória)
* **Maven**

## ⚙️ Funcionalidades
* **CRUD Completo:** Criar, ler, atualizar e deletar livros.
* **Segurança:** Rotas protegidas por autenticação em memória.
* **Persistência:** Mapeamento de entidades com JPA.

## 🚀 Como Executar o Projeto

1. Clone este repositório.
2. Abra o projeto na sua IDE (IntelliJ IDEA, Eclipse, etc).
3. Aguarde o Maven baixar as dependências.
4. Execute a classe principal `BibliotecaApplication`.
5. A API estará rodando em `http://localhost:8080`.

**Acesso ao Banco de Dados (H2 Console):**
* **URL:** `http://localhost:8080/h2-console`
* **JDBC URL:** `jdbc:h2:mem:biblioteca`
* **Usuário:** `Você define no application.properties`
* **Senha:** `Você define no application.properties`

## 📍 Endpoints da API

**Atenção:** Todas as requisições exigem **Basic Auth**.
* **Usuário:** `definido em application.properties`
* **Senha:** `definido em application.properties`

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/livros` | Cadastra um novo livro. |
| `GET` | `/livros` | Lista todos os livros cadastrados. |
| `PUT` | `/livros/{id}` | Atualiza os dados de um livro existente. |
| `DELETE`| `/livros/{id}` | Exclui um livro pelo seu ID. |

### Exemplo de JSON para Cadastro (POST / PUT):
```json
{
  "titulo": "Quarto de Despejo",
  "autor": "Carolina Maria de Jesus",
  "isbn": "9788508196555",
  "descricao": "O livro narra o cotidiano da autora...",
  "categoria": "Biografia",
  "idioma": "Português",
  "paginas": "173",
  "editora": "Editora Ática"
}