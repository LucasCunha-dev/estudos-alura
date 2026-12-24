# Projeto 02 · Bilheteria do parque de diversões (degrau 2 de 9)

O programa calcula o preço do ingresso e diz em quais brinquedos a pessoa pode ir.

**Tempo:** uns 45 minutos. **Arquivo:** só o `main.py`. **Para rodar:** de dentro desta pasta, `py main.py`.

## O que você já sabe e vai usar

- Degrau 1: variáveis, tipos, `input`, `int()`, `float()`, f-string, métodos de texto.

## A novidade: decisões (`if`, `elif`, `else`, `and`, `or`, `not`)

### O que é

- **`if condição:`** roda o bloco de baixo só se a condição for verdadeira.
- **`elif`** ("senão, se") testa outra condição, só se as de cima foram falsas.
- **`else`** ("senão") roda quando nenhuma das de cima foi verdadeira.
- **Comparações** dão `True` ou `False`: `==` (igual: são dois sinais), `!=` (diferente), `<`, `<=`, `>`, `>=`.
- **`and`**: as duas condições têm de ser verdade. **`or`**: basta uma. **`not`**: inverte.
- **Ternário:** um `if/else` de uma linha só, para escolher entre dois valores: `'pode' if idade >= 10 else 'não pode'`.

### Como usar

Um exemplo com outro assunto, o frete de uma loja:

```python
valor_da_compra = 180.0
mora_em_sp = True

if valor_da_compra >= 200:
    frete = 0
elif valor_da_compra >= 100 and mora_em_sp:
    frete = 10
elif valor_da_compra >= 100 or mora_em_sp:
    frete = 15
else:
    frete = 25

print(f'Frete: R$ {frete:.2f}')          # Frete: R$ 10.00
mora_fora = not mora_em_sp               # False
aviso = 'grátis' if frete == 0 else 'pago'
print(f'Frete {aviso}')                  # Frete pago
```

- Só **um** bloco roda: o primeiro cuja condição é verdadeira. Os de baixo nem são testados.
- `{frete:.2f}` mostra o número com 2 casas decimais.
- `18 <= idade < 60` é o jeito curto de escrever `idade >= 18 and idade < 60`.

### Padrões (o jeito certo)

- **Do caso mais específico para o mais geral.** Teste primeiro a regra mais estreita. Se o "até 12 anos" vier antes do "até 5 anos", a criança de 4 anos cai no primeiro e paga meia.
- **Prefira `and` a um `if` dentro de outro**, quando as duas condições andam juntas.
- **Compare texto limpo:** `dia.strip().lower() == 'terça'`, porque a pessoa pode digitar `Terça ` com maiúscula e espaço.

### Erros comuns

- `if idade = 10:`, com um `=` só, dá `SyntaxError`. Um `=` guarda; dois `==` comparam.
- Esquecer os `:` no fim do `if`, ou os 4 espaços na frente das linhas do bloco de dentro.
- `if dia == 'terça' or 'quarta':` é **sempre** verdade, porque o texto `'quarta'` sozinho conta como verdadeiro. O certo é `dia == 'terça' or dia == 'quarta'`.

## Boa prática nova: do caso mais específico para o mais geral

É o primeiro padrão aí de cima. Sempre que tiver uma fila de `elif`, pergunte: "alguma regra de cima engole um caso que devia cair numa regra de baixo?".

## As regras do parque

- Ingresso inteiro: R$ 80,00.
- Até 5 anos: grátis.
- De 6 a 12 anos, ou com 60 anos ou mais: meia (R$ 40,00).
- Estudante, com qualquer idade: meia.
- Terça-feira: mais 20% de desconto no preço que deu.
- Montanha-russa: só com 10 anos ou mais **e** pelo menos 1,40 m de altura.
- Roda-gigante: até 12 anos, só acompanhado de um adulto.

## Passo a passo

### Passo 1 · os dados

Peça a idade (`int`), se é estudante (`s` ou `n`), se está com um adulto (`s` ou `n`), o dia da semana e a altura em metros (`float`).

- Estudante vira `True` ou `False` com uma comparação: `estudante = resposta.strip().lower() == 's'`. O mesmo para o adulto.
- A pessoa vai digitar a altura com vírgula (`1,45`). Troque por ponto antes do `float`: `.replace(',', '.')`.

**Confira:** mostre as variáveis com `print`. Respondendo `s`, o estudante é `True`; digitando `1,45`, a altura é `1.45`.

### Passo 2 · o preço

Esqueleto para completar:

```python
if idade <= ___:
    preco = 0
elif idade <= ___ or idade >= ___:
    preco = 40
elif ___:
    preco = 40
else:
    preco = ___
```

**Confira:**
- 4 anos → `R$ 0.00`;
- 10 anos → `R$ 40.00`;
- 65 anos → `R$ 40.00`;
- 30 anos, estudante → `R$ 40.00`;
- 30 anos, não estudante → `R$ 80.00`.

### Passo 3 · a terça-feira

Depois do preço, um `if` separado: se o dia for terça, o preço fica 80% do que era (`preco * 0.8`).

**Confira:**
- 30 anos, estudante, `terça` → `R$ 32.00`;
- 30 anos, não estudante, `Terça ` (com maiúscula e espaço) → `R$ 64.00`.

### Passo 4 · os brinquedos

Para cada brinquedo, uma variável com o ternário:

```python
montanha_russa = 'pode' if ___ and ___ else 'não pode'
roda_gigante = 'pode' if ___ or ___ else 'não pode'
```

**Confira:**
- 10 anos e 1,45 m → montanha-russa `pode`;
- 10 anos e 1,30 m → `não pode`;
- 9 anos e 1,50 m → `não pode`;
- 8 anos sem adulto → roda-gigante `não pode`; com adulto → `pode`.

### Passo 5 · o resumo

Mostre tudo junto, por exemplo:

```
Ingresso: R$ 32.00
Montanha-russa: pode
Roda-gigante: pode
```

**Confira:** rode o programa 3 vezes, com pessoas diferentes, e confira cada resultado com as regras do parque.

## Pronto quando

- [ ] Sei explicar por que a ordem dos `elif` importa, com o exemplo da criança de 4 anos.
- [ ] Sei a diferença entre `and` e `or`, com um exemplo meu.
- [ ] Sei explicar por que `dia == 'terça' or 'quarta'` está errado.

## Subindo um degrau (opcional)

- Mostrar o motivo do preço: `R$ 32.00 (meia, com desconto de terça)`.
- Preço com vírgula, do jeito brasileiro: `f'{preco:.2f}'.replace('.', ',')` dá `32,00`.
