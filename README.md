# Atividade 4 - Conexão JDBC com MySQL

## Relatório de Aula Prática - Programação Orientada a Objetos II

**Aluno:** RHAFAEL DA COSTA MARTINS – RA: 5044924902  
**Curso:** Sistemas de Informação - Bacharelado  
**Orientador:** Prof. Renan Cleverson Laureano Flor da Rosa

**Unidade:** U4 - Novas tecnologias para programação em banco de dados  
**Aula:** A1 - Banco de dados NoSQL

## 📋 Descrição

Este projeto implementa uma aplicação Java que demonstra a conexão com banco de dados MySQL utilizando JDBC (Java Database Connectivity). A aplicação:

- Conecta-se a um banco de dados MySQL usando o driver MySQL Connector/J
- Executa uma consulta SELECT para buscar dados de uma tabela
- Exibe os resultados formatados no console
- Demonstra o tratamento adequado de recursos e exceções

## 🎯 Objetivos

### Definição dos objetivos da aula prática:

* Conectar-se a um banco de dados MySQL.
* Executar uma consulta SELECT para buscar dados de uma tabela.
* Exibir os resultados no console.

## 🏗️ Estrutura do Projeto

```
atividade4/
├── .gitignore
├── build.gradle
├── settings.gradle
├── README.md
├── libs/
│   └── mysql-connector-java-8.0.28.jar
├── database/
│   ├── docker-compose.yml
│   └── init.sql
└── src/
    └── main/
        └── java/
            └── Main.java
```

## 🔧 Tecnologias Utilizadas

- **Java** 11+
- **JDBC** (Java Database Connectivity)
- **MySQL Connector/J** 8.0.28
- **MySQL** 8.0
- **Gradle** 7.2
- **Docker Compose**

## 📦 Pré-requisitos

- JDK 11 ou superior instalado
- Gradle 7.2 instalado
- Docker e Docker Compose instalados

## 🚀 Como Executar

### Passo 1: Subir o Banco de Dados MySQL

```bash
# Navegar até a pasta do banco de dados
cd database

# Subir o container MySQL
docker-compose up -d

# Verificar se o container está rodando
docker ps
```

### Passo 2: Executar a Aplicação Java

#### Opção 1: Usando Gradle

```bash
# Voltar para a raiz do projeto
cd ..

# Executar a aplicação
gradle run
```

#### Opção 2: Compilação Manual

```bash
# Compilar o projeto
gradle build

# Executar o JAR gerado
java -jar build/libs/atividade4-jdbc-mysql-1.0.0.jar
```

### Passo 3: Parar o Banco de Dados (Opcional)

```bash
# Parar o container MySQL
cd database
docker-compose down
```

## 📊 Configuração do Banco de Dados

### Credenciais de Acesso
- **Host:** localhost
- **Porta:** 3306
- **Banco:** testdb
- **Usuário:** usuario
- **Senha:** senha123

### Estrutura da Tabela

```sql
CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE
);
```

### Dados de Exemplo

A tabela `usuarios` é automaticamente populada com os seguintes registros:
- ID: 1, Nome: João Silva, Email: joao@example.com
- ID: 2, Nome: Maria Oliveira, Email: maria@example.com
- ID: 3, Nome: Carlos Souza, Email: carlos@example.com

## ✅ Checklist de Implementação

- [x] Configurar o driver JDBC no projeto (MySQL Connector/J)
- [x] Criar a tabela de exemplo no MySQL
- [x] Escrever o código para conectar ao banco de dados
- [x] Executar um SELECT na tabela e exibir os resultados
- [x] Implementar tratamento adequado de exceções
- [x] Fechar recursos adequadamente (Connection, Statement, ResultSet)

## 📊 Resultados Esperados

### Saída no Console

```
Conectando ao banco de dados MySQL...
Conexão estabelecida com sucesso!

Executando consulta SELECT...

=== RESULTADOS DA CONSULTA ===
ID      Nome                    Email
----------------------------------------
ID: 1, Nome: João Silva, Email: joao@example.com
ID: 2, Nome: Maria Oliveira, Email: maria@example.com
ID: 3, Nome: Carlos Souza, Email: carlos@example.com

Consulta executada com sucesso!
ResultSet fechado.
Statement fechado.
Conexão fechada.
```

## 📝 Procedimentos Implementados

### Procedimento/Atividade nº 1

1. ✅ Certificado que o driver MySQL Connector/J está configurado no projeto
2. ✅ Criado banco de dados com tabela de exemplo usando Docker Compose
3. ✅ Configurados os parâmetros de conexão (URL, usuário, senha)
4. ✅ Utilizada a API JDBC para:
   - Estabelecer a conexão
   - Preparar e executar a consulta SQL
   - Processar o resultado retornado
5. ✅ Programa compila e executa corretamente

## 🔍 Detalhes Técnicos

### Classe Main.java

A classe principal implementa:

- **Conexão JDBC:** Utiliza `DriverManager.getConnection()` para estabelecer conexão
- **Execução de Consulta:** Usa `Statement.executeQuery()` para executar SELECT
- **Processamento de Resultados:** Itera sobre `ResultSet` para exibir dados
- **Tratamento de Exceções:** Captura `SQLException` e exibe informações detalhadas
- **Gerenciamento de Recursos:** Fecha adequadamente Connection, Statement e ResultSet

### Configuração Gradle

- Plugin de aplicação Java configurado
- Dependência MySQL Connector/J 8.0.33
- Compatibilidade com Java 11+
- Configuração para gerar JAR executável

## 👤 Autoria

**Aluno:** RHAFAEL DA COSTA MARTINS  
**RA:** 5044924902  
**Curso:** Sistemas de Informação - Bacharelado  
**Disciplina:** Programação Orientada a Objetos II  
**Orientador:** Prof. Renan Cleverson Laureano Flor da Rosa

Desenvolvido como parte das atividades acadêmicas da disciplina de Programação Orientada a Objetos II.

## 📄 Licença

Este projeto foi desenvolvido exclusivamente para fins educacionais.
