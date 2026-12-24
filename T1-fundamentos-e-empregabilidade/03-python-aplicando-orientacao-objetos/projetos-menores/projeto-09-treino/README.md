# Projeto 09 · Ficha de treino da academia (degrau 9 de 9)

Um treino da academia com vários exercícios: adicionar, remover, ver a ficha e calcular o volume total (quanto peso você levantou).

**Do curso (aula 4):** a pasta `modelos` com uma classe por arquivo, o `from modelos.restaurante import Restaurante`, a composição `Restaurante` tem `Avaliacao`, o `receber_avaliacao` que **cria** a avaliação lá dentro, e a `@property media_avaliacoes` com `if not lista`, `sum(... for ...)`, `len` e `round`.

**Tempo:** uns 75 minutos. **Para rodar:** de dentro desta pasta, `py main.py`.

**Arquivos** (já criados, vazios):

```
projeto-09-treino/
├── main.py              # conversa com a pessoa: menu, input e print
└── modelos/
    ├── __init__.py      # vazio mesmo: avisa o Python que "modelos" é um pacote
    ├── exercicio.py     # a classe Exercicio
    └── treino.py        # a classe Treino
```

## O que você já sabe e vai usar

- Degraus 5 a 8: classe, `__init__`, `__str__`, `raise`, `try/except`, `@property`, dicas de tipo, docstrings.
- Degraus 1 a 4: listas, `for`, funções, `match/case` e o programa com `main()`.

## A novidade: composição e módulos

### O que é

- **Composição** é quando um objeto **tem** outros objetos dentro dele. O treino **tem** exercícios: ele guarda uma lista de objetos `Exercicio`. Repare no verbo: o treino *tem* exercícios, mas o treino não *é* um exercício. (O "é um" é herança, que vem no curso 3.)
- O objeto de fora conversa com os de dentro: para saber o volume do treino, o `Treino` pergunta o volume de cada `Exercicio` e soma.
- **Módulo** é um arquivo `.py`. **Pacote** é uma pasta de módulos com um `__init__.py` dentro. Cada classe no seu arquivo deixa o projeto organizado: quando o treino der problema, você sabe em que arquivo procurar.
- **`from modelos.exercicio import Exercicio`** quer dizer: "da pasta `modelos`, arquivo `exercicio.py`, traga a classe `Exercicio`".

### O jeito do curso: o restaurante e as avaliações

No curso, o `Restaurante` **tem** avaliações. Repare em três coisas que você vai usar no treino:

```python
from modelos.avaliacao import Avaliacao


class Restaurante:
    def __init__(self, nome, categoria):
        ...
        self._avaliacao = []                          # 1. a lista nasce vazia no __init__

    def receber_avaliacao(self, cliente, nota):
        avaliacao = Avaliacao(cliente, nota)          # 2. o restaurante CRIA a avaliação
        self._avaliacao.append(avaliacao)

    @property
    def media_avaliacoes(self):                       # 3. a média
        if not self._avaliacao:                       #    lista vazia: não dá para dividir por 0
            return 0
        soma_das_notas = sum(avaliacao._nota for avaliacao in self._avaliacao)
        quantidade_de_notas = len(self._avaliacao)
        return round(soma_das_notas / quantidade_de_notas, 1)
```

- **`if not self._avaliacao`**: lista vazia conta como `False`, então `not []` é `True`. Sem esse `if`, um restaurante sem avaliação daria `ZeroDivisionError` (dividir por zero).
- **`sum(avaliacao._nota for avaliacao in self._avaliacao)`**: "para cada avaliação da lista, pegue a nota, e some tudo". É um `for` dentro do `sum`.
- **`round(numero, 1)`**: arredonda com 1 casa depois da vírgula. `round(20.666, 1)` dá `20.7`.
- **Quem cria o objeto de dentro?** No curso, quem usa o restaurante passa só o nome e a nota, e o `receber_avaliacao` cria a `Avaliacao`. Assim o `app.py` nem precisa importar a `Avaliacao`. No treino você vai fazer dos dois jeitos.

### Como usar

Um exemplo com outro assunto, uma mochila de viagem com itens, em três arquivos:

`modelos/item.py`:

```python
class Item:
    """Uma coisa que vai na mochila."""

    def __init__(self, nome: str, peso_kg: float) -> None:
        self.nome = nome
        self.peso_kg = peso_kg

    def __str__(self) -> str:
        return f'{self.nome} ({self.peso_kg} kg)'
```

`modelos/mochila.py`:

