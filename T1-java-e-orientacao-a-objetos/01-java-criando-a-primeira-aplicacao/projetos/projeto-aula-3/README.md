# Simulador de investimento mês a mês

Meu terceiro projeto em Java, feito depois da aula 3. Nos projetos 1 e 2, os valores da minha carteira de investimentos estavam fixos no código. Agora o programa conversa com o usuário: pergunta o saldo, a ação e o perfil de investimento, e mostra o dinheiro crescendo mês a mês.

## O que eu fiz

Um exemplo de uso (o usuário digitou `10000,00`, `itau`, `moderado` e `6`):

```
Bem-vindo ao painel de investimento!
Aqui nós cuidamos dos seus investimentos. É só colocar as informações e você terá os seus dados.
Qual é o seu saldo?
10000,00
Qual ação você deseja comprar?
PETR4:      R$ 41,79
Itaú:       R$ 42,34
Vale S.A.:  R$ 57,09
itau
Você escolheu a ação Itaú
Qual é o seu perfil de investimento?
conservador: 10% ao ano
moderado: 12% ao ano
arrojado: 15% ao ano
Qual?
moderado
Você escolheu o perfil moderado.
Quantos meses você quer simular?
6
==============================
    SIMULADOR DE INVESTIMENTO
==============================
Saldo disponível: R$ 10000,00
Ação: Itaú
Preço por ação: R$ 42,34
Rendimento esperado ao ano: 12%
Quantos meses quer simular: 6

Você comprou 236 ações e investiu R$ 9992,24
Sobrou R$ 7,76 no saldo.

Mês 1: R$ 10092,16
Mês 2: R$ 10193,08
Mês 3: R$ 10295,01
Mês 4: R$ 10397,97
Mês 5: R$ 10501,94
Mês 6: R$ 10606,96

Lucro em 6 meses: R$ 614,72
```

## Por que eu fiz assim

- Em vez de o usuário digitar o nome e o preço de qualquer ação, deixei três para escolher (PETR4, Itaú e Vale), cada uma com o seu preço. Usei um `switch` para isso, e ele aceita mais de um jeito de escrever, como `itau` e `itaú`.
- O rendimento vem do perfil do investidor: conservador (10% ao ano), moderado (12%) ou arrojado (15%). Achei mais natural escolher um perfil do que digitar uma porcentagem. Também fiz isso com um `switch`.
- Se o usuário digitar uma ação ou um perfil que não existe, o programa avisa e usa uma opção padrão, em vez de parar.
- O saldo aceita vírgula ou ponto (`10000,00` ou `10000.00`), porque no Brasil a gente escreve com vírgula, e o Java só entende ponto. Por isso troco a vírgula por ponto antes de converter o texto em número.
- As contas da compra são feitas em centavos, com números inteiros. Com `double`, a conta 292,53 / 41,79 dava 6,999... em vez de 7, e o `(int)` cortava para 6 ações. Em centavos, 29253 / 4179 dá 7 certinho.
- Se o saldo não dá para comprar nenhuma ação, o programa avisa e encerra, em vez de mostrar uma simulação com zero ações.
- Para a conta de cada mês, dividi o rendimento do ano por 12. É uma simplificação: 12% ao ano vira 1% ao mês. A cada mês, o valor cresce em cima do valor do mês anterior. Fiz isso com um `for` que vai do mês 1 até o número de meses que o usuário escolheu.

## Como rodar

O programa espera o usuário digitar, então é melhor rodar pelo terminal:

```
cd src
javac Simulador.java
java Simulador
```

## O que aprendi

- O `Scanner` lê o que o usuário digita. O `nextLine()` lê a linha inteira como texto, e o `nextInt()` lê um número inteiro.
- O `trim()` tira os espaços das pontas e o `toLowerCase()` deixa tudo minúsculo. Assim, `Itau`, `ITAU` e `itau` viram a mesma coisa.
- O `switch` com `->` escolhe um caminho para cada valor, e o `default` cuida do que não estava previsto.
- O `if` com `return` encerra o programa mais cedo quando os dados não fazem sentido.
- O `double` guarda números quebrados de forma aproximada, e isso dá erro em conta de dinheiro. Por isso, para dinheiro, é melhor fazer a conta em centavos com `long`.
- O `for` repete uma conta um número certo de vezes, e o valor de uma volta é usado na próxima.
