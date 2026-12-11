# Roteiro: super projeto do curso 2 · Transportadora

(Este é o roteiro. Ele não vai para o GitHub. Quando você terminar, eu troco este texto pelo README na sua voz e aí fazemos o commit.)

**Tempo:** de 2 a 3 horas (uns 3 blocos de 50 min).

**Regra:** tema novo e código do zero. Crie tudo nesta pasta (`super-projeto-do-curso/src`). Não abra nem copie os projetos 1 a 5 da carteira: o objetivo é escrever de novo, de cabeça, o que o curso ensinou.

**O que você vai usar:**
- do curso 2: classes e objetos, `private` com getters e setters que recusam valor errado, pacotes, herança com `@Override` e `super`, interface e um método que recebe a mãe ou a interface (polimorfismo);
- do curso 1: `Scanner`, `if`, `switch`, `while`, `printf` e bloco de texto (`"""`).

## O problema

Uma transportadora pequena quer um programa no terminal para registrar o que cobrou no dia: as entregas e as caixas de papelão que ela vende no balcão. No fim, ela quer ver um resumo do dia.

## Passo 1 · a classe mãe `Entrega`

Pacote `br.com.lucas.transportadora.modelos`.

Atributos, todos `private`:
- `codigo` (String), `destino` (String), `pesoKg` (double), `distanciaKm` (double).

Getters para os quatro. Setters com regra:
- `setPesoKg`: recusa peso menor ou igual a 0 ou maior que 1000. Mostra um aviso e não muda nada.
- `setDistanciaKm`: recusa distância menor ou igual a 0.

Métodos:
- `calcularFrete()`: R$ 10 fixos + R$ 0,50 por kg + R$ 0,20 por km.
- `prazoEmDias()`: 1 dia a cada 300 km, mais 1. Use `int`: `(int) (distanciaKm / 300) + 1`.
- `mostraFicha()`: mostra código, destino, peso, distância, frete e prazo, com bloco de texto.

**Confira:** uma entrega de 10 kg para 500 km tem frete de R$ 115,00 (10 + 5 + 100) e prazo de 2 dias.

## Passo 2 · duas filhas

Mesmo pacote.

**`EntregaExpressa extends Entrega`**
- O frete é o da mãe vezes 1,8. Use `super.calcularFrete()`.
- O prazo é a metade do da mãe, mas nunca menos que 1 dia.
- O `mostraFicha()` chama o da mãe e acrescenta a linha `Tipo: expressa`.

**`EntregaFragil extends Entrega`**
- Tem um atributo a mais: `valorDeclarado` (double), com setter que recusa valor negativo.
- O frete é o da mãe + R$ 25 de embalagem especial + 10% do valor declarado (o seguro).
- O `mostraFicha()` chama o da mãe e acrescenta o valor declarado e o seguro.

**Confira:**
- expressa de 10 kg para 500 km: frete R$ 207,00 e prazo de 1 dia;
- frágil de 4 kg para 200 km, valor declarado R$ 1.000: frete R$ 177,00 (52 + 25 + 100) e prazo de 1 dia.

## Passo 3 · uma interface e uma classe que não é entrega

**Interface `Cobravel`** (mesmo pacote), com dois métodos:
- `double valorACobrar()`
- `String descricao()`

**`Entrega implements Cobravel`.** O `valorACobrar()` devolve o `calcularFrete()`, e a `descricao()` devolve algo como `"Entrega ABC123 para Recife"`. As filhas não precisam escrever `implements`: veja a pergunta 1.

**Classe `Caixa`** (a caixa de papelão vendida no balcão), que **não** é uma entrega, mas também é `Cobravel`:
- atributo `private String tamanho` ("P", "M" ou "G"), com setter que recusa qualquer outra letra;
- preço: P = R$ 5, M = R$ 8, G = R$ 12 (use `switch`);
- a descrição é algo como `"Caixa tamanho M"`.

## Passo 4 · o caixa do dia

Pacote `br.com.lucas.transportadora.calculos`.

**Classe `CaixaDoDia`**, com atributos `private`: o total do dia, a quantidade de itens, o maior valor e a descrição do item mais caro.
- Getters só para o total e a quantidade. **Nenhum setter.**
- `registrar(Cobravel item)`: soma o valor, conta mais 1 item e vê se ele é o mais caro até agora. Lembre do defeito escondido da carteira, o do primeiro item.
- `mostraResumo()`: se não tiver nenhum item, escreve `Nenhum item hoje.` e para. Se tiver, mostra o total, a quantidade, a média por item e o item mais caro.

## Passo 5 · o menu no `Main`

Com `Scanner`, `while` e `switch`:

```
1 - Nova entrega normal
2 - Nova entrega expressa
3 - Nova entrega frágil
4 - Vender uma caixa
5 - Ver o resumo do dia
0 - Sair
```

Em cada opção de 1 a 4: pergunte os dados, crie o objeto, mostre a ficha (ou o preço da caixa) e chame `caixaDoDia.registrar(...)`.

**Confira:** com as três entregas dos passos 1 e 2 e uma caixa M, o resumo dá total de R$ 507,00, 4 itens, média de R$ 126,75 e o mais caro é a entrega expressa (R$ 207,00).

## Passo 6 · testes de borda

1. Peça o resumo sem registrar nada.
2. Cadastre uma entrega com peso -3 e veja o aviso. O que ficou no peso? Anote.
3. Venda uma caixa de tamanho "X".

## Passo 7 · erros de propósito

Provoque, leia o erro, anote e conserte (deixe comentado no `Main`):
1. `caixaDoDia.registrar("teste");`
2. Guarde uma `EntregaFragil` numa variável do tipo `Entrega` e chame `getValorDeclarado()` por ela.
3. Na `EntregaExpressa`, escreva o método como `calcularfrete()` (com f minúsculo), mantendo o `@Override` em cima.

## Passo 8 · perguntas de entrevista

Responda com as suas palavras:
1. A `EntregaExpressa` não escreveu `implements Cobravel`, mas o `registrar` aceitou ela. Por quê?
2. Por que a `Caixa` não é filha de `Entrega`? Quando usar herança e quando usar interface?
3. O `CaixaDoDia` não tem setter para o total. O que poderia dar errado se tivesse?

## Quando terminar

Me avise. Eu confiro o código, troco este roteiro pelo README na sua voz e fazemos o commit. Depois vem o projeto da aula 1 do curso 3, com outro tema novo.
