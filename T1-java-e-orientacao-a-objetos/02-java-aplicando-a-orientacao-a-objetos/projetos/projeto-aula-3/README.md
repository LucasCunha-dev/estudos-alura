# CDB x LCI com herança

Meu terceiro projeto com orientação a objetos. No projeto 2, quem dizia se o investimento pagava imposto era um `boolean temImposto`. Agora quem decide é o **tipo** do objeto: `Cdb` e `LciLca` são filhas de `Investimento`, herdam tudo dela e só trocam a regra do imposto.

## A regra de imposto

- **CDB:** imposto de renda só sobre o lucro, numa tabela que cai com o prazo:
  - até 6 meses: 22,5%
  - de 7 a 12 meses: 20%
  - de 13 a 24 meses: 17,5%
  - mais de 24 meses: 15%

  A lei conta em dias (180, 360 e 720). Aqui usei meses de 30 dias.
- **LCI e LCA:** isentas de imposto de renda.

## O que eu fiz

O programa cria um CDB a 1% ao mês e uma LCI a 0,85% ao mês, os dois com R$ 10.000. Mostra a ficha, o lucro bruto, o imposto e o lucro líquido de cada um, passa os dois pelo comparador e diz quem rendeu mais. Depois muda o prazo dos dois para 30 meses e compara de novo.

```
===== Prazo de 6 meses =====

Investimento: CDB
Valor aplicado: R$ 10000,00
Taxa mensal: 1,00%
Meses de simulação: 6
Banco: Banco Inter
Alíquota de IR: 22,5%
Lucro bruto: R$ 615,20
Imposto: R$ 138,42
Lucro líquido: R$ 476,78

Investimento: LCI
Valor aplicado: R$ 10000,00
Taxa mensal: 0,85%
Meses de simulação: 6
Lucro bruto: R$ 520,96
Imposto: R$ 0,00
Lucro líquido: R$ 520,96

Rendeu mais: LCI
Total aplicado: R$ 20000,00
Lucro líquido total: R$ 997,74

===== Prazo de 30 meses =====

Investimento: CDB
Valor aplicado: R$ 10000,00
Taxa mensal: 1,00%
Meses de simulação: 30
Banco: Banco Inter
Alíquota de IR: 15,0%
Lucro bruto: R$ 3478,49
Imposto: R$ 521,77
Lucro líquido: R$ 2956,72

Investimento: LCI
Valor aplicado: R$ 10000,00
Taxa mensal: 0,85%
Meses de simulação: 30
Lucro bruto: R$ 2890,72
Imposto: R$ 0,00
Lucro líquido: R$ 2890,72

Rendeu mais: CDB
Total aplicado: R$ 20000,00
Lucro líquido total: R$ 5847,43
```

Em 6 meses a LCI ganhou. Em 30 meses o CDB virou o jogo.

## Os arquivos

```
src/
  Main.java
  br/com/lucas/carteira/modelos/Investimento.java
  br/com/lucas/carteira/modelos/Cdb.java
  br/com/lucas/carteira/modelos/LciLca.java
  br/com/lucas/carteira/calculos/ComparadorDeInvestimentos.java
```

## Por que eu fiz assim

