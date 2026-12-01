# Compra de ações com o saldo da carteira

Meu segundo projeto em Java, feito depois da aula 2. No projeto 1, a minha carteira de investimentos só mostrava um saldo de R$ 10.000,00. Agora ela usa esse saldo para comprar ações e mostra quanto o investimento pode render em um ano.

## O que eu fiz

Quando o programa roda, aparece isto:

```
==============================
        COMPRA DE AÇÕES
==============================
Saldo inicial: R$ 10000,00
Ação: BBAS3
Preço por ação: R$ 30,00
Ações que dá para comprar: 333
Valor investido: R$ 9990,00
Sobra no saldo: R$ 10,00
Rendimento esperado: 12,0% ao ano
Lucro esperado em 1 ano: R$ 1198,80
Valor estimado em 1 ano: R$ 11188,80
```

## Por que eu fiz assim

- Usei um tipo para cada dado: `String` para o nome da ação, `double` para o saldo e o preço, e `int` para a quantidade de ações, porque não dá para comprar meia ação.
- Para saber quantas ações cabem no saldo, dividi o saldo pelo preço e converti o resultado com `(int)`. A conta dá 333,33, e o `(int)` corta a parte decimal: ficam 333 ações. O que não deu para usar aparece como sobra no saldo.
- O rendimento é um `int` (12), então dividi por `100.0` e não por `100`. Se eu dividisse um `int` por outro `int`, 12 / 100 daria 0 e o lucro sairia zerado.
- O valor estimado em 1 ano é o valor investido mais o lucro esperado.
- Usei de novo o bloco de texto com três aspas (`"""`) do projeto 1, agora para a tela inteira, e o `.formatted()` para colocar cada valor no seu lugar. Assim, a tela fica no código do mesmo jeito que aparece no terminal, sem um `printf` para cada linha.
- Por enquanto, a ação, o preço e o rendimento são valores fixos no código. Quando eu aprender a ler o que o usuário digita, eles vão poder vir do teclado.

## Como rodar

```
cd src
javac Carteira.java
java Carteira
```

## O que aprendi

- Cada tipo de variável serve para um tipo de dado: `int` para números inteiros, `double` para números com casas decimais e `String` para texto.
- O `(int)` transforma um `double` em `int` cortando a parte decimal. Ele não arredonda.
- Uma divisão entre dois `int` também perde a parte decimal. Para ter o resultado com vírgula, um dos números precisa ser `double`.
- Na formatação, `%.2f` mostra um número com 2 casas decimais, `%d` mostra um inteiro, `%s` mostra um texto e `%%` mostra o sinal de porcentagem.
