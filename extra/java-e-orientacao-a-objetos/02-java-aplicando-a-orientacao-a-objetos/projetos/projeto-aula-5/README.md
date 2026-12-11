# Minha carteira de investimentos

Meu quinto projeto com orientação a objetos, e o último do curso. A aula 5 juntou tudo num projeto só: uma classe mãe, filhas que mudam um comportamento e um método que recebe a mãe e funciona com qualquer filha. Fiz o mesmo com os meus investimentos: criei uma filha nova, a **Poupança**, e uma **Carteira**, que recebe qualquer `Investimento`, soma tudo e diz qual rendeu mais **depois do imposto**.

O resultado surpreende: o investimento com a maior taxa não é o que mais rende.

## A regra da poupança

- **Imposto:** nenhum. A poupança é isenta de imposto de renda.
- **Risco:** o mesmo do CDB e da LCI. É 1 até R$ 250 mil, porque a poupança também é garantida pelo FGC, e 3 acima disso.
- **Taxa:** quando a Selic está acima de 8,5% ao ano, a poupança rende 0,5% ao mês mais a TR. Aqui eu ignorei a TR.

## O que eu fiz

O programa cria três investimentos de R$ 10.000 por 12 meses:

| Investimento | Taxa mensal | Imposto |
|---|---|---|
| CDB (Banco Inter) | 1% | tabela regressiva (20% em 12 meses) |
| LCI | 0,85% | isenta |
| Poupança | 0,5% | isenta |

Ele mostra a ficha dos três e coloca os três na carteira. Depois mostra o resumo e passa os três, mais 100 ações da PETR4, pelo analisador de risco do projeto 4:

```
Investimento: CDB
Valor aplicado: R$ 10000,00
Taxa mensal: 1,00%
Meses de simulação: 12
Banco: Banco Inter
Alíquota de IR: 20,0%

Investimento: LCI
Valor aplicado: R$ 10000,00
Taxa mensal: 0,85%
Meses de simulação: 12

Investimento: Poupança
Valor aplicado: R$ 10000,00
Taxa mensal: 0,50%
Meses de simulação: 12
Isenta de IR: sim

CDB entrou na carteira (lucro líquido: R$ 1014,60)
LCI entrou na carteira (lucro líquido: R$ 1069,06)
Poupança entrou na carteira (lucro líquido: R$ 616,78)

===== Resumo da carteira =====
Investimentos: 3
Total aplicado: R$ 30000,00
Lucro bruto: R$ 2954,09
Imposto: R$ 253,65
Lucro líquido: R$ 2700,44
Rentabilidade líquida: 9,00%
Melhor investimento: LCI

nome: CDB
risco: 1
o nivel do risco é conservador
nome: LCI
risco: 1
o nivel do risco é conservador
nome: Poupança
risco: 1
o nivel do risco é conservador
nome: PETR4
risco: 5
o nivel do risco é arrojado
Risco médio: 2,00
```

## Os arquivos

```
src/
  Main.java
  br/com/lucas/carteira/modelos/Investimento.java
  br/com/lucas/carteira/modelos/Cdb.java
  br/com/lucas/carteira/modelos/LciLca.java
  br/com/lucas/carteira/modelos/Poupanca.java
  br/com/lucas/carteira/modelos/TemRisco.java
  br/com/lucas/carteira/modelos/Acao.java
  br/com/lucas/carteira/calculos/Carteira.java
  br/com/lucas/carteira/calculos/AnalisadorDeRisco.java
```

Os arquivos novos são a `Poupanca` e a `Carteira`. O resto veio do projeto 4. Tirei o `ComparadorDeInvestimentos`, porque a `Carteira` é a versão melhorada dele.

## Por que eu fiz assim

- **`Poupanca` é `extends Investimento implements TemRisco`**, igual à `LciLca`. O `calcularImposto()` devolve 0, e o `getNivelDeRisco()` usa o mesmo `if` do FGC. A diferença é que ela sobrescreve o `mostraFicha()`: primeiro chama o `super.mostraFicha()` e depois acrescenta a linha `Isenta de IR: sim`.
- **O nome da classe vai sem cedilha (`Poupanca`)**, porque nome de classe com acento dá dor de cabeça. O nome que aparece na tela continua sendo "Poupança".
- **A `Carteira` tem 7 atributos, todos `private`:** a quantidade, os quatro totais (aplicado, lucro bruto, imposto e lucro líquido), o nome do melhor e o lucro do melhor. Ela tem getter para 4 deles e **nenhum setter**. Os totais só mudam quando um investimento entra na carteira. Se tivesse `setTotalAplicado`, qualquer um poderia escrever um total que não bate com os investimentos.
- **O `adiciona(Investimento investimento)` recebe a mãe.** Por isso ele aceita CDB, LCI e Poupança sem saber qual é. Ele calcula o lucro líquido uma vez, decide se é o melhor e soma nos totais. Quando ele chama `investimento.calcularImposto()`, o Java usa a tabela regressiva se for CDB e devolve 0 se for LCI ou poupança.
- **No `adiciona`, o primeiro investimento que entra é sempre o melhor:** `if (quantidade == 0 || lucro > melhorLucro)`. Esse `if` vem antes do `quantidade++`. No `ComparadorDeInvestimentos`, a regra era só `lucro > melhorLucro`, e o `melhorLucro` começava em 0. Então, se o primeiro investimento tivesse lucro 0, ele nunca virava o melhor.
- **O `calcularRentabilidade()` se protege da divisão por zero:** se o `totalAplicado` for 0, devolve 0 antes de dividir.
- **O `mostraResumo()` avisa quando a carteira está vazia** e para com `return`. Senão, mostra tudo num `printf` com bloco de texto (`"""`), igual ao `mostraFicha()`.

