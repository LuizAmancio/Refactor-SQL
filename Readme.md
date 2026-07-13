# Refactor SQL

## Sobre a aplicação

O **Refactor SQL** é uma aplicação desktop desenvolvida em Java para geração de payloads JSON contendo comandos SQL criptografados.

A ferramenta foi criada para facilitar o envio seguro de comandos SQL (`INSERT` e `UPDATE`) para processamento posterior em aplicações externas, garantindo:

* Padronização do payload;
* Validação básica de segurança dos comandos;
* Integridade do conteúdo através de assinatura criptográfica;
* Auditoria de geração via logs.

---

## Funcionalidades

* Inserção de até **30 comandos SQL** separados por `;`
* Validação de sintaxe SQL
* Bloqueio de comandos inseguros (ex: `UPDATE` sem `WHERE`)
* Criptografia dos comandos SQL
* Geração de payload JSON formatado
* Cópia automática para área de transferência
* Registro de logs locais para auditoria

---

## Tecnologias utilizadas

### Linguagem

* Java 17

### Interface gráfica

* JavaFX

### Gerenciador de dependências

* Maven

### Bibliotecas

* **Jackson** → Serialização e desserialização JSON
* **JSqlParser** → Parsing e validação de comandos SQL
* **SLF4J** → API de logs
* **Logback** → Implementação e persistência de logs
* **Java Cryptography API** → Criptografia AES e assinatura HMAC

---

## Como executar

### 1. Clonar o repositório

```bash
git clone <URL_DO_REPOSITORIO>
```

---

### 2. Acessar o diretório do projeto

```bash
cd refactor-sql
```

---

### 3. Gerar o arquivo `.jar`

```bash
mvn clean package
```

O artefato será gerado em:

```text
target/
```

Exemplo:

```text
target/refactor-sql-1.0.jar
```

---

### 4. Executar a aplicação

```bash
java -jar target/refactor-sql-1.0.jar
```

---

## Logs da aplicação

Os logs são gravados automaticamente no diretório:

```text
C:\Users\<usuario>\refactor-log
```

Exemplo:

```text
C:\Users\luizf\refactor-log
```

Os logs podem ser utilizados para auditoria e análise de falhas.

---

## Observações

A aplicação não executa comandos SQL diretamente.

Seu objetivo é apenas gerar um payload seguro e validado para consumo por sistemas externos.
