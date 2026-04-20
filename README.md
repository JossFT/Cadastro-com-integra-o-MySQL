Sistema de Gestão Acadêmica (Java + MySQL)

Este projeto foi desenvolvido como parte das atividades práticas da disciplina de **Programação Orientada a Objetos** no curso de **Análise e Desenvolvimento de Sistemas (UNINOVE)**. O sistema realiza o cadastro de Alunos e Professores, integrando uma interface gráfica (Swing) com persistência em banco de dados relacional.

Funcionalidades
- **Cadastro de Alunos:** Registro de RA, nome, curso e nota do vestibular.
- **Cadastro de Professores:** Registro de matrícula, nome, salário e data de contratação.
- **Endereço Completo:** Implementação de composição de objetos para gestão de endereços (CEP, Logradouro, Número, etc).
- **Persistência:** Integração completa com MySQL via JDBC.

Tecnologias Utilizadas
- **Linguagem:** Java 17
- **Banco de Dados:** MySQL 8.0
- **IDE:** Visual Studio Code (Java Extension Pack)
- **Interface:** Java Swing (GUI)

Arquitetura do Projeto
O projeto segue o padrão **DAO (Data Access Object)** para separar a lógica de negócio da comunicação com o banco de dados:
- `src/model`: Classes de entidade (Pessoa, Aluno, Professor, Endereco).
- `src/dao`: Classes responsáveis pelo CRUD no banco de dados.
- `src/view`: Telas da interface gráfica.
- `sql/`: Script de criação das tabelas.
