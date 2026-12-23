# LeiloesTDSat — Sistema de Gestão para Casa de Leilões

## Sobre o Projeto

O **LeiloesTDSat** é uma aplicação desktop desenvolvida em **Java (Swing)** para informatizar as rotinas de uma **casa de leilões**, permitindo o cadastro de produtos, a consulta de itens listados e o controle de vendas com integração a banco de dados relacional **MySQL/MariaDB**.

Este repositório representa a etapa inicial do versionamento do projeto, estruturado com **Git** e **GitHub** para garantir rastreabilidade, controle de mudanças e boas práticas de gerenciamento de configuração de software.

> **Status:** Funcionalidades das Atividades 2 e 3 implementadas (`cadastroVIEW` como tela principal, cadastro com validação e feedback, listagem integrada ao MySQL `uc11`, venda de produtos e tela `vendasVIEW` com resumo de itens vendidos).

## Tecnologias Utilizadas

- **Linguagem:** Java (Swing / JDBC) — projeto configurado em NetBeans (`javac.source=18`, compatível com JDK 17+)
- **Banco de Dados:** MySQL / MariaDB (`uc11`)
- **Driver JDBC:** MySQL Connector/J (`lib/mysql-connector-java-5.1.47.jar` e `lib/mysql-connector-java-8.0.21.jar`)
- **Build / IDE:** Apache NetBeans (Ant — `build.xml` e `nbproject/`)
- **Controle de Versão:** Git e GitHub (via Git Bash)

## Estrutura do Projeto

```text
sistema-casa-leiloes/
├── .gitignore
├── README.md
├── build.xml
├── manifest.mf
├── database/
│   └── uc11.sql                  # Dump SQL com estrutura e dados iniciais da tabela produtos
├── lib/
│   ├── mysql-connector-java-5.1.47.jar
│   └── mysql-connector-java-8.0.21.jar
├── nbproject/                    # Metadados do projeto NetBeans (private/ ignorado)
└── src/
    ├── ProdutosDAO.java          # Camada de acesso a dados (DAO)
    ├── ProdutosDTO.java          # Objeto de transferência de dados (DTO)
    ├── cadastroVIEW.java / .form # Tela de cadastro de produtos
    ├── conectaDAO.java           # Classe de conexão JDBC com o banco uc11
    ├── listagemVIEW.java / .form # Tela de listagem e venda de produtos
    └── vendasVIEW.java / .form   # Tela de consulta de produtos vendidos
```

## Configuração do Banco de Dados

1. Inicie o serviço **MySQL** ou **MariaDB** (ex.: XAMPP, WAMP ou MySQL Server).
2. Crie o banco de dados `uc11`.
3. Importe o script [`database/uc11.sql`](database/uc11.sql) pelo phpMyAdmin, MySQL Workbench, DBeaver ou linha de comando:
   ```sql
   CREATE DATABASE IF NOT EXISTS uc11 CHARACTER SET utf8mb4;
   ```
   ```bash
   mysql -u root -p uc11 < database/uc11.sql
   ```
4. Confira a URL e credenciais em `src/conectaDAO.java`:
   ```java
   jdbc:mysql://localhost/uc11?user=root&password=
   ```

## Como Abrir e Executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/wtc13carvalho-rgb/sistema-casa-leiloes.git
   ```
2. Abra a pasta do projeto no **Apache NetBeans** (**File → Open Project...**).
3. Certifique-se de que o JDK e os JARs em `lib/` estão reconhecidos nas propriedades do projeto.
4. Execute a classe `cadastroVIEW` (ou `listagemVIEW`).

### Compilação rápida via terminal

```bash
mkdir -p out
javac -encoding UTF-8 -cp lib/mysql-connector-java-8.0.21.jar -d out src/*.java
```

## Funcionalidades Implementadas

- **Tela principal configurada:** `cadastroVIEW` definida em `nbproject/project.properties` (`main.class=cadastroVIEW`).
- **Cadastro de produtos (`ProdutosDAO.cadastrarProduto` + `cadastroVIEW`):** inserção segura via `PreparedStatement` com `try-with-resources`, validação de nome e valor inteiro positivo, mensagens de sucesso/erro (`JOptionPane`) e limpeza automática dos campos.
- **Listagem de produtos (`ProdutosDAO.listarProdutos` + `listagemVIEW`):** consulta `SELECT id, nome, valor, status FROM produtos ORDER BY id`, preenchimento da `JTable` e tratamento visível de erros com log.
- **Correções de bug:** fechamento da tela `listagemVIEW` alterado para `DISPOSE_ON_CLOSE` (não encerra o sistema inteiro) e formatação da mensagem de erro em `conectaDAO`.
- **Venda de produtos (`ProdutosDAO.venderProduto` + `listagemVIEW`):** atualização parametrizada de status para `"Vendido"` (apenas itens ainda disponíveis), validação de ID, feedback via `JOptionPane` e recarregamento automático da tabela.
- **Consulta de vendas (`ProdutosDAO.listarProdutosVendidos` + `vendasVIEW`):** nova tela exibindo apenas itens com status `"Vendido"`, resumo com quantidade e valor total vendido, botões `Atualizar` e `Voltar`, e navegação pelo botão `Consultar Vendas`.

## Controle de Versão

- **Branch principal:** `main`
- **Branch de evolução (Atividade 3):** `melhorias`
- **Histórico de commits:**
  - `Projeto inicial` — código-fonte `LeiloesTDSat`, metadados NetBeans, drivers JDBC em `lib/`, script `database/uc11.sql` e `.gitignore`.
  - `docs: adiciona README.md com documentação inicial do projeto` — documentação inicial do repositório.
  - `feat: define cadastroVIEW como tela principal do projeto` — configuração de `main.class=cadastroVIEW`.
  - `feat: implementa cadastro de produtos no banco de dados com validacao e feedback` — persistência com `PreparedStatement`, validação e mensagens ao usuário.
  - `feat: implementa listagem de produtos a partir do banco de dados` — leitura real do banco `uc11` na `JTable`.
  - `Correção de bug em fechamento da listagem e mensagem de erro de conexão` — `DISPOSE_ON_CLOSE` em `listagemVIEW` e separador de erro em `conectaDAO`.
  - `docs: atualiza README.md com funcionalidades da Atividade 2` — atualização da documentação.
  - `feat: implementa operacao venderProduto em ProdutosDAO` — atualização de status para `"Vendido"`.
  - `feat: implementa venda de produto na tela de listagem` — botão `Vender` com validação e atualização da tabela.
  - `feat: implementa listarProdutosVendidos em ProdutosDAO` — consulta filtrada por `"Vendido"` reutilizando mapeamento.
  - `feat: cria tela vendasVIEW e navegacao pelo botao Consultar Vendas` — nova tela com resumo de vendas e integração.
  - `docs: atualiza README.md com funcionalidades da Atividade 3` — documentação final atualizada.

## Autor

- **Wallace Teixeira Carvalho** (`wtc13carvalho-rgb`)