```python
from modelos.item import Item


class Mochila:
    """Uma mochila com limite de peso, que guarda itens."""

    def __init__(self, dono: str, limite_kg: float) -> None:
        self.dono = dono
        self.limite_kg = limite_kg
        self._itens: list[Item] = []          # a mochila TEM itens

    def guardar(self, item: Item) -> None:
        """Guarda o item, se ainda couber."""
        if self.peso_total() + item.peso_kg > self.limite_kg:
            raise ValueError(f'{item.nome} não cabe: passa de {self.limite_kg} kg.')
        self._itens.append(item)

    def peso_total(self) -> float:
        """Soma o peso de todos os itens."""
        return sum(item.peso_kg for item in self._itens)

    def __str__(self) -> str:
        linhas = [f'Mochila de {self.dono}:']
        for item in self._itens:
            linhas.append(f'- {item}')        # usa o __str__ do Item
        return '\n'.join(linhas)
```

`main.py`:

```python
from modelos.item import Item
from modelos.mochila import Mochila


def main() -> None:
    mochila = Mochila('Ana', 10)
    mochila.guardar(Item('Barraca', 4.5))
    mochila.guardar(Item('Saco de dormir', 2.0))
    print(mochila)
    print(mochila.peso_total())    # 6.5


if __name__ == '__main__':
    main()
```

- `list[Item]` é a dica de tipo para "uma lista de objetos `Item`".
- `'\n'.join(linhas)` junta os textos da lista, um em cada linha.
- `sum(item.peso_kg for item in self._itens)` é a soma que o curso usou na média das avaliações: "some o peso de cada item da lista".

### Padrões (o jeito certo)

- **Um arquivo por classe**, com o nome da classe em minúsculas: a `Mochila` mora em `mochila.py`.
- **A lista de dentro é criada no `__init__`** (`self._itens = []`), e cada mochila tem a sua. Nunca como valor padrão de parâmetro (`def __init__(self, itens=[])`): esse `[]` é criado uma vez só, e **todas** as mochilas dividiriam a mesma lista.
- **A lista fica com `_`**: quem está fora usa os métodos (`guardar`), e não mexe na lista direto.
- **O objeto de fora pergunta aos de dentro** em vez de fazer a conta por eles: a mochila soma `item.peso_kg`; ela não sabe como o peso foi medido.

### Erros comuns

- **`ModuleNotFoundError: No module named 'modelos'`:** você rodou de outra pasta. Abra o terminal **dentro** da pasta do projeto (a que tem o `main.py`) e rode `py main.py`.
- **Rodar `py modelos/treino.py` direto:** dá o mesmo erro. Quem roda é sempre o `main.py`.
- **`ImportError: cannot import name 'Exercicio'`:** o nome da classe no `import` está diferente do nome no arquivo (maiúscula conta).

## Boa prática nova: cada parte faz a sua parte

As classes de `modelos/` **não fazem `print` nem `input`**. Elas guardam dados, aplicam as regras (`raise`) e devolvem respostas (`return`). Quem conversa com a pessoa é só o `main.py`.

Por quê: assim a mesma classe serve para um menu no terminal, um site ou um teste automático, sem mudar uma linha.

## Passo a passo

### Passo 1 · o `Exercicio`

Em `modelos/exercicio.py`: `Exercicio(nome, series, repeticoes, carga_kg=0.0)`.

- `raise` se o nome estiver vazio, se séries ou repetições forem menores que 1, ou se a carga for negativa. (Carga 0 vale: é exercício com o peso do corpo.)
- Os quatro atributos com `_` e `@property` só de leitura.
- `@property volume`, calculada: séries × repetições × carga.
- `__str__`: `Supino reto: 4x10 com 30 kg`. Com carga 0: `Flexão: 3x20 (peso do corpo)`. Dica: `f'{30.0:g}'` mostra `30`, sem o `.0`.

No `main.py`, importe e teste.

**Confira:** `Exercicio('Supino reto', 4, 10, 30)` mostra `Supino reto: 4x10 com 30 kg` e tem volume `1200`.

### Passo 2 · o `Treino`

Em `modelos/treino.py`: `Treino(nome)`, com a lista de exercícios criada vazia no `__init__`. Método `adicionar(exercicio)`.

Esqueleto para completar:

```python
from modelos.exercicio import Exercicio


class Treino:
    """Um treino da academia, que tem vários exercícios."""

    def __init__(self, nome: str) -> None:
        self.nome = nome
        self._exercicios: list[Exercicio] = ___

    def adicionar(self, exercicio: Exercicio) -> None:
        """Põe o exercício no fim do treino."""
        self._exercicios.___(exercicio)
```

**Confira:** importe as duas classes no `main.py`, crie um treino e adicione um exercício sem erro.

### Passo 3 · a ficha

`__str__` do `Treino`: o nome do treino e, embaixo, os exercícios numerados, cada um usando o `__str__` do próprio exercício. Para numerar, use `enumerate`:

