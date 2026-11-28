# Atividade Individual — Teste de Caixa Branca e Revisão de Código-Fonte

## 1. Introdução

Este trabalho tem como objetivo analisar um código Java legado responsável pela autenticação de usuários utilizando JDBC (Java Database Connectivity).

A atividade contempla a análise estática do código original, a modelagem do fluxo de controle, o cálculo da complexidade ciclomática, a identificação de caminhos básicos independentes, a elaboração e execução de testes e a comparação entre a implementação original e a versão revisada.

A revisão busca identificar problemas de qualidade, segurança, confiabilidade e manutenção, propondo melhorias e verificando o comportamento da implementação revisada por meio de testes reproduzíveis.

## 2. Identificação do cenário

- **Instituição:** Centro Universitário Facens.
- **Disciplina:** UX/UI e Testes de Software.
- **Modalidade:** Individual.
- **Cenário:** 1 — Autenticação com JDBC.
- **Linguagem:** Java.
- **Tecnologia:** JDBC (Java Database Connectivity).
- **Métodos analisados:** `abrirConexao()` e `autenticar(String usuario, String senha)`.

## 3. Estrutura do projeto

O projeto foi organizado de forma a separar o código original, a implementação revisada, os testes, os diagramas e as evidências.

```text
atividade-caixa-branca/
├── original/
│   └── AutenticacaoLegada.java
├── revisado/
│   ├── AutenticacaoRevisada.java
│   └── RepositorioUsuarios.java
├── testes/
│   ├── RepositorioUsuariosFake.java
│   └── TesteValidacao.java
├── diagramas/
│   ├── grafo_abrirConexao.drawio.xml
│   ├── grafo_abrirConexao.png
│   ├── grafo_autenticar.drawio.xml
│   └── grafo_autenticar.png
├── evidencias/
│   └── evidencia_10_testes_aprovados.png
├── PLANO_DE_TESTE.xlsx
└── README.md
```

O código-base original foi preservado na pasta `original/`, enquanto as melhorias foram implementadas separadamente na pasta `revisado/`.

## 4. Instruções de execução

### 4.1 Pré-requisitos

- Java Development Kit (JDK) 11 ou superior.
- Terminal ou PowerShell.
- Editor de código, como Visual Studio Code.

Para executar os testes simulados, não é necessário instalar ou configurar um servidor MySQL.

### 4.2 Compilação

A partir da pasta principal do projeto, execute:

```powershell
javac revisado/RepositorioUsuarios.java revisado/AutenticacaoRevisada.java testes/RepositorioUsuariosFake.java testes/TesteValidacao.java
```

### 4.3 Execução dos testes

No Windows, execute:

```powershell
java -cp "revisado;testes" TesteValidacao
```

Em sistemas Linux ou macOS, utilize:

```bash
java -cp "revisado:testes" TesteValidacao
```

O programa executa os testes de validação, autenticação simulada, tratamento de erros e consistência do estado de autenticação.

### 4.4 Utilização da versão revisada com JDBC

A classe `AutenticacaoRevisada` também permite utilização com um banco de dados real por meio de seu construtor padrão.

Para isso, é necessário:

- Disponibilizar um banco de dados compatível com JDBC.
- Disponibilizar o driver JDBC correspondente.
- Configurar uma tabela `usuarios` compatível com a consulta implementada.
- Configurar as variáveis de ambiente `DB_URL`, `DB_USER` e `DB_PASSWORD`.

