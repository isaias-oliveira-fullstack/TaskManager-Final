# TaskManager Final - Projeto Final do Módulo Intermediário Java

![Java](https://img.shields.io/badge/Java-17+-orange)
![Maven](https://img.shields.io/badge/Gerenciador-Maven-red)
![JavaFX](https://img.shields.io/badge/Interface-JavaFX-blue)
![FXML](https://img.shields.io/badge/Layout-FXML-purple)
![JDBC](https://img.shields.io/badge/Integração-JDBC-green)
![SQLite](https://img.shields.io/badge/Banco-SQLite-lightgrey)
![Status](https://img.shields.io/badge/Status-Funcional-success)

# Descrição

O **TaskManager** Final é uma aplicação desktop desenvolvida em Java para gerenciamento de tarefas, criada como projeto final do módulo intermediário do curso **Capacita Brasil (iRede) - Desenvolvimento Java**.

A aplicação foi construída com **Java 17**, utilizando **JavaFX** para a **interface gráfica** e **FXML** para separação entre layout e lógica. A persistência de dados é feita com **SQLite**, integrado via **JDBC**, permitindo o armazenamento local automático das informações.

O sistema possibilita cadastrar, visualizar e gerenciar tarefas por meio de uma interface simples e organizada. O projeto foi estruturado com **Maven**, facilitando o gerenciamento de dependências e a execução em diferentes ambientes, como **VS Code** e **IntelliJ IDEA**.

O projeto consolida os conceitos de orientação a objetos, persistência de dados, interfaces gráficas e boas práticas de organização em Java, atendendo aos requisitos da entrega final do módulo.

# Informações Gerais

## Dados do Aluno e do Projeto

- **Aluno:** Francisco Isaías Oliveira de Sousa
- **Curso:** Capacita Brasil (iRede) - Desenvolvimento Java
- **Módulo:** Intermediário
- **Projeto:** TaskManager Final
- **Linguagem:** Java 17+
- **Interface:** JavaFX
- **Banco de Dados:** SQLite
- **Gerenciador de Dependências:** Maven
- **Data da Entrega:** 19/06/2026

# Objetivos do Projeto

- Desenvolver uma aplicação Java utilizando orientação a objetos.
- Criar uma interface gráfica utilizando JavaFX.
- Trabalhar com arquivos FXML para construção das telas.
- Implementar persistência de dados utilizando JDBC.
- Utilizar banco de dados SQLite.
- Organizar o projeto utilizando Maven.
- Aplicar boas práticas de desenvolvimento.
- Estruturar o projeto em camadas.

# Funcionalidades

O sistema possui as seguintes funcionalidades:

- Cadastro de novas tarefas.
- Visualização das tarefas cadastradas.
- Atualização da lista de tarefas.
- Controle de status de conclusão.
- Persistência das informações em banco SQLite.
- Interface gráfica construída com JavaFX.
- Criação automática do banco de dados na primeira execução.

# Tecnologias Utilizadas

## Java 17+

Linguagem principal utilizada no desenvolvimento da aplicação.

## Maven

Responsável pelo gerenciamento das dependências e automação do processo de build.

## JavaFX

Utilizado para criação da interface gráfica do sistema.

### Componentes Utilizados

- TableView
- Button
- TextField
- TextArea
- CheckBox
- Alert
- VBox
- HBox

## FXML

Utilizado para separar a estrutura visual das telas da lógica da aplicação.

Arquivos:

- telaPrincipal.fxml
- cadastro.fxml

## JDBC

Responsável pela comunicação entre a aplicação Java e o banco de dados SQLite.

## SQLite

Banco de dados utilizado para armazenamento local das tarefas.

O banco é criado automaticamente na primeira execução da aplicação.

# Conceitos Aplicados

## Programação Orientada a Objetos

O projeto utiliza conceitos fundamentais da orientação a objetos:

- Classes e Objetos
- Encapsulamento
- Separação de Responsabilidades
- Organização por Camadas

## Encapsulamento

Os atributos das classes são privados e acessados através de métodos específicos.

Exemplo:

```java
private String titulo;

public String getTitulo() {
    return titulo;
}

public void setTitulo(String titulo) {
    this.titulo = titulo;
}
```

## JDBC

A aplicação utiliza JDBC para realizar operações no banco de dados.

Operações implementadas:

- Criação automática da tabela;
- Inserção de dados;
- Consulta de registros.

# Estrutura do Projeto

```text
TaskManager-Final
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       ├── module-info.java
│       │       │
│       │       └── taskmanager/
│       │           ├── controller/
│       │           │   └── TelaPrincipalController.java
│       │           │
│       │           ├── dao/
│       │           │   └── TarefaDAO.java
│       │           │
│       │           ├── database/
│       │           │   └── DatabaseConnection.java
│       │           │
│       │           ├── model/
│       │           │   └── Tarefa.java
│       │           │
│       │           └── MainApplication.java
│       │
│       └── resources/
│           └── view/
│               ├── cadastro.fxml
│               └── telaPrincipal.fxml
│
├── .gitignore
├── LICENSE
├── pom.xml
└── README.md
```

# Descrição dos Pacotes

## com.taskmanager

Pacote principal da aplicação.

Contém a classe responsável por iniciar a aplicação JavaFX.

### MainApplication.java

Responsável por:

- Inicializar a aplicação JavaFX;
- Carregar a tela principal;
- Criar a janela principal do sistema.

## controller

Responsável pelo controle das ações realizadas pelo usuário através da interface gráfica.

### TelaPrincipalController.java

Gerencia:

- Atualização da lista de tarefas;
- Eventos dos botões;
- Comunicação com o DAO;
- Atualização da TableView.

## dao

Responsável pelo acesso e manipulação dos dados no banco SQLite.

### TarefaDAO.java

Implementa:

- Criação automática da tabela;
- Inserção de tarefas;
- Consulta de tarefas cadastradas.

Utiliza JDBC para comunicação com o banco de dados.

## database

Pacote responsável pela configuração da conexão com o banco de dados.

### DatabaseConnection.java

Responsável por:

- Criar conexão JDBC;
- Abrir conexão com SQLite;
- Disponibilizar a conexão para a aplicação.

Banco utilizado:

```text
taskmanager-final.db
```

## model

Contém as classes que representam as entidades da aplicação.

### Tarefa.java

Representa uma tarefa cadastrada no sistema.

### Atributos

- id
- titulo
- descricao
- concluida

## resources/view

Contém os arquivos FXML responsáveis pela interface gráfica.

### telaPrincipal.fxml

Tela principal da aplicação.

Possui:

- TableView para listagem;
- Botão Nova Tarefa;
- Botão Atualizar.

### cadastro.fxml

Tela destinada ao cadastro de tarefas.

Possui:

- Campo Título;
- Campo Descrição;
- CheckBox Concluída;
- Botão Salvar.

# Como Executar o Projeto

## Pré-requisitos

Antes de executar, tenha instalado:

- Java JDK 17 ou superior;
- Maven 3.9 ou superior;
- VS Code ou IntelliJ IDEA.

## Abrindo no VS Code

1. Abra a pasta **TaskManagerComplete**.

2. Aguarde o Maven baixar as dependências automaticamente.

3. Abra o terminal na raiz do projeto.

4. Execute:

```bash
mvn javafx:run
```

## Abrindo no IntelliJ IDEA

1. Clique em:

```text
File -> Open
```

2. Selecione a pasta:

```text
TaskManagerComplete
```

3. Aguarde a sincronização do Maven.

4. Execute a classe:

```java
com.taskmanager.MainApplication
```

ou utilize:

```bash
mvn javafx:run
```

# Dependências Utilizadas

O projeto utiliza as seguintes tecnologias:

- Java 17+
- Maven
- JavaFX
- FXML
- JDBC
- SQLite

As dependências são gerenciadas automaticamente pelo arquivo:

```text
pom.xml
```

Não é necessário configurar manualmente o JavaFX na IDE.

# Banco de Dados

O banco SQLite é criado automaticamente na primeira execução.

Arquivo criado:

```text
taskmanager.db
```

Tabela utilizada:

```sql
CREATE TABLE tarefa (

    id INTEGER PRIMARY KEY AUTOINCREMENT,

    titulo TEXT,

    descricao TEXT,

    concluida INTEGER

);
```

O arquivo do banco é criado automaticamente:

```text
taskmanager-final.db
```

# Como Executar o Projeto

## Pré-requisitos

Antes de executar o projeto, tenha instalado:

- Java JDK 17 ou superior;
- Maven 3.9 ou superior;
- VS Code ou IntelliJ IDEA.

## Clonando o Projeto

```bash
git clone https://github.com/isaias-oliveira-fullstack/TaskManager-Final.git
```

Ou faça o download do arquivo ZIP e extraia em uma pasta local.

## Executando no VS Code

1. Abra a pasta do projeto.

2. Aguarde o Maven baixar as dependências.

3. Abra o terminal na raiz do projeto.

4. Execute:

```bash
mvn javafx:run
```

## Executando no IntelliJ IDEA

1. Abra a pasta do projeto.

2. Aguarde a sincronização do Maven.

3. Execute:

```java
com.taskmanager.MainApplication
```

Ou execute:

```bash
mvn javafx:run
```

# Dependências Principais

O projeto utiliza:

- Java 17+
- Maven
- JavaFX
- SQLite JDBC

As dependências são baixadas automaticamente pelo Maven.

Não é necessário configurar manualmente o JavaFX na IDE.

# Critérios Atendidos da Atividade

| Requisito | Status |
|----------|---------|
| Programação Orientada a Objetos | ✅ |
| Classes e Objetos | ✅ |
| Encapsulamento | ✅ |
| Organização em Pacotes | ✅ |
| Maven | ✅ |
| JavaFX | ✅ |
| Interface Gráfica | ✅ |
| Arquivos FXML | ✅ |
| JDBC | ✅ |
| Banco SQLite | ✅ |
| CRUD Básico | ✅ |
| Banco Automático | ✅ |

# Possíveis Melhorias Futuras

- Sistema de login;
- Cadastro de usuários;
- Edição completa de tarefas;
- Exclusão de tarefas;
- Datas de vencimento;
- Pesquisa e filtros;
- Tema escuro;
- Integração com API REST;
- Deploy em ambiente cloud.

# Conclusão

O **TaskManager Final** foi desenvolvido como projeto final do módulo intermediário do curso **Capacita Brasil (iRede) - Desenvolvimento Java**, demonstrando a aplicação prática dos conhecimentos adquiridos durante o desenvolvimento.

A aplicação reúne conceitos importantes da linguagem Java, incluindo orientação a objetos, desenvolvimento de interface gráfica com JavaFX, persistência de dados utilizando JDBC, banco SQLite, organização em camadas e gerenciamento de dependências com Maven.

O projeto demonstra a construção de uma solução funcional e estruturada, aplicando conceitos importantes do ecossistema Java moderno, além de servir como base para futuras melhorias e expansão de funcionalidades.

# Contribuição

Se quiser contribuir com feedback ou sugestões, fique à vontade para abrir uma **Issue** ou enviar uma **Pull Request**.

## Contribuição

Se quiser contribuir com feedback ou sugestões, fique à vontade para abrir uma **[Issue](https://github.com/isaias-oliveira-fullstack/TaskManager-Final/issues)** ou **[enviar ideias](https://github.com/isaias-oliveira-fullstack/TaskManager-Final/pulls)**. 

## Licença

Este projeto está licenciado sob a **Licença MIT**.

Veja o arquivo **[LICENSE](./LICENSE)** para mais detalhes.

## Autor

Projeto desenvolvido por **Isaias Oliveira**.  
Conecte-se comigo no **[in/isaias-oliveira-dev](https://www.linkedin.com/in/isaias-oliveira-dev/)**