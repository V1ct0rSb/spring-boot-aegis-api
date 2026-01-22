# Aegis - Sistema de Gestão de Segurança Pública 🛡️

O **Aegis** é uma API robusta desenvolvida em **Java** com **Spring Boot**, focada na gestão de incidentes e segurança pública. O sistema permite o registo de ocorrências, a gestão de utilizadores (clientes e operadores) e a monitorização do ciclo de vida de cada incidente através de uma arquitetura orientada a serviços e mensageria assíncrona.

Este projeto foi concebido com foco em boas práticas de engenharia de software, visando demonstrar domínio técnico para ambientes profissionais e processos seletivos.

---

## 🚀 Tecnologias Utilizadas

- **Linguagem:** Java 21+
- **Framework:** Spring Boot 3.x
- **Segurança:** Spring Security + JWT (JSON Web Token)
- **Mensageria:** RabbitMQ (processamento assíncrono de eventos e notificações)
- **Base de Dados:** PostgreSQL / H2 (ambiente de testes)
- **Gestão de Dependências:** Maven
- **Mapeamento de Objetos:** MapStruct / ModelMapper
- **Persistência:** Spring Data JPA / Hibernate

---

## 🛠️ Arquitetura e Funcionalidades

A aplicação segue princípios de **Clean Code**, **SOLID** e **Separation of Concerns**, com responsabilidades bem definidas entre camadas e módulos.

### Principais Funcionalidades

1. **Gestão de Incidentes**
   - Criação, consulta e acompanhamento de ocorrências
   - Estados controlados do incidente: `RECEBIDO`, `EM_ATENDIMENTO`, `RESOLVIDO`

2. **Autenticação e Autorização**
   - Autenticação baseada em JWT
   - Controle de acesso por perfis (Roles)
   - Operadores com permissões específicas para ações críticas

3. **Processamento Assíncrono com RabbitMQ**
   - Publicação de eventos de incidentes em filas
   - Consumo assíncrono para envio de e-mails, logs ou integrações futuras
   - Evita bloqueio da thread principal da API

4. **Tratamento Global de Exceções**
   - `GlobalExceptionHandler` para padronização de respostas de erro
   - Mensagens claras e status HTTP adequados

---

## 🏗️ Estrutura do Projeto

```text
aegis
├── aegis-main
│   ├── controllers
│   ├── services
│   ├── entities
│   └── repositories
├── aegis-servicos
│   ├── regras de negócio
│   └── serviços auxiliares
└── aegis-rabbitmq
    ├── configurações de filas
    ├── producers
    └── consumers
