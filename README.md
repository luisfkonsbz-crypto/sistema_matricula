# Sistema de Matrículas

Mini-projeto desenvolvido para a disciplina de Frameworks com o objetivo de demonstrar a utilização de **Spring Boot**, **Hibernate (JPA)** e **MySQL** na implementação de um sistema simples de matrícula.

## Tecnologias Utilizadas

* Java 21
* Spring Boot 3
* Spring Web
* Spring Data JPA (Hibernate)
* MySQL
* Maven
* Eclipse IDE

---

# Objetivo

O sistema permite realizar o cadastro e consulta de:

* Alunos
* Cursos
* Matrículas

A entidade **Matrícula** funciona como uma tabela associativa entre **Aluno** e **Curso**, representando o relacionamento entre essas entidades.

## Modelo de Dados

```
Aluno (1)
   |
   |------< Matrícula >------|
                              |
                           (1) Curso
```

Relacionamentos implementados:

* Aluno 1:N Matrícula
* Curso 1:N Matrícula

---

# Como executar o projeto

## 1. Clonar o repositório

```bash
git clone https://github.com/SEU-USUARIO/SEU-REPOSITORIO.git
```

---

## 2. Criar o banco de dados

No MySQL execute:

```sql
CREATE DATABASE matricula_db;
```

---

## 3. Configurar o arquivo

```
src/main/resources/application.properties
```

Exemplo:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/matricula_db
spring.datasource.username=root
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

## 4. Executar a aplicação

Execute a classe principal:

```
MatriculaApplication.java
```

ou utilize:

```bash
mvn spring-boot:run
```

A aplicação ficará disponível em:

```
http://localhost:8080
```

---

# Endpoints da API

## Alunos

### Listar alunos

```
GET /alunos
```

### Buscar aluno

```
GET /alunos/{id}
```

### Cadastrar aluno

```
POST /alunos
```

---

## Cursos

### Listar cursos

```
GET /cursos
```

### Buscar curso

```
GET /cursos/{id}
```

### Cadastrar curso

```
POST /cursos
```

---

## Matrículas

### Listar matrículas

```
GET /matriculas
```

### Buscar matrícula

```
GET /matriculas/{id}
```

### Cadastrar matrícula

```
POST /matriculas
```

---

# Exemplos de Requisições

## Cadastrar um aluno

### JSON

```json
{
    "nome": "João Silva",
    "email": "joao@email.com"
}
```

### cURL

```bash
curl -X POST http://localhost:8080/alunos \
-H "Content-Type: application/json" \
-d "{\"nome\":\"João Silva\",\"email\":\"joao@email.com\"}"
```

---

## Cadastrar um curso

### JSON

```json
{
    "nome": "Programação Orientada a Objetos",
    "cargaHoraria": 80
}
```

### cURL

```bash
curl -X POST http://localhost:8080/cursos \
-H "Content-Type: application/json" \
-d "{\"nome\":\"Programação Orientada a Objetos\",\"cargaHoraria\":80}"
```

---

## Cadastrar uma matrícula

### JSON

```json
{
    "dataMatricula": "2026-08-06",
    "status": "ATIVA",
    "aluno": {
        "id": 1
    },
    "curso": {
        "id": 1
    }
}
```

### cURL

```bash
curl -X POST http://localhost:8080/matriculas \
-H "Content-Type: application/json" \
-d "{\"dataMatricula\":\"2026-08-06\",\"status\":\"ATIVA\",\"aluno\":{\"id\":1},\"curso\":{\"id\":1}}"
```

---

# Exemplos de Consultas

Listar alunos:

```http
GET http://localhost:8080/alunos
```

Listar cursos:

```http
GET http://localhost:8080/cursos
```

Listar matrículas:

```http
GET http://localhost:8080/matriculas
```

---

# Estrutura do Projeto

```
src/main/java
└── br.edu.ifms.matricula
    ├── controller
    ├── entity
    ├── repository
    ├── service
    └── MatriculaApplication.java
```

---

# Conceitos Demonstrados

* ORM (Object-Relational Mapping)
* Hibernate / JPA
* Entidades
* Relacionamentos (@OneToMany e @ManyToOne)
* Persistência de dados
* CRUD REST
* Integração Spring Boot + MySQL
* Carregamento LAZY e EAGER

