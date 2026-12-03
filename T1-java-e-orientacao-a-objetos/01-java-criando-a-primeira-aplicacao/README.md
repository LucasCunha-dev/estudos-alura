# Java: criando a sua primeira aplicação

Este é o meu primeiro curso de Java, que estou fazendo na Alura. Estou começando a estudar back-end e escolhi o Java porque é a linguagem que mais aparece nas vagas de estágio que eu quero.

O curso tem 4 aulas e passa pelo básico: preparar o ambiente, compilar e rodar um programa, variáveis e tipos, ler o que o usuário digita, `if` e laços. [Página do curso](https://www.alura.com.br/curso-online-java-criando-primeira-aplicacao)

## Como eu estou estudando

No fim de cada aula, faço um projeto pequeno sozinho, usando o que aprendi até ali. Cada projeto fica numa pasta própria dentro de `projetos`, com o código e um README explicando o que eu fiz e por quê. O código que escrevo acompanhando os vídeos fica em `codigo-das-aulas`.

Faço o commit de cada projeto quando termino. Assim, este repositório vai mostrando a minha evolução aula por aula.

## Aulas e projetos

| Aula | O que a aula ensina | Meu projeto |
|---|---|---|
| 1. Primeiro programa em Java | preparar o ambiente, o primeiro programa, compilação e o arquivo .class | [Tela de boas-vindas da carteira de investimentos](projetos/projeto-aula-1) |
| 2. Construindo o catálogo de filmes | variáveis, tipos, textos e conversão de valores | [Compra de ações com o saldo da carteira](projetos/projeto-aula-2) |
| 3. Controlando o fluxo da aplicação | decisões com `if`, leitura de dados e laços | [Simulador de investimento mês a mês](projetos/projeto-aula-3) |
| 4. Consolidando conhecimentos | juntar tudo num programa de conta bancária com menu de opções | [Minha carteira com menu](projetos/projeto-aula-4) |

## O que aprendi no curso

Neste curso eu montei, projeto a projeto, uma carteira de investimentos que roda no terminal, com menu, compra, venda e simulação. Cada projeto usou o anterior como base.

- **Ambiente e compilação:** o `javac` transforma o `.java` em `.class`, e o `java` roda o `.class`. O nome da classe precisa ser igual ao nome do arquivo.
- **Variáveis e tipos:** `int` e `long` para números inteiros, `double` para números quebrados, `char` para uma letra e `String` para texto. A conversão `(int)` corta a parte decimal.
- **Saída formatada:** `printf` e `formatted()` com `%d`, `%.2f`, `%,.2f` e `%s`, e blocos de texto com `"""` para telas maiores.
- **Ler o usuário:** o `Scanner` com `nextLine()`, `nextInt()` e `hasNextInt()`.
- **Decisões:** `if`, `else` e o `switch` com `->`.
- **Repetição:** `for` quando sei quantas vezes repetir, `while` quando depende do usuário.
- **Dinheiro:** o `double` erra em contas de dinheiro, então passei a fazer as contas em centavos com `long`.

O próximo curso é "Java: aplicando a Orientação a Objetos", onde a carteira deixa de ser um arquivo só e passa a ter classes.
