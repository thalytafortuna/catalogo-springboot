# Catálogo

API REST para cadastro de **plataformas** (ex.: PlayStation, Xbox, PC), desenvolvida com Spring Boot e MySQL.

> **Projeto educacional desenvolvido sem auxílio de IA.**
> Todo o código-fonte deste projeto foi escrito sem o uso de ferramentas de inteligência artificial, com o propósito de estudo e aprendizado.
>
> *Observação: apenas este arquivo README foi redigido com auxílio de IA.*

## Tecnologias

- Java 21
- Spring Boot 4.1.1 (Web MVC + Data JPA)
- MySQL (driver `mysql-connector-j`)
- Lombok
- SpringDoc OpenAPI (Swagger UI)
- Gradle (Kotlin DSL) com wrapper incluso

## Estrutura do projeto

```
src/main/java/dev/fadinha/catalogo
├── CatalogoApplication.java        # Classe principal
├── controller/PlataformaController # Endpoints REST
├── entity/Plataforma               # Entidade JPA (id, nome)
├── repository/PlataformaRepository # Acesso a dados (Spring Data JPA)
└── service/PlataformaService       # Regras de negócio
```

## Pré-requisitos

- **JDK 21** instalado
- **MySQL** rodando em `localhost:3306`

Não é necessário instalar o Gradle: o projeto usa o Gradle Wrapper (`gradlew` / `gradlew.bat`).

## Como subir o projeto

### 1. Criar o banco de dados

No MySQL, crie o banco `catalogo` (as tabelas são criadas automaticamente pelo Hibernate com `ddl-auto=update`):

```sql
CREATE DATABASE catalogo;
```

### 2. Configurar as credenciais do banco

As credenciais são lidas das variáveis de ambiente `MYSQL_USER` e `MYSQL_PASSWORD`.

**Linux / macOS / Git Bash:**

```bash
export MYSQL_USER=seu_usuario
export MYSQL_PASSWORD=sua_senha
```

**Windows (PowerShell):**

```powershell
$env:MYSQL_USER="seu_usuario"
$env:MYSQL_PASSWORD="sua_senha"
```

> Se for rodar pelo IntelliJ, configure essas variáveis em *Run > Edit Configurations > Environment variables*.

### 3. Executar a aplicação

**Linux / macOS / Git Bash:**

```bash
./gradlew bootRun
```

**Windows:**

```powershell
.\gradlew.bat bootRun
```

A aplicação sobe na porta **9001**: `http://localhost:9001`

### 4. Documentação interativa (Swagger)

Com a aplicação rodando, acesse:

- Swagger UI: http://localhost:9001/swagger-ui.html
- OpenAPI JSON: http://localhost:9001/v3/api-docs

## Endpoints

Base: `/plataforma`

| Método | Rota                          | Descrição                        | Respostas              |
|--------|-------------------------------|----------------------------------|------------------------|
| GET    | `/plataforma/buscar-todos`    | Lista todas as plataformas       | 200                    |
| GET    | `/plataforma/buscar?id={id}`  | Busca uma plataforma pelo id     | 200, 404               |
| POST   | `/plataforma/salvar`          | Cadastra uma nova plataforma     | 200, 400, 409          |
| PUT    | `/plataforma/alterar?id={id}` | Altera uma plataforma existente  | 200, 404               |
| DELETE | `/plataforma/deletar?id={id}` | Remove uma plataforma            | 200, 404               |

Regras do `POST /salvar`:

- Retorna **400 Bad Request** se o corpo já trouxer um `id`.
- Retorna **409 Conflict** se já existir uma plataforma com o mesmo nome (comparação sem diferenciar maiúsculas/minúsculas).

### Exemplos

Cadastrar:

```bash
curl -X POST http://localhost:9001/plataforma/salvar \
  -H "Content-Type: application/json" \
  -d '{"nome": "PlayStation 5"}'
```

Listar:

```bash
curl http://localhost:9001/plataforma/buscar-todos
```

Alterar:

```bash
curl -X PUT "http://localhost:9001/plataforma/alterar?id=1" \
  -H "Content-Type: application/json" \
  -d '{"nome": "PS5"}'
```

Deletar:

```bash
curl -X DELETE "http://localhost:9001/plataforma/deletar?id=1"
```
