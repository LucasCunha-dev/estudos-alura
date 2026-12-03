# Minha carteira com menu

Meu quarto projeto em Java, o que fecha o curso. Nos projetos anteriores, o programa fazia uma simulação e acabava. Agora a carteira fica aberta com um menu: guarda o saldo e as ações que eu comprei, e muda a cada operação, até eu escolher sair.

## O que eu fiz

O menu tem cinco opções: ver a carteira, depositar, comprar ações, vender ações e simular o rendimento.

Um exemplo de uso (o usuário digitou `Lucas`, `1000`, comprou 10 ações do Itaú e depois pediu para ver a carteira):

```
Bem-vindo à sua carteira de investimentos!
Qual é o seu nome?
Qual é o seu saldo inicial?

╔════════════════════════════════════════════╗
║               MINHA CARTEIRA               ║
╠════════════════════════════════════════════╣
║                                            ║
║   [1]  Ver minha carteira                  ║
║   [2]  Depositar                           ║
║   [3]  Comprar ações                       ║
║   [4]  Vender ações                        ║
║   [5]  Simular rendimento                  ║
║   [0]  Sair                                ║
║                                            ║
╚════════════════════════════════════════════╝
Digite a opção desejada:
Qual ação você quer comprar?
[1] PETR4  R$ 41,79  (você tem 0)
[2] Itaú   R$ 42,34  (você tem 0)
[3] Vale   R$ 57,09  (você tem 0)
Quantas ações de Itaú você quer comprar?
Compra feita! 10 ações de Itaú por R$ 423,40. Novo saldo: R$ 576,60

(menu de novo, escolhi a opção 1)

╔════════════════════════════════════════════╗
║  CARTEIRA DE LUCAS                         ║
╠════════════════════════════════════════════╣
║  Saldo ........... R$               576,60 ║
║  PETR4 ...      0 ações  R$           0,00 ║
║  Itaú ....     10 ações  R$         423,40 ║
║  Vale ....      0 ações  R$           0,00 ║
╠════════════════════════════════════════════╣
║  Total investido . R$               423,40 ║
╚════════════════════════════════════════════╝
```

## Por que eu fiz assim

- O menu fica num `while` que só para quando a opção é 0, igual ao desafio da conta bancária da aula. Cada opção é um caso de um `switch`.
- Continuei fazendo as contas de dinheiro em centavos, com `long`, como no projeto 3. Assim não aparece erro de arredondamento do `double` no saldo.
- O saldo e o depósito aceitam vírgula ou ponto, e eu confiro o texto antes de converter. Se o usuário digitar algo que não é valor, o programa avisa em vez de quebrar.
- Comprar e vender começam do mesmo jeito (escolher a ação e a quantidade), então juntei os dois no mesmo caso (`case 3, 4`) e só no final um `if` decide se é compra ou venda. Assim não repeti o mesmo código duas vezes.
- Na compra, se o saldo não dá, o programa mostra quanto custaria e quantas ações dá para comprar com o que eu tenho. Na venda, não deixa vender mais ações do que eu tenho.
- Se a opção do menu não for um número, coloco -1 nela, para o programa não confundir com o 0 e sair sozinho.
- A simulação usa o total investido nas ações e o mesmo laço mês a mês do projeto 3, com o perfil conservador, moderado ou arrojado.
- Fiz a tela da carteira com um bloco de texto e o `printf` alinhando os valores (`%-29s`, `%6d`, `%,20.2f`), para parecer um painel.

## Como rodar

O programa espera o usuário digitar, então é melhor rodar pelo terminal:

```
cd src
javac ProjetoFinal.java
java ProjetoFinal
```

## O que aprendi

- Um `while` com um `switch` dentro é a base de um programa de menu.
- O `case` pode ter mais de um valor (`case 3, 4`), e o `continue` volta direto para o começo do laço, pulando o resto.
- O `hasNextInt()` confere se o usuário digitou um número antes de ler, e o `nextLine()` depois do `nextInt()` limpa o Enter que sobra.
- O `matches()` confere se um texto tem o formato certo, como um valor com até duas casas depois da vírgula.
- As variáveis criadas antes do `while` guardam o estado da carteira entre uma opção e outra.
- No `printf`, o número no meio do `%` define a largura do campo, e o `-` alinha o texto à esquerda.