## Os testes de borda

**1. Carteira vazia.** Criei uma carteira sem nada e chamei o `mostraResumo()` e o `calcularRentabilidade()`. Saiu `Carteira vazia.` e `0.0`.

Depois tirei de propósito o `if` que protege a divisão e saiu `NaN` ("Not a Number", não é um número). Com `double`, o Java não dá erro quando divide 0 por 0: ele devolve esse valor estranho e segue em frente, sem avisar. Por isso a proteção existe. Coloquei de volta.

**2. Dinheiro parado.** Criei uma poupança chamada "Dinheiro parado", com R$ 5.000 e taxa 0, e coloquei ela sozinha numa carteira. Saiu `Melhor investimento: Dinheiro parado`.

Depois tirei de propósito o `quantidade == 0 ||` do `adiciona`, e saiu `Melhor investimento: null`. O lucro 0 não é maior que o `melhorLucro` 0, então o investimento nunca vira o melhor. Era o defeito escondido do `ComparadorDeInvestimentos`. Coloquei de volta.

Deixei os dois testes comentados no `Main`.

## Os erros de propósito

**1. Coloquei a ação na carteira.**

```
Main.java:87: error: incompatible types: Acao cannot be converted to Investimento
        carteira.adiciona(petr4);
                          ^
```

A `Acao` tem risco, mas não é um `Investimento`. O analisador pede `TemRisco` e por isso aceita a ação. A carteira pede `Investimento` e por isso recusa.

**2. Chamei pela variável da mãe um método que só a filha tem.**

```java
Investimento inv = cdb;
System.out.println(inv.getBanco());
```

```
Main.java:98: error: cannot find symbol
        System.out.println(inv.getBanco());
                              ^
  symbol:   method getBanco()
  location: variable inv of type Investimento
```

Quando troquei essa linha por `inv.mostraFicha()`, compilou, e a ficha mostrou o banco e a alíquota. A explicação está na pergunta 2.

**3. Mexi no total direto.**

```
Main.java:103: error: totalAplicado has private access in Carteira
        carteira.totalAplicado = 1000000;
                ^
```

É o `private` protegendo a carteira. O total só muda pelo `adiciona`.

Deixei os três comentados no `Main`.

## Perguntas

**1. A taxa do CDB (1%) é maior que a da LCI (0,85%). Por que a LCI foi o melhor investimento?**

Por causa do imposto. A LCI também tem taxa, só que menor. A diferença é que ela não paga imposto de renda, e o CDB paga:

| | Lucro bruto | Imposto | Lucro líquido |
|---|---|---|---|
| CDB (1%) | R$ 1268,25 | R$ 253,65 (20%) | R$ 1014,60 |
| LCI (0,85%) | R$ 1069,06 | R$ 0 | R$ 1069,06 |

Antes do imposto, o CDB rende mais. Mas o IR leva 20% do lucro dele, e aí ele fica atrás da LCI. O que importa é quanto sobra depois do imposto, não a taxa.

**2. No erro 2, `inv.getBanco()` não compila, mas `inv.mostraFicha()` mostra o banco. Se a variável é do tipo `Investimento`, como apareceu o banco?**

São duas coisas diferentes. O tipo da variável (`Investimento`) decide **o que pode ser chamado**. O `Investimento` tem `mostraFicha()`, então compila. Ele não tem `getBanco()`, então dá erro.

Já o objeto de verdade, que é um `Cdb`, decide **qual versão roda**. O `Cdb` tem a sua própria versão do `mostraFicha()`, e é ela que roda e mostra o banco e a alíquota.

**3. Criei a `Poupanca` e não mudei uma linha da `Carteira` nem do `AnalisadorDeRisco`, e os dois aceitaram ela. O que permitiu isso?**

Duas coisas juntas. A primeira: a `Poupanca` tem `extends Investimento implements TemRisco`. Então ela **é** um `Investimento` e **tem** risco.

A segunda: o `adiciona(Investimento)` da carteira e o `avalia(TemRisco)` do analisador não pedem uma classe específica, pedem a mãe e a interface. Por isso aceitam qualquer classe que cumpra isso, até as que ainda nem existem. Não é o `import` que faz funcionar: o `import` só deixa eu escrever o nome da classe no código.

A `Acao` mostra isso pelo outro lado: ela tem risco, mas não é `Investimento`. Por isso o analisador aceita a ação, e a carteira recusa.

## Como rodar

Pelo terminal, dentro de `src`:

```
javac Main.java br/com/lucas/carteira/modelos/*.java br/com/lucas/carteira/calculos/*.java
java Main
```

## O que aprendi

- Um método que recebe a classe mãe aceita qualquer filha, até as que eu criar depois, sem mudar nada nele.
- O tipo da variável decide o que pode ser chamado, e o objeto de verdade decide qual versão roda.
- `private` sem setter protege um valor que só deve mudar de um jeito. Na carteira, os totais só mudam pelo `adiciona`.
- Testar os casos estranhos (carteira vazia, lucro 0) mostra defeitos que o caso normal esconde. Com `double`, dividir 0 por 0 dá `NaN` sem aviso nenhum.
- Taxa maior não quer dizer lucro maior: o imposto muda o resultado.