Exemplo de configuração no PowerShell:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/loja"
$env:DB_USER = "usuario_teste"
$env:DB_PASSWORD = "senha_de_teste"
```

Os valores apresentados são ilustrativos.

A classe revisada deve ser instanciada por uma aplicação Java que utilize o método `autenticar(usuario, senha)`, incluindo o driver JDBC no classpath.

A execução com banco de dados real não foi realizada neste trabalho. Os testes foram executados por meio de um repositório simulado.

## 5. Análise estática

A análise estática foi realizada sobre o código original, antes de qualquer alteração.

Foram identificados problemas relacionados à documentação, organização, responsabilidades, segurança, tratamento de exceções, validação de entradas, gerenciamento de recursos e consistência do estado da aplicação.

Os principais problemas encontrados foram:

- Documentação insuficiente dos métodos.
- Credenciais do banco de dados diretamente no código-fonte.
- Possibilidade de SQL Injection.
- Ausência de validação das entradas.
- Recursos JDBC sem fechamento adequado.
- Exceções capturadas e silenciosamente ignoradas.
- Possibilidade de utilização de uma conexão nula.
- Ausência de reinicialização dos atributos de autenticação.
- Dependência direta do banco de dados, dificultando testes isolados.
- Comparação direta de senhas na consulta SQL.

A análise detalhada, incluindo localização, descrição, categoria, severidade, justificativa, risco e recomendação, está disponível na aba **CAIXA BRANCA (ESTÁTICO)** da planilha:

[PLANO_DE_TESTE.xlsx](PLANO_DE_TESTE.xlsx)

As demais abas do modelo não fazem parte do escopo desta atividade.

## 6. Modelagem do fluxo de controle

Foram elaborados dois grafos de fluxo de controle sobre o código-base original, antes da implementação das correções.

Os métodos analisados foram:

- `abrirConexao()`;
- `autenticar(String usuario, String senha)`.

Os métodos de acesso aos atributos não foram incluídos na modelagem, conforme o enunciado da atividade.

### 6.1 Método abrirConexao()

O método é responsável por estabelecer uma conexão com o banco de dados.

Na implementação original, uma falha durante a tentativa de conexão é capturada pelo bloco `catch`, sem tratamento efetivo, permitindo que o método retorne uma conexão nula.

#### Diagrama de fluxo de controle

![Grafo de abrirConexao](diagramas/grafo_abrirConexao.png)

#### Identificação dos nós

| Nó | Descrição |
|---|---|
| 1 | Início |
| 2 | Inicialização da conexão como `null` |
| 3 | Definição da URL do banco |
| 4 | Execução de `DriverManager.getConnection(url)` |
| 5 | Bloco `catch` — erro ignorado |
| 6 | Retorno da conexão |
| 7 | Fim |

#### Identificação das arestas

| Aresta | Origem → Destino |
|---|---|
| A1 | 1 → 2 |
| A2 | 2 → 3 |
| A3 | 3 → 4 |
| A4 | 4 → 5 |
| A5 | 4 → 6 |
| A6 | 5 → 6 |
| A7 | 6 → 7 |

#### Complexidade ciclomática

- Número de nós (N): 7
- Número de arestas (E): 7
- Componentes conectados (P): 1

Fórmula:

V(G) = E - N + 2P

Aplicação:

V(G) = 7 - 7 + 2(1)

**V(G) = 2**

#### Verificação alternativa

Considerando os desvios de fluxo, existe uma bifurcação no nó 4, correspondente à execução normal ou à ocorrência de uma exceção durante a abertura da conexão.

V(G) = 1 + 1

**V(G) = 2**

O resultado confirma o valor obtido pela fórmula principal.

#### Caminhos básicos independentes

| Caminho | Sequência de nós | Condição de execução |
|---|---|---|
| AC-P1 | 1 → 2 → 3 → 4 → 6 → 7 | Conexão estabelecida com sucesso. |
| AC-P2 | 1 → 2 → 3 → 4 → 5 → 6 → 7 | Exceção durante a tentativa de conexão. |

Foram identificados dois caminhos básicos independentes, compatíveis com a complexidade ciclomática calculada.

### 6.2 Método autenticar()

O método é responsável por obter uma conexão, construir uma consulta SQL, verificar as credenciais informadas e atualizar os atributos de autenticação.

Na implementação original, a consulta é construída por concatenação de strings, sem validação das entradas e sem reinicialização adequada do estado de autenticação.

#### Diagrama de fluxo de controle

![Grafo de autenticar](diagramas/grafo_autenticar.png)

#### Identificação dos nós

| Nó | Descrição |
|---|---|
| 1 | Início |
| 2 | Chamada do método `abrirConexao()` |
| 3 | Construção da consulta SQL |
| 4 | Criação do `Statement` e execução da consulta |
| 5 | Verificação de `resultado.next()` |
| 6 | Recuperação do nome e atualização dos atributos |
| 7 | Bloco `catch` — erro ignorado |
| 8 | Retorno do atributo `autenticado` |
| 9 | Fim |

#### Identificação das arestas

| Aresta | Origem → Destino |
|---|---|
| A1 | 1 → 2 |
| A2 | 2 → 3 |
| A3 | 3 → 4 |
| A4 | 4 → 5 |
| A5 | 4 → 7 |
| A6 | 5 → 6 |
| A7 | 5 → 7 |
| A8 | 5 → 8 |
| A9 | 6 → 7 |
| A10 | 6 → 8 |
| A11 | 7 → 8 |
| A12 | 8 → 9 |

#### Complexidade ciclomática

- Número de nós (N): 9
- Número de arestas (E): 12
- Componentes conectados (P): 1

Fórmula:

V(G) = E - N + 2P

Aplicação:

V(G) = 12 - 9 + 2(1)

**V(G) = 5**

#### Verificação alternativa

Para a verificação alternativa, foram considerados os desvios normais e excepcionais presentes no grafo.

A contribuição de cada nó com múltiplas saídas é calculada pelo número de saídas menos um.

- Nó 4: duas saídas, contribuição de 1.
- Nó 5: três saídas, contribuição de 2.
- Nó 6: duas saídas, contribuição de 1.

Portanto:

V(G) = 1 + 1 + 2 + 1

**V(G) = 5**

O resultado confirma o valor obtido pela fórmula principal.

#### Caminhos básicos independentes

| Caminho | Sequência de nós | Condição de execução |
|---|---|---|
| AU-P1 | 1 → 2 → 3 → 4 → 5 → 8 → 9 | Nenhum registro correspondente às credenciais. |
| AU-P2 | 1 → 2 → 3 → 4 → 5 → 6 → 8 → 9 | Registro encontrado e atributos atualizados. |
| AU-P3 | 1 → 2 → 3 → 4 → 7 → 8 → 9 | Exceção durante a criação do Statement ou execução da consulta. |
| AU-P4 | 1 → 2 → 3 → 4 → 5 → 7 → 8 → 9 | Exceção durante a verificação do resultado. |
| AU-P5 | 1 → 2 → 3 → 4 → 5 → 6 → 7 → 8 → 9 | Exceção durante a recuperação do nome do usuário. |

Foram identificados cinco caminhos básicos independentes, compatíveis com a complexidade ciclomática calculada.

No código original, os caminhos que não atualizam os atributos podem retornar um estado de autenticação anterior, caso a mesma instância já tenha realizado uma autenticação bem-sucedida.

### 6.3 Convenções de modelagem

Os grafos representam os comandos sequenciais, as decisões explícitas, os retornos e os possíveis desvios excepcionais relevantes dos métodos analisados.

No método `abrirConexao()`, foi considerado o desvio excepcional da operação `DriverManager.getConnection(url)` para o bloco `catch`, incluindo possíveis falhas de conexão representadas por `SQLException`.

No método `autenticar()`, foram representados os desvios excepcionais associados às seguintes operações:

- `conexao.createStatement()`;
- `comando.executeQuery(sql)`;
- `resultado.next()`;
- `resultado.getString("nome")`.

As operações `createStatement()` e `executeQuery(sql)` foram agrupadas em um único nó, compartilhando uma mesma aresta excepcional.

Uma conexão nula também pode provocar uma `NullPointerException` durante a criação do `Statement`, representada pelo desvio do nó 4 para o nó 7.

As exceções associadas à verificação e à recuperação do resultado foram representadas por arestas distintas.

Não existem estruturas de repetição, comandos `break` ou estruturas `switch` nos métodos analisados.

Os comandos `return` foram representados como nós específicos, conectados ao nó de saída.

### 6.4 Interação entre os métodos

O método `autenticar()` depende diretamente do método `abrirConexao()` para acessar o banco de dados.

Caso a abertura da conexão falhe, a implementação original pode retornar `null`. Posteriormente, a tentativa de criar um `Statement` utilizando essa referência pode provocar uma exceção.

Como os dois métodos possuem blocos `catch` que ignoram os erros, a aplicação não informa adequadamente a causa da falha.

Essa interação representa um problema de confiabilidade e dificulta a identificação de erros durante a autenticação.

### 6.5 Resumo da complexidade ciclomática

| Método | Nós | Arestas | Componentes | V(G) |
|---|---:|---:|---:|---:|
| `abrirConexao()` | 7 | 7 | 1 | 2 |
| `autenticar()` | 9 | 12 | 1 | 5 |

Os valores foram calculados exclusivamente sobre a implementação original.

## 7. Implementação revisada

A versão revisada foi desenvolvida com o objetivo de corrigir os principais problemas identificados durante a análise estática.

As melhorias implementadas incluem:

- Substituição das credenciais fixas por variáveis de ambiente.
- Validação da configuração necessária para a conexão.
- Utilização de `PreparedStatement` para parametrizar a consulta SQL.
- Validação de entradas nulas, vazias ou compostas apenas por espaços.
- Utilização de `try-with-resources` para fechamento automático dos recursos JDBC.
- Propagação de exceções, evitando capturas silenciosas.
- Reinicialização dos atributos de autenticação antes de cada tentativa.
- Criação da interface `RepositorioUsuarios`.
- Implementação de um repositório simulado para execução de testes independentes de um banco de dados real.

### 7.1 Repositório simulado

A interface `RepositorioUsuarios` permite fornecer uma implementação alternativa de acesso aos dados durante os testes.

A classe `RepositorioUsuariosFake` simula os seguintes comportamentos:

- Credenciais corretas.
- Usuário inexistente.
- Senha incorreta.
- Exceção durante a consulta.

A utilização desse test double permite verificar a lógica de autenticação da versão revisada de maneira controlada e reproduzível.

## 8. Planejamento e execução dos testes

Os testes foram implementados na classe `TesteValidacao.java`.

Foram considerados cenários normais, entradas inválidas, condições de borda, erros simulados e consistência dos atributos de autenticação.

### 8.1 Matriz de casos de teste

Os identificadores AC-P1, AC-P2 e AU-P1 a AU-P5 correspondem aos caminhos do código original.

Como os testes foram executados sobre a versão revisada, a associação com os caminhos originais representa uma correspondência comportamental, e não uma comprovação de cobertura estrutural direta do código legado.

| ID | Método | Caminho relacionado | Entrada | Pré-condição | Resultado esperado | Resultado observado | Situação | Evidência |
|---|---|---|---|---|---|---|---|---|
| T01 | `autenticar()` | Novo fluxo de validação | `null` / `senha` | Nova instância | Lançar `IllegalArgumentException` | Exceção esperada capturada | PASSOU | E01 |
| T02 | `autenticar()` | Novo fluxo de validação | `""` / `senha` | Nova instância | Lançar `IllegalArgumentException` | Exceção esperada capturada | PASSOU | E01 |
| T03 | `autenticar()` | Novo fluxo de validação | `usuario` / `null` | Nova instância | Lançar `IllegalArgumentException` | Exceção esperada capturada | PASSOU | E01 |
| T04 | `autenticar()` | Novo fluxo de validação | `usuario` / `""` | Nova instância | Lançar `IllegalArgumentException` | Exceção esperada capturada | PASSOU | E01 |
| T05 | `autenticar()` | Novo fluxo de validação | `""` / `senha` | Nova instância | Estado não autenticado e último usuário nulo | Estado esperado confirmado | PASSOU | E01 |
| T06 | `autenticar()` | Equivalente a AU-P2 | `vitoria` / `123456` | Repositório falso configurado | Retornar `true` | Retornou `true` | PASSOU | E01 |
| T07 | `autenticar()` | Equivalente a AU-P1 | `desconhecido` / `123456` | Repositório falso configurado | Retornar `false` | Retornou `false` | PASSOU | E01 |
| T08 | `autenticar()` | Equivalente a AU-P1 | `vitoria` / `senhaerrada` | Repositório falso configurado | Retornar `false` | Retornou `false` | PASSOU | E01 |
| T09 | `autenticar()` | Análogo a AU-P3 | `erro` / `123456` | Repositório falso configurado para lançar exceção | Propagar `SQLException` | Exceção esperada capturada | PASSOU | E01 |
| T10 | `autenticar()` | Equivalente a AU-P2 seguido de AU-P1 | Login correto seguido de senha incorreta | Mesma instância com repositório falso | Estado não autenticado e último usuário nulo | Estado esperado confirmado | PASSOU | E01 |

### 8.2 Planejamento dos caminhos dependentes de recursos externos

Alguns caminhos do código original dependem diretamente do comportamento do banco de dados e dos objetos JDBC.

| Caminho | Condição necessária | Estratégia de teste | Situação |
|---|---|---|---|
| AC-P1 | Conexão estabelecida | Banco de teste local ou driver JDBC simulado | Não executado |
| AC-P2 | Falha de conexão | Banco indisponível ou driver JDBC configurado para lançar exceção | Não executado |
| AU-P1 | Consulta sem registros | Repositório falso retornando `null` | Comportamento equivalente testado |
| AU-P2 | Consulta com registro | Repositório falso retornando um nome | Comportamento equivalente testado |
| AU-P3 | Falha na consulta | Repositório falso lançando `SQLException` | Falha genérica simulada |
| AU-P4 | Falha em `ResultSet.next()` | Objeto `ResultSet` simulado | Não executado |
| AU-P5 | Falha em `ResultSet.getString()` | Objeto `ResultSet` simulado | Não executado |

Os caminhos excepcionais específicos de JDBC podem ser testados futuramente por meio de objetos simulados, mocks ou um banco de dados de teste.

O repositório falso utilizado neste trabalho simula o resultado da consulta, mas não reproduz individualmente todas as operações internas do JDBC.

### 8.3 Resultados da execução

A execução do programa de testes apresentou a seguinte saída:

```text
=== TESTES DE VALIDAÇÃO ===
PASSOU: Usuário nulo
PASSOU: Usuário vazio
PASSOU: Senha nula
PASSOU: Senha vazia
PASSOU: Estado após entrada inválida