- **`Investimento` é a mãe.** Peguei a classe do projeto 2, tirei o `temImposto` e criei o `calcularImposto()`, que cobra 15% do lucro bruto. O `calcularLucroLiquido()` ficou só `calcularLucroBruto() - calcularImposto()`.
- **`Cdb` estende `Investimento`.** Ele tem um atributo que só ele tem, o `banco`, e o `calcularAliquota()`, que escolhe a faixa da tabela com `if` / `else if`. O `calcularImposto()` dele (com `@Override`) usa essa alíquota.
- **`LciLca` estende `Investimento`** e só sobrescreve o `calcularImposto()` para devolver 0. O resto ela herda.
- **O `mostraFicha()` do CDB** chama primeiro o `super.mostraFicha()`, que imprime o que é comum a todo investimento, e depois acrescenta o banco e a alíquota.
- **O `ComparadorDeInvestimentos`** tem um único método `inclui(Investimento investimento)`. Ele serve para CDB e para LCI porque os dois **são** `Investimento`. Não precisei de `incluiCdb` e `incluiLci`. Ele soma os totais com `+=` e guarda o melhor com `=`: cada investimento novo só precisa bater o melhor até agora, não a soma dos outros.
- O comparador fica em outro pacote, `calculos`, então precisa de `import` para enxergar o `Investimento`. As classes de `modelos` estão no mesmo pacote e não precisam.
- No `Main`, para o prazo de 30 meses, usei os mesmos objetos e só chamei `setMeses(30)`. Criei um comparador novo para os totais de 30 meses não somarem com os de 6.

## O erro de propósito

No `calcularAliquota()` do CDB, escrevi `meses` direto em vez de `getMeses()`. O Java não compilou:

```
br\com\lucas\carteira\modelos\Cdb.java:18: error: meses has private access in Investimento
    if (meses <= 6) {
        ^
```

O `Cdb` herda o `meses`, mas ele é `private` na mãe, e `private` quer dizer que só a própria classe `Investimento` pode usá-lo pelo nome. Nem a filha pode. Por isso a filha usa o `getMeses()`, que é `public`. Deu um erro para cada linha que usava `meses`.

## Perguntas

**1. A LCI rende menos por mês. Por que ela ganha em 6 meses e perde em 30?**

Porque o imposto do CDB cai com o prazo. Em 6 meses o CDB paga 22,5% do lucro, e isso come mais do que a diferença de taxa entre 1% e 0,85%. Em 30 meses o imposto cai para 15%, e os juros compostos aumentam a diferença: o CDB rende R$ 587,77 a mais de lucro bruto, e mesmo pagando R$ 521,77 de imposto ainda sobra mais para ele.

**2. Se eu fizer `new Investimento()`, sem ser CDB nem LCI, qual imposto ele paga? Por quê?**

15% do lucro bruto. Ele não é nenhuma filha, então o Java usa o `calcularImposto()` da própria mãe, que é a regra padrão.

**3. O `calcularLucroLiquido()` está só na mãe, e mesmo assim cada filha dá um imposto diferente. Onde eu vi a mesma coisa na aula?**

No `exibeFichaTecnica()` de `Titulo`. Ele está só na mãe, mas mostrou 3000 minutos para Lost, porque chamava o `getDuracaoEmMinutos()` e a `Serie` tinha sobrescrito esse método. Aqui é igual: o `calcularLucroLiquido()` chama `calcularImposto()`, e o Java usa a versão do objeto de verdade (a do `Cdb` ou a da `LciLca`), não a da mãe.

## Como rodar

Pelo terminal, dentro de `src`:

```
javac Main.java br/com/lucas/carteira/modelos/*.java br/com/lucas/carteira/calculos/*.java
java Main
```

## O que aprendi

- `extends` faz uma classe herdar os atributos e métodos de outra. A filha só escreve o que é diferente.
- `@Override` avisa que estou sobrescrevendo um método da mãe. Se eu errar o nome (como `calcularIMposto`), o Java avisa que não existe nada para sobrescrever.
- `super.metodo()` chama a versão da mãe de dentro da filha. Assim dá para aproveitar o que ela já faz e só acrescentar.
- A filha herda os atributos `private` da mãe, mas não pode usá-los pelo nome: tem que passar pelos getters.
- Um método que recebe a classe mãe aceita qualquer filha. E quando ele chama um método sobrescrito, quem decide qual versão roda é o objeto, não o tipo do parâmetro.
- `if` separados são testes que não se conhecem: o segundo pode passar por cima do primeiro. Com `else if`, o Java para no primeiro que der certo. E o `return` sai do método na hora.
