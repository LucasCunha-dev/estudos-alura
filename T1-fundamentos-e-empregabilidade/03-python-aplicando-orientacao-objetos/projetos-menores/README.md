# Projetos menores: a escada de 9 degraus

Nove projetos pequenos para treinar o que os cursos 1 e 2 ensinaram, com o Python de hoje. Cada degrau ensina **uma coisa nova** e usa tudo o que veio antes. Depois do degrau 9, vem o projeto final do curso.

## Como usar a escada

- **Na ordem, um degrau por vez.**
- Cada README tem a mesma forma: **o que é** a novidade, **como usar** (com um exemplo de outro assunto), os **padrões** (o jeito certo), os **erros comuns** e o **passo a passo**, com um **Confira** em cada passo para você saber se acertou antes de seguir.
- Onde aparece `___` num código, é para você completar.
- Só passe para o próximo degrau quando conseguir responder, em voz alta e sem olhar, as perguntas do **Pronto quando**. O **Subindo um degrau** é opcional: pule, se quiser ir mais rápido.
- Travou? Releia o "Como usar" do degrau. Se ainda estiver travado, pergunte: a ajuda vem em forma de dica, e não de resposta pronta.
- Para rodar: entrar na pasta do projeto e usar `py main.py`.

## Parte 1 · O básico do Python (revisão do curso 1)

| Degrau | Projeto | O que é novo | Boa prática nova | Tempo | Situação |
|---|---|---|---|---|---|
| 1 | [Cartão de visita](projeto-01-cartao-de-visita) | variáveis, tipos, `input`, f-string, métodos de texto | nomes que dizem o que guardam | 40 min | feito |
| 2 | [Bilheteria do parque](projeto-02-parque) | `if`/`elif`/`else`, `and`/`or`/`not`, ternário | do caso mais específico para o mais geral | 45 min | feito |
| 3 | [Verificador de senhas](projeto-03-senhas) | listas, `for`, `range`, `while`, `break`, `continue` | `for` ou `while`? | 60 min | feito |
| 4 | [Conversor de unidades](projeto-04-conversor) | funções (`def`, parâmetros, `return`), escopo, `try/except` | uma função, uma tarefa | 60 min | |

## Parte 2 · Orientação a objetos (o que o curso 2 ensinou)

| Degrau | Projeto | O que é novo | Boa prática nova | Tempo | Situação |
|---|---|---|---|---|---|
| 5 | [Celular](projeto-05-celular) | classe, objeto, construtor (`__init__`), `self`, métodos, `__str__`, `vars`/`dir`, `not` para alternar | nome de classe com maiúscula | 55 min | feito |
| 6 | [Elevador](projeto-06-elevador) | `raise`: o objeto recusa o que está errado; comparação encadeada | valide primeiro, faça depois | 50 min | |
| 7 | [Personagem de RPG](projeto-07-personagem) | `_atributo`, `@property` (com símbolo, como no curso) e setter | dicas de tipo | 65 min | |
| 8 | [Chamados de TI](projeto-08-chamados) | atributo de classe, lista da classe, `@classmethod`, tabela com `ljust`, `@staticmethod` | docstrings e constantes | 75 min | |
| 9 | [Ficha de treino](projeto-09-treino) | composição e módulos (`import` entre arquivos), média com `sum`/`len`/`round` | cada parte faz a sua parte | 75 min | |

Faltam umas 5 horas e 25 minutos de escada: o degrau 4 e os degraus 6 a 9.

### Onde cada assunto do curso é treinado

| O que o curso ensina | Aula | Degrau |
|---|---|---|
| classe com atributos direto nela, criar objeto, `vars()` e `dir()` | 1 | 5 |
| `__init__`, `self`, `__str__`, métodos, lista de objetos com `for` | 2 | 5 |
| `alternar_estado` com `not` | 3 | 5 |
| `_ativo` e `@property` que devolve `'⌧'`/`'☐'` | 3 | 7 |
| lista da classe (`restaurantes = []` e `append(self)`) e `total_restaurantes` | 2 e 3 | 8 |
| `@classmethod listar_restaurantes` com tabela em `ljust` | 3 | 8 |
| `.title()` e `.upper()` no `__init__` | 2 | 8 |
| `@staticmethod` (exercício da biblioteca) | 5 | 8 |
| pasta `modelos`, `from modelos.x import X`, `if __name__ == '__main__'` | 4 | 9 (e 4) |
| composição: `Restaurante` tem `Avaliacao`, `receber_avaliacao` cria a avaliação | 4 | 9 |
| `media_avaliacoes`: `if not lista`, `sum(... for ...)`, `len`, `round` | 4 | 9 |
| `0 < nota <= 5` (comparação encadeada) | 4 | 6 |

O que **não** está no curso, mas a escada usa porque deixa as classes mais seguras: `raise` (degrau 6), setter (7), dicas de tipo (7), segundo construtor `de_texto` e contador de classe (8), docstrings (8).

## Depois dos 9: o projeto final do curso

Fica em [projeto-final-do-curso](../projeto-final-do-curso): tema novo, começando do zero, de 2 a 3 horas, juntando a escada inteira. Classes que não nascem erradas (`raise` no construtor), métodos, `__str__`, `@property` com setter, atributo de classe, `@classmethod` como construtor alternativo, `@staticmethod`, composição em módulos e um menu no `main.py`. O roteiro é escrito quando você chegar lá.

## Guardados para depois

A pasta [para-depois](para-depois) tem 6 projetos que estavam na escada e saíram para ela ficar curta. Eles vão além do curso 2 (dicionários, outros métodos especiais, `@dataclass`, arquivos CSV e JSON, testes com o pytest) e são uma boa preparação para o projeto da trilha, o analisador de log. Não precisa fazer agora.
