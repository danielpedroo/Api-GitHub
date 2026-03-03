# 🚀 GitHubAPI – Integração com API do GitHub usando Spring Boot

## 👨‍💻 Sobre o Projeto

Este projeto foi desenvolvido com foco na prática de desenvolvimento backend utilizando Java e o ecossistema Spring.

A proposta consiste em consumir a API pública do GitHub, buscar informações de usuários existentes e persistir esses dados em um banco relacional, aplicando conceitos fundamentais de arquitetura REST, persistência com ORM e organização em camadas.

> 📌 Projeto com foco em consolidação de fundamentos backend
> 🧠 Ênfase em boas práticas, organização e clareza arquitetural

---

## 👤 Autor

**Daniel Pedro**
Desenvolvedor de Software Júnior e estudante de Análise e Desenvolvimento de Sistemas pela UMC (Universidade de Mogi das Cruzes).

Base técnica construída por meio de projetos acadêmicos, estudos independentes e prática constante. Possui conhecimentos em:

* Java
* Spring Framework
* Docker
* Tailwind
* Next.js

Interesse em arquitetura de software, boas práticas de desenvolvimento e construção de soluções aplicadas às áreas de saúde, educação, finanças e segurança.

Objetivo profissional: evoluir tecnicamente até o nível de Engenheiro de Software Sênior, contribuindo com sistemas bem estruturados e equipes orientadas à excelência técnica.

---

# 🎯 Objetivo do Projeto

Aplicar na prática:

* Consumo de API externa
* Construção de API REST com Spring Boot
* Persistência de dados com JPA e Hibernate
* Modelagem relacional consistente
* Tratamento global de exceções
* Documentação automática com Swagger (OpenAPI)

O foco está na integração entre camadas da aplicação e na organização arquitetural.

---

# 🏗️ Arquitetura Aplicada

Estrutura em camadas:

Controller
→ Service
→ Repository
→ Banco de Dados

Integração externa:

Aplicação
→ OpenFeign
→ API Pública do GitHub

Princípios aplicados:

* Separação de responsabilidades
* Baixo acoplamento
* Uso de ORM para abstração de persistência
* Centralização de tratamento de exceções

---

# 🛠️ Tecnologias Utilizadas

* Java 21
* Spring Boot
* Spring Web
* Spring Data JPA
* Hibernate
* Spring Cloud OpenFeign
* PostgreSQL
* Lombok
* SpringDoc OpenAPI (Swagger)

---

# 📦 Dependências do Projeto

```xml
spring-boot-starter-web
spring-boot-starter-data-jpa
spring-cloud-starter-openfeign
postgresql
lombok
springdoc-openapi-starter-webmvc-ui
```

---

# 🗄️ Modelo de Banco de Dados

## Entidade: User

* user_id (PK)
* user_name (Not Null)
* user_lastname (Not Null)

## Entidade: GitHubUser

* git_user_id (PK)
* git_user_name (Not Null)
* git_user_public_repos
* git_user_url
* git_user_bio
* user_id (FK → User)

---

## 📊 Diagrama Relacional

```mermaid
erDiagram
    USER ||--o{ GITHUB_USER : possui

    USER {
        Integer user_id PK
        String user_name
        String user_lastname
    }

    GITHUB_USER {
        Integer git_user_id PK
        String git_user_name
        Integer git_user_public_repos
        String git_user_url
        String git_user_bio
        Integer user_id FK
    }
```

Relacionamento aplicado:

* Um User pode possuir vários GitHubUser.
* Um GitHubUser pertence obrigatoriamente a um User.

---

# 📚 Documentação da API

A aplicação possui documentação automática via Swagger (OpenAPI).

Após iniciar o projeto, acessar:

```
http://localhost:8080/swagger-ui.html
```

ou

```
http://localhost:8080/swagger-ui/index.html
```

A interface permite:

* Visualização de endpoints
* Teste de requisições diretamente pelo navegador
* Consulta de modelos de entrada e saída
* Verificação de códigos de status HTTP

---

# ⚠️ Conceitos Técnicos Aplicados

* Consumo de API externa com OpenFeign
* Persistência com JPA/Hibernate
* Relacionamento OneToMany / ManyToOne
* Tratamento de exceções customizadas
* Padronização de respostas HTTP
* Organização de projeto baseada em boas práticas do Spring

---

# 🧠 Considerações Finais

Este projeto consolida fundamentos importantes do desenvolvimento backend com Spring Boot, integrando comunicação externa, modelagem relacional e documentação automatizada.

A aplicação foi estruturada com foco em clareza, organização e evolução contínua, servindo como base sólida para projetos mais complexos no ecossistema Java.
