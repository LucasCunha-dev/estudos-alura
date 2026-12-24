# Projeto 01 · Cartão de visita (degrau 1 de 9)

O programa pergunta os seus dados e mostra um cartão de visita com moldura.

**Tempo:** uns 40 minutos. **Arquivo:** só o `main.py`. **Para rodar:** de dentro desta pasta, `py main.py`.

## O que você já sabe e vai usar

Nada ainda: este é o primeiro degrau. Se você já fez o curso 1, aqui é revisão.

## A novidade: variáveis, textos e `input`

### O que é

- **Variável** é uma caixinha com nome, que guarda um valor: `cidade = 'Recife'`.
- Todo valor tem um **tipo**:
  - `str`: texto, sempre entre aspas (`'Ana'`, `'42'`);
  - `int`: número inteiro (`42`);
  - `float`: número com casas decimais, escrito com **ponto** (`1.75`);
  - `bool`: verdadeiro ou falso (`True` ou `False`).
- **`input('pergunta')`** mostra a pergunta, espera a pessoa digitar e **devolve o que ela digitou, sempre como texto**. Mesmo que ela digite `42`, volta `'42'`.
- **`int(...)`** e **`float(...)`** transformam texto em número: `int('42')` dá `42`.
- **f-string** monta um texto com variáveis dentro: `f'Oi, {nome}!'`.
- **Métodos de texto** são ações que todo texto sabe fazer: `.strip()` tira os espaços das pontas, `.title()` põe a inicial de cada palavra em maiúscula, `.capitalize()` só a primeira letra do texto, `.lower()` tudo em minúscula, `.upper()` tudo em maiúscula. E `len(texto)` conta os caracteres.

### Como usar

```python
nome = input('Seu nome: ')               # a pessoa digita '  maria clara '
nome = nome.strip().title()              # vira 'Maria Clara'
ano = int(input('Ano em que nasceu: '))  # o texto '2001' vira o número 2001
idade = 2026 - ano
print(f'{nome} tem {idade} anos.')       # Maria Clara tem 25 anos.
print(f'O nome tem {len(nome)} caracteres.')   # O nome tem 11 caracteres. (o espaço conta)
print('-' * 20)                          # texto vezes número: 20 tracinhos
print('Maria'.ljust(10) + '|')           # Maria     |   (completa com espaços até 10)
```

- `nome.strip().title()`: os métodos podem vir em fila. Cada um trabalha no resultado do anterior.
- `int(input(...))`: primeiro o `input` devolve o texto, depois o `int` transforma em número.

### Padrões (o jeito certo)

- **Nome de variável que diz o que ela guarda**, em minúsculas e com `_` entre as palavras: `ano_de_nascimento`, e não `a` nem `AnoNasc`.
- **Monte textos com f-string**, e não com `+`: `f'{nome} tem {idade} anos'` é mais fácil de ler que `nome + ' tem ' + str(idade) + ' anos'`.
- **Limpe o que a pessoa digita logo que recebe** (`.strip()`): ela pode ter apertado espaço sem querer.

### Erros comuns

- `idade = 2026 - input('Ano: ')` dá `TypeError: unsupported operand type(s) for -: 'int' and 'str'`: o `input` devolveu texto, e não dá para subtrair texto. Faltou o `int(...)`.
- `int('abc')` dá `ValueError: invalid literal for int() with base 10: 'abc'`. No degrau 4 você aprende a segurar esse erro.
- Esquecer o `f` da f-string: `'Oi, {nome}'` mostra as chaves e o nome da variável, do jeito que está escrito.
- `nome.strip()` sozinho numa linha não muda o `nome`: o método devolve um texto **novo**. Guarde o resultado: `nome = nome.strip()`.

## Boa prática nova: nomes que dizem o que guardam

É o primeiro padrão da escada, e vale para todos os degraus: daqui a um mês, você vai abrir este código e entender `ano_de_nascimento` na hora. Um `x` ou um `a`, ninguém entende.

## Passo a passo

### Passo 1 · o nome

Peça o nome com `input` e mostre `Olá, Ana Souza!` com f-string. Antes de mostrar, limpe: tire os espaços das pontas e ponha as iniciais em maiúscula.

**Confira:** digitando `  ana souza `, aparece `Olá, Ana Souza!`.

### Passo 2 · mais textos

Peça a profissão, a cidade e o e-mail. Limpe cada um:
- profissão: só a primeira letra maiúscula (`.capitalize()`), porque o `.title()` escreveria `Analista De Segurança`;
- cidade: `.title()`;
- e-mail: tudo em minúsculas (e-mail não liga para maiúsculas, e assim fica padronizado).

**Confira:** `analista de segurança` vira `Analista de segurança`, e ` Ana.Souza@Email.com ` vira `ana.souza@email.com`.

### Passo 3 · um número

Peça o ano de nascimento, transforme em número e calcule a idade. Para não escrever o ano atual na mão:

```python
from datetime import date

ano_atual = date.today().year
```

Esse `import` traz uma ferramenta pronta do Python que sabe a data de hoje. Mais para a frente você vai usar bem mais dela.

**Confira:** nascendo em 1998, a idade em 2026 é `28`.

### Passo 4 · a linha do meio

Monte numa variável o texto com a cidade e a idade: `São Paulo · 28 anos`. (O `·` você copia daqui.)

**Confira:** o `print` dessa variável mostra exatamente isso.

### Passo 5 · a moldura

O cartão tem 4 linhas: nome, profissão, cidade com idade e e-mail. A moldura de `*` tem de caber a linha mais comprida:

1. descubra o tamanho da maior linha com `max(...)`, que devolve o maior número;
2. as linhas de `*` de cima e de baixo têm esse tamanho mais 4;
3. cada linha do meio é `* `, o texto completado com espaços (`ljust`) e ` *`.

Esqueleto para completar (troque cada `___`):

```python
largura = max(len(nome), len(___), len(___), len(___))
print('*' * (largura + ___))
print(f'* {nome.ljust(___)} *')
# ... as outras 3 linhas, do mesmo jeito
print('*' * (largura + ___))
```

**Confira:** com os dados dos passos anteriores:

```
*************************
* Ana Souza             *
* Analista de segurança *
* São Paulo · 28 anos   *
* ana.souza@email.com   *
*************************
```

## Pronto quando

Responda em voz alta, sem olhar o código:
- [ ] Qual é o tipo de `'42'`, de `42`, de `4.2` e de `True`?
- [ ] Por que o que vem do `input` precisa de `int()` antes de entrar numa conta?
- [ ] Por que `nome.strip()` sozinho numa linha não muda o `nome`?

## Subindo um degrau (opcional)

- Iniciais no cartão: `'Ana Souza'.split()` dá `['Ana', 'Souza']`. Pegue a primeira letra de cada parte (`parte[0]`).
- Nomes com "de", "da" e "dos": `'ana de souza'.title()` dá `Ana De Souza`. Conserte com `.replace(' De ', ' de ')`.
