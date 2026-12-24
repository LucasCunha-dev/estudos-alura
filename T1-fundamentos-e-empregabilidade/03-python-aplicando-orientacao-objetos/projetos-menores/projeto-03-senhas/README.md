# Projeto 03 · Verificador de senhas (degrau 3 de 9)

O programa analisa senhas e diz se cada uma é forte, média ou fraca, e o que falta para ficar forte.

**Tempo:** uns 60 minutos. **Arquivo:** só o `main.py`. **Para rodar:** de dentro desta pasta, `py main.py`.

## O que você já sabe e vai usar

- Degraus 1 e 2: variáveis, textos, `input`, f-string, `if/elif/else`, `and/or/not`, ternário.

## A novidade: listas e laços (`for`, `while`, `break`, `continue`)

### O que é

- **Lista** guarda vários valores, em ordem: `cores = ['azul', 'verde']`.
  - `cores.append('roxo')` põe mais um no fim;
  - `len(cores)` conta quantos tem;
  - `'azul' in cores` pergunta se está lá (`True` ou `False`);
  - `cores[0]` é o primeiro (a contagem começa no 0).
- **`for`** percorre uma coisa, um item de cada vez: os itens de uma lista, ou os caracteres de um texto.
- **`range(5)`** gera os números 0, 1, 2, 3 e 4; `range(1, 4)` gera 1, 2 e 3. Serve para repetir um número certo de vezes.
- **`while condição:`** repete **enquanto** a condição for verdadeira. Serve quando você não sabe quantas vezes vai repetir (até a pessoa digitar `sair`, por exemplo).
- **`break`** sai do laço na hora.
- **`continue`** pula o resto **desta volta** e vai para a próxima.

### Como usar

```python
# contar as vogais de uma frase
frase = 'programar é divertido'
vogais = 0                          # o contador começa ANTES do laço
for letra in frase:                 # uma letra por volta
    if letra in 'aeiouáéíóú':
        vogais += 1                 # += 1 é o mesmo que vogais = vogais + 1
print(vogais)                       # 8

# juntar numa lista só as palavras grandes
palavras = ['sol', 'abacaxi', 'mar', 'janela']
grandes = []                        # a lista começa vazia, antes do laço
for palavra in palavras:
    if len(palavra) <= 3:
        continue                    # palavra pequena: pula para a próxima
    grandes.append(palavra)
print(grandes)                      # ['abacaxi', 'janela']

# repetir até a pessoa querer parar
while True:                         # "para sempre"... até um break
    resposta = input('Diga algo (ou sair): ')
    if resposta == 'sair':
        break                       # sai do while
    if resposta == '':
        continue                    # nada digitado: volta para o começo do while
    print(f'Você disse: {resposta}')
```

### `continue` no `for` e no `while`

- No **`for`**, o `continue` vai para o **próximo item**. O `for` anda sozinho.
- No **`while`**, o `continue` volta para a **condição do `while`**. Quem faz o `while` andar é você. Se a linha que faz ele andar (`numero += 1`) estiver **depois** do `continue`, ela não roda, e o laço nunca acaba:

```python
numero = 0
while numero < 5:
    if numero == 2:
        continue          # volta para o while SEM somar 1: o numero fica 2 para sempre
    print(numero)
    numero += 1
```

Esse programa mostra 0 e 1 e depois trava. Para parar um programa preso, aperte `Ctrl+C` no terminal.

### Padrões (o jeito certo)

- **`for`** quando você vai percorrer alguma coisa (as letras, os itens) ou repetir um número certo de vezes (`range`). **`while`** quando vai repetir até alguma coisa acontecer.
- **Contador (`vogais = 0`) e lista de resultados (`grandes = []`) começam antes do laço.** Dentro do laço, eles só aumentam.
- **Segurança:** nunca mostre nem guarde a senha que a pessoa digitou. Se precisar mostrar, mostre mascarada: `'*' * len(senha)`.

### Erros comuns

- Criar o contador **dentro** do laço: ele volta para zero em toda volta.
- `while` cuja condição nunca fica falsa: o programa trava (`Ctrl+C` para).
- `lista[3]` numa lista de 3 itens dá `IndexError: list index out of range`. O último é o `lista[2]`.

