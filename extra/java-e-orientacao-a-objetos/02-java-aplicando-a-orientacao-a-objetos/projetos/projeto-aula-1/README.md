# Comparador de investimentos

Meu primeiro projeto com orientação a objetos. Nos projetos do curso 1, tudo ficava dentro do `main`. Agora criei uma classe `Investimento`, que guarda os dados de uma aplicação e sabe fazer as próprias contas. O programa cadastra dois investimentos, mostra o lucro de cada um e diz qual rendeu mais.

## O que eu fiz

Um exemplo de uso: um CDB, que tem imposto, contra uma LCI, que não tem, os dois com R$ 1.000 por 12 meses.

```
Nome do investimento: CDB Banco X
Valor aplicado: 1000
Taxa mensal (%): 1
Meses de simulação: 12
Tem imposto? (true/false): true

Investimento: CDB Banco X
Valor aplicado: R$ 1000,00
Taxa mensal: 1,00%
Meses de simulação: 12
Lucro bruto: R$ 126,83
Lucro líquido: R$ 107,80

Agora vamos cadastrar um segundo investimento.
Nome do investimento: LCI Banco Y
Valor aplicado: 1000
Taxa mensal (%): 0,9
Meses de simulação: 12
Tem imposto? (true/false): false

Investimento: LCI Banco Y
Valor aplicado: R$ 1000,00
Taxa mensal: 0,90%
Meses de simulação: 12
Lucro bruto: R$ 113,51
Lucro líquido: R$ 113,51

Rendeu mais: LCI Banco Y
```

Mesmo rendendo menos por mês, a LCI ganhou, porque o CDB perde 15% do lucro no imposto.

## Por que eu fiz assim

- A classe `Investimento` tem os atributos que todo investimento tem: nome, valor aplicado, taxa mensal, meses e se tem imposto. Com um `new Investimento()` eu crio quantos quiser, cada um com os próprios dados.
- `mostraFicha()` é `void` porque só mostra a ficha na tela e não precisa devolver nada.
- Os métodos de conta devolvem `double` com `return`, para eu poder guardar o resultado numa variável ou usar direto no `printf`.
- `calcularValorFinal()` usa um `for` mês a mês: em cada volta, o valor cresce a taxa do mês (juros compostos).
- `calcularLucro()` chama `calcularValorFinal()`, e `calcularLucroLiquido()` chama `calcularLucro()`. Assim cada conta é escrita uma vez só.
- No lucro líquido, se `temImposto` for `true`, tiro 15% do lucro. Os dois caminhos do `if` têm `return`, senão o Java não compila.
- No `Main`, leio os dados com `Scanner` e uso `ler.nextLine()` depois do `nextBoolean()` para descartar o Enter que sobra antes de ler o nome do segundo investimento.
- No fim, comparo os dois lucros líquidos com `if`, `else if` e `else`, e o empate também tem resposta.

## Como rodar

O programa espera o usuário digitar, então é melhor rodar pelo terminal:

```
cd src
javac Investimento.java Main.java
java Main
```

Os valores com casas decimais são digitados com vírgula (`0,9`), porque o Java está em português. Com ponto, o `nextDouble()` dá erro.

## O que aprendi

- Uma classe é um molde, e cada `new` cria um objeto novo a partir dele, com os próprios valores.
- Os atributos guardam os dados do objeto, e os métodos são o que o objeto sabe fazer.
- O tipo antes do nome do método diz o que ele devolve: `void` não devolve nada, `double` devolve um número. O que vai dentro dos parênteses é o parâmetro, que entra no método.
- Um método que devolve um valor precisa de `return` em todo caminho possível.
- Um método pode chamar outro da mesma classe.
- Uma classe `public` tem que estar num arquivo com o mesmo nome, até nas maiúsculas: a classe `Main` vai no `Main.java`. Errei isso primeiro, e o Java não compilou.
