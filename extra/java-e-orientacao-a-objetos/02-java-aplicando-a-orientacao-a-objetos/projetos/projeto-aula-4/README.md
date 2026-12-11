# Analisador de risco com interface

Meu quarto projeto com orientação a objetos. No projeto 3, CDB e LCI viraram filhas de `Investimento`. Agora entrou uma **ação**, que não é um `Investimento`: ela não tem taxa mensal nem meses, tem quantidade e preço. Mesmo assim, ela tem uma coisa em comum com o CDB e a LCI: um **risco**. Para juntar os três, criei uma interface, a `TemRisco`.

## A regra de risco (de 1 a 5)

- **CDB e LCI/LCA:** risco 1 até R$ 250 mil, porque o FGC (Fundo Garantidor de Créditos) devolve o dinheiro até esse valor, por banco, se o banco quebrar. Acima disso, risco 3, porque o que passa do limite fica sem garantia.
- **Ação:** risco 5, porque o preço sobe e desce todo dia e não tem garantia nenhuma.

O perfil sai do risco: até 2 é conservador, 3 é moderado e 4 ou 5 é arrojado.

## O que eu fiz

O programa cria um CDB de R$ 10.000, um CDB de R$ 300.000, uma LCI de R$ 10.000 e 100 ações da PETR4 a R$ 38. Passa os quatro pelo analisador, que mostra o nome, o risco e o perfil de cada um, e no fim mostra o risco médio.

```
nome: CDB
risco: 1
o nivel do risco é conservador
nome: CDB grande
risco: 3
o nivel do risco é moderado
nome: LCI
risco: 1
o nivel do risco é conservador
nome: PETR4
risco: 5
o nivel do risco é arrojado
Risco médio: 2,50
```

O CDB grande é o mesmo tipo de investimento que o pequeno, mas cai para moderado só porque passou do limite do FGC.

## Os arquivos

```
src/
  Main.java
  br/com/lucas/carteira/modelos/Investimento.java
  br/com/lucas/carteira/modelos/Cdb.java
  br/com/lucas/carteira/modelos/LciLca.java
  br/com/lucas/carteira/modelos/TemRisco.java
  br/com/lucas/carteira/modelos/Acao.java
  br/com/lucas/carteira/calculos/ComparadorDeInvestimentos.java
  br/com/lucas/carteira/calculos/AnalisadorDeRisco.java
```

O `Investimento` e o `ComparadorDeInvestimentos` são os mesmos do projeto 3.

## Por que eu fiz assim

- **`TemRisco` é o contrato.** Ela só diz quais métodos quem assinar precisa ter: `getNome()` e `getNivelDeRisco()`. Não tem corpo nenhum.
- **`Cdb` e `LciLca` continuam filhas de `Investimento` e agora também assinam o contrato:** `extends Investimento implements TemRisco`. Cada uma escreveu só o `getNivelDeRisco()`, com o `if` do limite do FGC.
- **`Acao` usa só `implements TemRisco`.** Ela tem `ticker`, `quantidade` e `preco`, com setters que recusam valor inválido, e o `calcularValorTotal()`, que é quantidade vezes preço. O `getNome()` dela devolve o ticker, e o `getNivelDeRisco()` devolve 5.
- **O `AnalisadorDeRisco`** tem um único método `avalia(TemRisco item)`, igual ao `Recomendador` da aula. Ele não sabe se recebeu um CDB, uma LCI ou uma ação, só que recebeu alguém que tem risco. Ele também soma os riscos e conta os itens para o `calcularRiscoMedio()`.
- O `riscototal` é `double`. Por isso a divisão no `calcularRiscoMedio()` não corta a vírgula: com um lado `double`, a conta já sai com vírgula, sem precisar do `(double)`.

## Os erros de propósito

**1. Tirei o `getNivelDeRisco()` da `Acao`.** O Java não compilou:

```
br\com\lucas\carteira\modelos\Acao.java:3: error: Acao is not abstract and does not override abstract method getNivelDeRisco() in TemRisco
public class Acao implements TemRisco{
       ^
```

Quem escreve `implements TemRisco` assina o contrato e é obrigado a ter todos os métodos dele.

**2. Passei um `new Investimento()` para o `avalia`.** Também não compilou:

```
Main.java:45: error: incompatible types: Investimento cannot be converted to TemRisco
        analisador.avalia(generico);
                          ^
```

O `Cdb` pode porque tem o `implements TemRisco`. O `Investimento` não assinou o contrato: ele até tem `getNome()`, mas não tem `getNivelDeRisco()`. E mesmo que tivesse os dois, o Java não aceitaria só porque parece: tem que estar escrito o `implements`. Deixei esse trecho comentado no `Main`.

## Perguntas

**1. Por que o `Cdb` não precisou escrever o `getNome()` para cumprir o contrato da `TemRisco`?**

Porque ele herda o `getNome()` do `Investimento`. O Java olha se o método existe na classe, e herdado conta. Então o contrato já estava cumprido nessa parte.

**2. Por que a `Acao` usa `implements` e não `extends Investimento`?**

Porque ação não é um `Investimento` do jeito que eu modelei: ela não tem taxa mensal fixa nem meses, e o `calcularValorFinal()` com juros compostos não faz sentido para ela. Se ela fosse filha, ia herdar um monte de coisa que não usa. Ela só tem em comum o risco, e para isso basta assinar a interface. É o mesmo caso do `Podcast` na aula, que não é `Titulo` mas é `Classificavel`.

**3. O `AnalisadorDeRisco` não conhece `Cdb`, `LciLca` nem `Acao`. Como ele consegue avaliar os três?**

Porque ele recebe `TemRisco`, e os três assinaram esse contrato. Ele só chama `getNome()` e `getNivelDeRisco()`, que todos têm com certeza. Na hora de rodar, o Java usa a versão do objeto de verdade: o `if` do FGC no CDB e na LCI, e o 5 na ação. Se eu criar outra classe com risco amanhã, o analisador funciona sem eu mexer nele.

## Como rodar

Pelo terminal, dentro de `src`:

```
javac Main.java br/com/lucas/carteira/modelos/*.java br/com/lucas/carteira/calculos/*.java
java Main
```

## O que aprendi

- Uma `interface` é um contrato: diz quais métodos a classe precisa ter, sem dizer como eles funcionam.
- `implements` assina o contrato. Se faltar um método, a classe não compila.
- Uma classe pode ter um `extends` e um `implements` ao mesmo tempo. Herança é para "é um"; interface é para "sabe fazer" ou "tem".
- Método herdado da mãe conta para cumprir o contrato.
- Um método que recebe uma interface aceita qualquer classe que assinou, mesmo classes sem nenhuma mãe em comum.
- Ter os mesmos métodos não basta: o `implements` tem que estar escrito.
