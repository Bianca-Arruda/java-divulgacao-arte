# Sistema de Divulgação de Arte

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Java_Swing-007396?style=flat&logo=java&logoColor=white" />
  <img src="https://img.shields.io/badge/MySQL-4479A1?style=flat&logo=mysql&logoColor=white" />
  <img src="https://img.shields.io/badge/JDBC-4479A1?style=flat&logo=databricks&logoColor=white" />
  <img src="https://img.shields.io/badge/Maven-C71A36?style=flat&logo=apachemaven&logoColor=white" />
  <img src="https://img.shields.io/badge/NetBeans-1B6AC6?style=flat&logo=apachenetbeanside&logoColor=white" />
</p>

Projeto desenvolvido em Java para a disciplina de Linguagem de Programação I, com o objetivo de cadastrar e gerenciar obras de arte, mostras artísticas e patrocinadores.

## Sobre o projeto

O Sistema de Divulgação de Arte é uma aplicação desktop desenvolvida com Java Swing e conexão com banco de dados MySQL.

O sistema permite organizar informações sobre obras artísticas, registrar mostras e relacionar as obras que fazem parte de cada exposição.

## Funcionalidades

- Cadastro, consulta, alteração e exclusão de obras de arte.
- Cadastro de pinturas, com informações sobre técnica e suporte.
- Cadastro de esculturas, com informações sobre material e peso.
- Cadastro e gerenciamento de mostras artísticas.
- Associação de obras às mostras cadastradas.
- Cadastro e gerenciamento de patrocinadores.
- Armazenamento das informações em banco de dados MySQL.

## Telas do sistema

### Cadastro de obras de arte
![Cadastro de obras](docs/imagens/cadastro-obras.png)

### Cadastro de mostras artísticas
![Cadastro de mostras](docs/imagens/cadastro-mostras.png)

### Cadastro de patrocinadores
![Cadastro de mostras](docs/imagens/cadastro-patrocinadores.png)

### Consulta de obras às mostras associadas
![Obras mostradas](docs/imagens/pesquisar-obras-mostradas.png)

## Tecnologias utilizadas

- Java
- Java Swing
- JDBC
- MySQL
- Maven
- Apache NetBeans

## Estrutura do projeto

O projeto está organizado em quatro pacotes principais:

| Pacote | Descrição |
|---|---|
| `controle` | Classes responsáveis pelo controle das operações e pela comunicação entre as interfaces e as entidades. |
| `entidade` | Classes que representam as obras, pinturas, esculturas, mostras, associações e patrocinadores. |
| `interfaces` | Janelas e painéis utilizados na interação com o sistema. |
| `persistência` | Classe responsável pela conexão com o banco de dados. |

## Banco de dados

O sistema utiliza um banco de dados MySQL chamado `obras`.

As principais tabelas são:

- `ObrasArte`: armazena os dados gerais das obras.
- `ObrasArtePinturas`: armazena informações específicas das pinturas.
- `ObrasArteEsculturas`: armazena informações específicas das esculturas.
- `MostrasArtísticas`: registra as mostras cadastradas.
- `ObrasMostradas`: relaciona as obras às respectivas mostras.
- `Patrocinadores`: armazena os dados dos patrocinadores.

O script SQL para criação das tabelas deve ser executado antes de iniciar a aplicação.

## Como executar

1. Clone este repositório:

   ```bash
   git clone URL_DO_REPOSITORIO
   ```

2. Abra o projeto no Apache NetBeans ou em outra IDE compatível com Maven.

3. Crie o banco de dados `obras` no MySQL.

4. Execute o script SQL disponibilizado no projeto para criar as tabelas.

5. Configure os dados de conexão com o MySQL na classe `BD.java`, localizada no pacote `persistência`.

6. Aguarde a resolução das dependências do Maven e execute o projeto pela IDE.

## Observações

É necessário ter o JDK, o Maven e o MySQL instalados e configurados para executar a aplicação.