=== TESTES DE AUTENTICAÇÃO ===
PASSOU: Credenciais corretas
PASSOU: Usuário inexistente
PASSOU: Senha incorreta
PASSOU: Erro durante consulta
PASSOU: Limpeza do estado após falha
```

### 8.4 Resumo dos resultados

| Indicador | Resultado |
|---|---:|
| Total de testes executados | 10 |
| Testes aprovados | 10 |
| Testes reprovados | 0 |
| Taxa de aprovação dos testes executados | 100% |

A taxa de aprovação refere-se exclusivamente aos dez testes implementados e não representa cobertura estrutural de 100% dos caminhos do código original.

### 8.5 Evidências

A evidência E01 corresponde à captura de tela da execução dos dez testes.

![E01 - Execução dos dez testes](evidencias/evidencia_10_testes_aprovados.png)

Os comandos apresentados na seção de execução permitem reproduzir os testes.

## 9. Comparação entre o código original e o revisado

| Aspecto | Código original | Código revisado |
|---|---|---|
| Credenciais do banco | Fixas no código-fonte | Variáveis de ambiente |
| Segurança da consulta | Concatenação de strings | Consulta parametrizada |
| Validação de entradas | Ausente | Validação implementada |
| Configuração do banco | Sem validação específica | Validação das variáveis de ambiente |
| Gerenciamento de recursos | Recursos sem fechamento adequado | Fechamento automático |
| Tratamento de exceções | Erros ignorados | Exceções propagadas |
| Estado de autenticação | Pode preservar autenticação anterior | Reiniciado a cada tentativa |
| Testabilidade | Dependência direta do banco | Interface e repositório simulado |
| Legibilidade | Responsabilidades concentradas | Separação parcial de responsabilidades |
| Confiabilidade | Possibilidade de falhas silenciosas | Falhas identificáveis pelo chamador |

### 9.1 Segurança

A utilização de `PreparedStatement` evita a concatenação direta das entradas na consulta SQL, reduzindo o risco de SQL Injection.

A substituição das credenciais fixas por variáveis de ambiente também evita que as credenciais utilizadas pela versão revisada sejam diretamente armazenadas no código-fonte.

### 9.2 Confiabilidade

A reinicialização dos atributos antes de cada tentativa evita que uma autenticação anterior permaneça válida após uma tentativa malsucedida.

O teste T10 verifica o estado dos atributos após uma tentativa com credenciais incorretas realizada posteriormente a uma autenticação válida.

### 9.3 Tratamento de erros

A implementação revisada permite que exceções sejam propagadas ao chamador, evitando que falhas sejam silenciosamente ignoradas.

O teste T09 verifica a propagação de uma exceção SQL simulada.

### 9.4 Legibilidade e manutenção

A utilização de uma interface de repositório facilita a substituição da implementação de acesso aos dados durante os testes.

A validação explícita das entradas e a organização do fluxo de autenticação também tornam o comportamento da aplicação mais previsível.

### 9.5 Complexidade ciclomática

Os valores de complexidade ciclomática do código original foram calculados conforme os grafos apresentados.

A versão revisada introduziu novas condições relacionadas à validação das entradas, à configuração do banco e à utilização do repositório simulado.

Essas alterações modificam a estrutura do fluxo de controle e podem aumentar a quantidade de decisões, apesar de melhorarem a segurança e a confiabilidade.

Não foi realizado um cálculo numérico da complexidade ciclomática da versão revisada, pois o escopo obrigatório da modelagem corresponde ao código-base original.

## 10. Limitações e melhorias futuras

Os testes foram executados utilizando um repositório simulado, sem comunicação efetiva com um servidor MySQL.

Portanto, não foram verificadas diretamente:

- A abertura de uma conexão JDBC real.
- A execução efetiva da consulta parametrizada no banco.
- A liberação dos recursos JDBC durante uma conexão real.
- As exceções específicas de cada operação do `ResultSet`.
- A cobertura estrutural integral dos caminhos do código original.
- A reprodução dinâmica dos defeitos do código legado.

As correções relacionadas ao JDBC foram avaliadas por inspeção do código revisado.

Além disso, a consulta revisada ainda realiza comparação direta de senhas, mantendo compatibilidade com a estrutura de dados apresentada no código-base.

Para uma aplicação em produção, recomenda-se implementar armazenamento seguro de senhas utilizando algoritmos de hash apropriados, como BCrypt ou Argon2.

Também são propostas como melhorias futuras:

- Implementação de testes de integração com banco de dados local.
- Utilização de mocks específicos para objetos JDBC.
- Testes adicionais de segurança.
- Testes de entradas compostas apenas por espaços.
- Testes de reinicialização do estado após exceções.
- Ampliação da documentação dos métodos.

## 11. Conclusão

A realização desta atividade permitiu identificar problemas de qualidade, segurança e confiabilidade em um código Java legado responsável pela autenticação de usuários utilizando JDBC.

A análise estática evidenciou problemas relacionados à exposição de credenciais, possibilidade de SQL Injection, ausência de validação de entradas, gerenciamento inadequado de recursos, tratamento insuficiente de exceções e inconsistência no estado de autenticação.

A modelagem do fluxo de controle permitiu identificar a complexidade ciclomática dos dois métodos analisados, resultando em V(G) = 2 para `abrirConexao()` e V(G) = 5 para `autenticar()`.

A implementação revisada incorporou melhorias destinadas a reduzir os riscos identificados e facilitar a execução de testes independentes de recursos externos.

Os dez testes implementados foram executados com sucesso, demonstrando o comportamento esperado nos cenários de validação, autenticação simulada, tratamento de erros e consistência do estado.

Conclui-se que a análise de caixa branca, associada à revisão de código e à execução de testes, contribui para a melhoria da segurança, da confiabilidade e da manutenibilidade de sistemas existentes.

## 12. Referências

- ORACLE. Java Documentation. Disponível em: https://docs.oracle.com/en/java/

- ORACLE. JDBC Basics. Disponível em: https://docs.oracle.com/javase/tutorial/jdbc/basics/

- ORACLE. Using Prepared Statements. Disponível em: https://docs.oracle.com/javase/tutorial/jdbc/basics/prepared.html

- ORACLE. The try-with-resources Statement. Disponível em: https://docs.oracle.com/javase/tutorial/essential/exceptions/tryResourceClose.html