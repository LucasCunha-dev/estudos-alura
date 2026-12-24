# Estudo do degrau 6 · Elevador

Esta pasta é para pesquisar e estudar **antes** de fazer o projeto. O passo a passo completo está no [README do projeto](../README.md).

## O que eu vou fazer

Uma classe `Elevador` que leva pessoas entre os andares e **recusa** o que não pode:

- ir para um andar que não existe (abaixo de 0 ou acima do último);
- ir para o andar em que ele já está;
- entrar mais gente do que cabe, ou sair mais gente do que tem dentro;
- nascer errado (prédio sem andar, capacidade negativa).

No fim, um menu no terminal que **não fecha** com nenhum erro: nem com letra no lugar de número, nem com pedido errado.

## O que eu vou usar

| Assunto | Já sei? | De onde vem |
|---|---|---|
| classe, `__init__`, `self`, métodos, `__str__` | sim | degrau 5 |
| `while True`, `match/case`, `input`, `int()` | sim | degraus 1 a 4 |
| `try/except` | sim | degrau 4 |
| **`raise ValueError(...)`** | **novo** | este degrau |
| **comparação encadeada** (`0 <= andar <= 10`) | **novo** | curso, aula 4 (`0 < nota <= 5`) |
| **`except ValueError as erro`** | **novo** | este degrau |
| **ler um traceback** (o erro vermelho) | **novo** | este degrau |

## O que pesquisar (na ordem)

Para cada item, pesquise, teste no `rascunho.py` e anote com as suas palavras no `anotacoes.md`.

1. **O que é uma exceção em Python?** Rode `int('abc')` e leia o erro. Que tipo de erro aparece?
   - Pesquise: "python exceções o que são"
   - Documentação: [Erros e exceções](https://docs.python.org/pt-br/3/tutorial/errors.html)
2. **Como levantar o meu próprio erro com `raise`?** O que acontece com as linhas que vêm depois dele?
   - Pesquise: "python raise ValueError exemplo"
   - Na mesma página da documentação, a parte "Levantando exceções"
3. **Como pegar a mensagem do erro com `except ValueError as erro`?**
   - Pesquise: "python except as e mensagem"
4. **Que tipos de erro existem?** Para que serve o `ValueError`, e qual a diferença dele para o `TypeError`?
   - Documentação: [Exceções embutidas](https://docs.python.org/pt-br/3/library/exceptions.html)
5. **Comparação encadeada:** o que `0 < nota <= 5` quer dizer? E o `not` na frente?
   - Pesquise: "python comparação encadeada"
6. **Como ler um traceback?** Por que se lê de baixo para cima?
   - Pesquise: "como ler traceback python"
7. **Por que nunca usar `except:` sozinho?**
   - Pesquise: "python bare except por que evitar"

## Testes para o `rascunho.py`

Faça cada um e escreva o resultado no `anotacoes.md`:

- `int('abc')` sem `try`: qual é a última linha do erro?
- O mesmo, dentro de um `try/except ValueError as erro:` com `print(erro)`: o que aparece?
- Uma função `dividir(a, b)` que faz `raise ValueError('Não dá para dividir por zero.')` quando `b` é 0. Chame com e sem `try`.
- `print(0 <= 5 <= 10)`, `print(0 <= 15 <= 10)` e `print(not 0 <= 15 <= 10)`: o que cada um mostra?

## Pronto para fazer o projeto quando

- [ ] Sei explicar com as minhas palavras o que o `raise` faz.
- [ ] Sei dizer o que acontece com as linhas depois do `raise`.
- [ ] Sei por que o `raise` fica na classe e o `try/except` fica no `main`.
- [ ] Sei ler `not 0 <= andar <= 10` em voz alta.