## Boa prática nova: `for` ou `while`?

Antes de escrever um laço, pergunte: "eu sei o que vou percorrer?" Se sim, `for`. "Vou repetir até alguma coisa acontecer?" Então `while`, e confira que alguma coisa dentro dele um dia deixa a condição falsa (ou chega num `break`).

## As regras de uma senha forte

1. ter pelo menos 8 caracteres;
2. ter pelo menos uma letra maiúscula;
3. ter pelo menos uma letra minúscula;
4. ter pelo menos um número;
5. ter pelo menos um símbolo (qualquer caractere que não seja letra nem número: `@`, `-`, `!`...);
6. não estar na lista das senhas mais vazadas.

Cada regra cumprida vale 1 ponto. 6 pontos: **forte**. 4 ou 5: **média**. De 0 a 3: **fraca**.

Para olhar um caractere: `c.isupper()` (é maiúscula?), `c.islower()` (minúscula?) e `c.isdigit()` (número?).

## Passo a passo

### Passo 1 · a lista das vazadas

```python
VAZADAS = ['123456', 'senha123', 'qwerty', 'admin', '12345678', 'password']
```

Peça uma senha e diga se ela está na lista, **sem ligar para maiúsculas**: compare a senha em minúsculas.

**Confira:** `Admin` está na lista; `Admin2026` não está.

### Passo 2 · contar as maiúsculas

Esqueleto para completar:

```python
maiusculas = ___
for caractere in senha:
    if caractere.___():
        maiusculas ___ 1
```

**Confira:** `C@fe-com-Leite9` tem 2 maiúsculas.

### Passo 3 · contar tudo

Do mesmo jeito, num **só** `for`, com `if/elif/else`: maiúsculas, minúsculas, números e símbolos (o símbolo é o que sobra, no `else`).

**Confira:** `C@fe-com-Leite9` tem 2 maiúsculas, 9 minúsculas, 1 número e 3 símbolos.

### Passo 4 · a lista do que falta

Comece com `problemas = []`. Para cada regra que a senha **não** cumpre, faça `append` de uma frase: `'tem menos de 8 caracteres'`, `'não tem letra maiúscula'` e assim por diante. Os pontos são `6 - len(problemas)`. Depois, diga se a senha é forte, média ou fraca e mostre cada problema com um `for`.

**Confira:**

| Senha | Pontos | Força | O que falta |
|---|---|---|---|
| `abc` | 2 | fraca | tamanho, maiúscula, número, símbolo |
| `Senha123` | 4 | média | símbolo, e está na lista das vazadas |
| `admin` | 1 | fraca | tamanho, maiúscula, número, símbolo, e está na lista das vazadas |
| `C@fe-com-Leite9` | 6 | forte | nada |

### Passo 5 · várias senhas

Ponha tudo dentro de um `while True`:
- `sair` → `break`;
- Enter sem digitar nada → `continue`, sem analisar;
- qualquer outra coisa → analisa e mostra a senha **mascarada**: `Senha ***************: forte`.

**Confira:** analise as 4 senhas da tabela sem fechar o programa, aperte Enter sem digitar (não acontece nada) e saia com `sair`.

### Passo 6 · teste o `continue` que trava

Num arquivo de rascunho, rode o exemplo do `while` que trava (lá em cima, em "`continue` no `for` e no `while`"). Veja o programa parar de mostrar números e aperte `Ctrl+C`. Depois, conserte: some 1 **antes** do `continue`.

**Confira:** consertado, aparecem 0, 1, 3 e 4.

## Pronto quando

- [ ] Sei explicar quando usar `for` e quando usar `while`.
- [ ] Sei explicar a diferença entre `break` e `continue`.
- [ ] Sei explicar por que o `continue` pode travar um `while` e não trava um `for`.
- [ ] Sei explicar por que o contador começa antes do laço.

## Subindo um degrau (opcional)

- Gerar uma senha forte: `import random` e `random.choice('abcdef...')` dentro de um `for _ in range(12)`. O `_` é o nome para "variável que eu não vou usar".
- Limite de tentativas: com `for tentativa in range(1, 4)`, a pessoa tem 3 chances de criar uma senha forte, e o `break` encerra quando ela consegue.