```python
cores = ['azul', 'verde']
for numero, cor in enumerate(cores, start=1):
    print(numero, cor)    # 1 azul / 2 verde
```

**Confira**, com o treino `'A · Peito e tríceps'`:

```
A · Peito e tríceps
1. Supino reto: 4x10 com 30 kg
2. Crucifixo: 3x12 com 12 kg
3. Tríceps corda: 3x15 com 20 kg
```

### Passo 4 · o volume total

Método `volume_total()`: a soma do volume de cada exercício.

**Confira:** com os três exercícios do passo 3, dá `2532` (1200 + 432 + 900). Adicione `Exercicio('Flexão', 3, 20)`: o total continua `2532`.

### Passo 5 · a carga média (a `media_avaliacoes` do curso)

`@property media_carga`, do jeito do curso: se o treino não tiver exercício, devolve `0`; se tiver, soma a carga de cada exercício, divide pela quantidade e arredonda com 1 casa.

```python
    @property
    def media_carga(self) -> float:
        """A carga média dos exercícios, com 1 casa depois da vírgula."""
        if ___ self._exercicios:
            return 0
        soma = sum(exercicio.carga_kg for exercicio in self.___)
        return ___(soma / ___(self._exercicios), 1)
```

**Confira:** um treino vazio dá `0` (sem `ZeroDivisionError`). Com supino (30), crucifixo (12) e tríceps (20), dá `20.7`. Com a flexão (0) também, dá `15.5`.

### Passo 6 · sem exercício repetido

No `adicionar`, `raise` se já existir um exercício com o mesmo nome, sem ligar para maiúsculas (`'supino reto'` e `'Supino reto'` são o mesmo). Dica: compare os dois com `.lower()`.

**Confira:** adicionar `Exercicio('supino reto', 3, 8, 35)` dá a mensagem.

### Passo 7 · remover

Método `remover(nome)`: tira o exercício com esse nome (de novo sem ligar para maiúsculas). Nome que não está no treino dá `raise`.

**Confira:** `remover('crucifixo')` deixa o volume em `2100` e a carga média em `16.7`. `remover('Agachamento')` dá a mensagem.

### Passo 8 · o treino cria o exercício (o `receber_avaliacao` do curso)

Método `novo_exercicio(nome, series, repeticoes, carga_kg=0.0)`: ele mesmo cria o `Exercicio` e chama o `adicionar` (assim a regra do repetido vale aqui também).

```python
    def novo_exercicio(self, nome: str, series: int, repeticoes: int, carga_kg: float = 0.0) -> None:
        """Cria o exercício com estes dados e põe no treino."""
        exercicio = ___(nome, series, repeticoes, carga_kg)
        self.___(exercicio)
```

**Confira:** `treino.novo_exercicio('Agachamento', 4, 8, 40)` aparece na ficha como `Agachamento: 4x8 com 40 kg`. Agora apague o `from modelos.exercicio import Exercicio` do `main.py` e use só o `novo_exercicio`: tudo continua funcionando, igual ao `app.py` do curso, que não importava a `Avaliacao`.

### Passo 9 · o menu

No `main.py`, com `while`, `match/case` e `try/except ValueError`:

```
1 - adicionar exercício
2 - ver a ficha
3 - volume total e carga média
4 - remover exercício
0 - sair
```

O `main` pergunta os dados com `input` e chama o `treino.novo_exercicio(...)`. As classes não fazem `print` nem `input`.

**Confira:** digite letras nas séries, um exercício repetido e um nome que não existe no remover. O programa não fecha.

## Pronto quando

- [ ] Sei explicar "tem um" com as minhas palavras, usando o treino e os exercícios.
- [ ] Sei ler `from modelos.treino import Treino` em voz alta: de onde vem o quê.
- [ ] Sei explicar por que a lista de exercícios é criada dentro do `__init__`.
- [ ] Sei explicar por que as classes de `modelos/` não fazem `print` nem `input`.
- [ ] Sei explicar por que a média começa com `if not ...: return 0`, e o que o `round(x, 1)` faz.
- [ ] Sei a diferença entre `adicionar(exercicio)` e `novo_exercicio(nome, ...)`: quem cria o objeto em cada um?

## Subindo um degrau (opcional)

- Método `exercicio_mais_pesado()`, que devolve o exercício de maior carga (com `for` e uma variável que guarda o maior até agora).
- Uma classe `Ficha` (em `modelos/ficha.py`) que tem vários treinos (A, B, C): composição em dois níveis.

## Depois deste degrau

Você terminou a escada. O próximo é o projeto final do curso, que junta os 9 degraus num tema novo. Veja o README da pasta `projetos-menores`.
