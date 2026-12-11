# Investimento protegido

Meu segundo projeto com orientação a objetos. Peguei a classe `Investimento` do projeto 1 e protegi os dados dela. Antes, qualquer parte do programa podia escrever `investimento1.valorAplicado = -500;` e o Java aceitava, calculando um lucro sem sentido. Agora os atributos são `private`, e só entram valores que passam pelas regras da própria classe.

## O que eu fiz

O programa cria um CDB com dados certos, tenta estragar esse investimento com valores errados, um de cada vez, e mostra que nada mudou. No fim, compara o CDB com uma LCI.

```
Investimento: CDB
Valor aplicado: R$ 10000,00
Taxa mensal: 3,00%
Meses de simulação: 10
Lucro bruto: R$ 3439,16
Lucro líquido: R$ 2923,29

Tentando colocar nome vazio...
Nome não preenchido!
Nome continua: CDB

Tentando colocar valor aplicado = -10000...
Valor aplicado inválido: -10000.0
Valor aplicado continua: R$ 10000,00

Tentando colocar taxa mensal = 10%...
Taxa mensal inválida: 10.0
Taxa mensal continua: 3,00%

Tentando colocar 500 meses...
Número de meses inválido: 500
Meses continuam: 10

Depois das tentativas, a ficha continua igual:
...

--- Comparando com uma LCI ---
Investimento: LCI
Valor aplicado: R$ 10000,00
Taxa mensal: 2,00%
Meses de simulação: 10
Lucro bruto: R$ 2189,94
Lucro líquido: R$ 2189,94

Rendeu mais: CDB
```

Desta vez o CDB ganhou: a taxa dele é bem maior, e isso compensa os 15% de imposto.

## Por que eu fiz assim

- Os cinco atributos (nome, valor aplicado, taxa mensal, meses e se tem imposto) são `private`. Assim, de fora da classe, o único jeito de mudar um valor é pelo setter.
- Cada setter confere o valor antes de guardar. Se estiver errado, mostra uma mensagem e sai com `return`, sem mudar nada:
  - o nome não pode ser vazio nem `null`. Primeiro confiro se é `null` e só depois chamo o `isBlank()`, porque chamar um método em `null` derruba o programa com `NullPointerException`;
  - o valor aplicado tem que ser maior que zero;
  - a taxa mensal vai de 0% a 5%, porque mais do que isso não existe em renda fixa;
  - os meses vão de 1 a 360 (30 anos).
- O getter do `boolean` se chama `isTemImposto()`, que é o costume do Java para `boolean`.
- Não existe `setLucro()`. O lucro não é um dado que alguém digita: ele é calculado a partir do valor, da taxa, dos meses e do imposto. Se desse para mudar o lucro direto, ele poderia ficar diferente da conta.
- Troquei o nome `calcularLucro()` por `calcularLucroBruto()`, para ficar claro qual dos dois lucros ele devolve.
- Coloquei a classe no pacote `br.com.lucas.carteira.modelos`, como a aula fez com o `screenmatch`. O `Main` fica fora do pacote e usa `import` para enxergar a classe.
- No `Main`, deixei os valores fixos no código, sem `Scanner`. Assim fica fácil ver cada tentativa de estragar e o resultado dela.

## Como rodar

Pelo terminal, dentro de `src`:

```
javac Main.java br/com/lucas/carteira/modelos/Investimento.java
java Main
```

## O que aprendi

- `private` deixa o atributo visível só dentro da própria classe. Se eu tentar `investimento.valorAplicado = -500;` no `Main`, o Java nem compila: "valorAplicado has private access in Investimento".
- O getter devolve o valor e o setter muda o valor. Como o setter é um método, posso colocar regras dentro dele.
- `this.nome = nome` diferencia o atributo da classe (`this.nome`) do parâmetro que chegou no método (`nome`).
- Os métodos que o `Main` usa precisam ser `public`, porque a classe agora está em outro pacote.
- O pacote vira pastas: `br.com.lucas.carteira.modelos` fica em `br/com/lucas/carteira/modelos`, e a primeira linha do arquivo diz o pacote com `package`.
- Encapsular é a classe cuidar dos próprios dados: quem usa o `Investimento` não precisa saber as regras, só chamar os métodos.
