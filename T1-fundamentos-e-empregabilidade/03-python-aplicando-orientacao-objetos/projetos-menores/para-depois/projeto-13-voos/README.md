# Projeto 13 · Painel de voos do aeroporto (degrau 13 de 15)

O painel de partidas de um aeroporto: os voos em ordem de horário, cada um com o seu status (programado, atrasado, embarcando, decolou ou cancelado).

**Tempo:** uns 90 minutos. **Para rodar:** de dentro desta pasta, `py main.py`; os testes, `py testes.py`.

**Arquivos** (já criados, vazios): `main.py`, `testes.py`, `modelos/__init__.py`, `modelos/status_voo.py`, `modelos/voo.py` e `modelos/painel.py`.

## O que você já sabe e vai usar

- Degraus 6 a 12: classes, `raise`, `@property`, `@staticmethod`, composição, métodos especiais de coleção e de comparação, testes com `assert`.

## A novidade: `Enum` e `@dataclass`

### O que é

- **`Enum`** é um tipo com uma lista fechada de opções. Em vez de guardar o status como o texto `'atrasado'` (que alguém pode escrever `'Atrasado'`, `'atrazado'`...), você usa `StatusVoo.ATRASADO`, e não existe outro jeito de escrever. Errou o nome, o Python avisa na hora.
- **`StrEnum`** é um `Enum` em que cada opção também é um texto. É bom para mostrar na tela e, no degrau 15, para salvar em arquivo.
- **`@dataclass`** escreve sozinho o `__init__`, o `__repr__` e o `__eq__` de uma classe, a partir da lista de atributos com dica de tipo. É o que você escreveu à mão nos degraus 6 a 12, numa linha só.

### Como usar: `Enum`

```python
from enum import Enum, StrEnum


class Semaforo(Enum):
    VERDE = 1
    AMARELO = 2
    VERMELHO = 3


cor = Semaforo.VERDE
print(cor)                      # Semaforo.VERDE
print(cor.name, cor.value)      # VERDE 1
print(Semaforo(3))              # Semaforo.VERMELHO   (acha a opção pelo valor)
print(cor == Semaforo.VERDE)    # True
for opcao in Semaforo:          # percorre as opções, na ordem
    print(opcao.name)


class Tamanho(StrEnum):
    P = 'pequeno'
    M = 'médio'
    G = 'grande'


print(Tamanho.M)                # médio   (o StrEnum mostra o texto)
print(Tamanho('grande'))        # grande
```

### Como usar: `@dataclass`

```python
from dataclasses import dataclass, field


@dataclass
class Tarefa:
    titulo: str
    minutos: int = 30                                    # valor padrão
    etiquetas: list[str] = field(default_factory=list)   # lista: sempre com default_factory

    def __post_init__(self) -> None:                     # roda logo depois do __init__ que o dataclass escreveu
        if not self.titulo.strip():
            raise ValueError('O título não pode ficar vazio.')


t1 = Tarefa('Estudar')
t2 = Tarefa('Estudar')
print(t1)            # Tarefa(titulo='Estudar', minutos=30, etiquetas=[])   <- o __repr__ veio pronto
print(t1 == t2)      # True                                                 <- o __eq__ também
t1.etiquetas.append('python')
print(t2.etiquetas)  # []: cada tarefa tem a sua lista
```

- `field(default_factory=list)` cria uma lista **nova** para cada objeto. Se você escrever `etiquetas: list[str] = []`, o próprio `@dataclass` recusa, com um `ValueError` que diz `use default_factory`. É a armadilha da lista do degrau 10, e o dataclass te protege dela.
- O `__post_init__` é onde vão as validações.
- `@dataclass(order=True)` escreve também o `__lt__` (e o `<=`, o `>` e o `>=`), comparando os atributos **na ordem em que aparecem**, como uma tupla do degrau 12:

```python
@dataclass(order=True)
class Versao:
    maior: int
    menor: int


print(sorted([Versao(2, 0), Versao(1, 10), Versao(1, 9)]))
# [Versao(maior=1, menor=9), Versao(maior=1, menor=10), Versao(maior=2, menor=0)]
```

- `field(compare=False)` tira um atributo do `==` e da ordenação.
- `@dataclass(frozen=True)` cria objetos que não mudam depois de criados (e que ganham `__hash__`).

### Padrões (o jeito certo)

- **Escolhas fixas viram `Enum`**, nunca texto solto: `StatusVoo.ATRASADO`, e não `'atrasado'`.
- **Classe que é principalmente "um punhado de dados" vira `@dataclass`.** Classe com muita regra e pouco dado (como o `Painel` ou a `Tabela` do degrau 12) pode continuar escrita à mão.
- **Lista ou dicionário num dataclass: sempre `field(default_factory=...)`.**
- **As validações vão no `__post_init__`.**

### Erros comuns

- **Comparar com o texto:** `voo.status == 'Atrasado'` até funciona com `StrEnum`, mas aí o `Enum` perde a graça. Compare com `StatusVoo.ATRASADO`.
- **Atributo sem dica de tipo num dataclass:** `destino = ''` não vira parâmetro do `__init__`. No dataclass, todo atributo leva `: tipo`.
- **Atributo sem valor padrão depois de um com valor padrão:** dá `TypeError` (*non-default argument follows default argument*). Os sem padrão vêm primeiro.

## Boa prática nova: o Ruff, um revisor automático

O Ruff lê o seu código e aponta problemas antes de rodar: um `import` que ninguém usa, uma variável criada e nunca usada, uma comparação estranha. É muito usado nas empresas, e é rápido.

```
py -m pip install ruff
py -m ruff check .
```

- `pip` é o instalador de pacotes do Python: ele baixa ferramentas que não vêm junto com o Python.
- O `.` quer dizer "esta pasta".
- `py -m ruff check . --fix` conserta sozinho o que for seguro consertar.
- Existe também o `py -m ruff format .`, que arruma espaços e quebras de linha. Ele troca as aspas simples por duplas, que é o padrão mais usado no mercado. Experimente num arquivo e veja o que muda.

## Passo a passo

### Passo 1 · o status

`modelos/status_voo.py`: `StatusVoo(StrEnum)`, com `PROGRAMADO = 'Programado'`, `ATRASADO = 'Atrasado'`, `EMBARCANDO = 'Embarcando'`, `DECOLOU = 'Decolou'` e `CANCELADO = 'Cancelado'`.

**Confira:** `for status in StatusVoo: print(status)` mostra os 5 textos, na ordem.

### Passo 2 · o `Voo` como dataclass

Em `modelos/voo.py`, esqueleto para completar:

```python
from dataclasses import dataclass, field

from modelos.status_voo import StatusVoo


@dataclass(order=True)
class Voo:
    horario: str                     # 'HH:MM'. Vem primeiro porque é ele que ordena
    codigo: str
    destino: str = field(compare=False)
    status: StatusVoo = field(default=StatusVoo.___, compare=False)
    passageiros: list[str] = field(default_factory=___, compare=False, repr=False)
```

Só o `horario` e o `codigo` entram na comparação: dois voos com o mesmo horário e o mesmo código são o mesmo voo, e a ordem é pelo horário (e pelo código, se o horário empatar).

**Confira:** `print(Voo('14:30', 'LA3456', 'Recife'))` mostra `Voo(horario='14:30', codigo='LA3456', destino='Recife', status=<StatusVoo.PROGRAMADO: 'Programado'>)`. Você não escreveu nenhum `__init__` nem `__repr__`.

### Passo 3 · validar no `__post_init__`

- **horário:** no formato `HH:MM`, com 5 caracteres, `:` no meio, horas de 00 a 23 e minutos de 00 a 59. Dica: confira o tamanho e o `:` primeiro; depois, `hora, minuto = self.horario.split(':')`, `.isdigit()` e `int(...)`.
- **código:** 6 letras ou números (`.isalnum()`), guardado em maiúsculas (`self.codigo = self.codigo.upper()`).

Como o horário vai ser validado de novo no passo 5 (no `atrasar`), ponha essa validação num `@staticmethod validar_horario(horario)` (degrau 9) e chame dos dois lugares.

**Confira:** `Voo('25:00', 'AB1234', 'Natal')`, `Voo('9:15', 'AB1234', 'Natal')` e `Voo('10:00', 'AB-12', 'Natal')` dão `ValueError`, e `Voo('09:15', 'g31020', 'Salvador').codigo` é `'G31020'`.

### Passo 4 · o `==` e o `<` que vieram de graça

**Confira:**
- `Voo('09:15', 'G31020', 'Salvador') == Voo('09:15', 'g31020', 'Outro lugar')` dá `True`: o destino ficou fora da comparação, e o código foi para maiúsculas;
- `sorted([Voo('14:30', 'LA3456', 'Recife'), Voo('09:15', 'G31020', 'Salvador'), Voo('11:00', 'AD4512', 'Porto Alegre')])` põe os voos das 09:15, das 11:00 e das 14:30, nessa ordem.

Repare: o texto `'09:15'` vem antes de `'14:30'` porque os dois têm o mesmo formato, com o zero na frente. É por isso que o `9:15` sem zero é recusado.

### Passo 5 · a vida de um voo

Métodos no `Voo`, cada um com a sua regra (`raise` quando não pode):

- `atrasar(novo_horario)`: só se estiver `PROGRAMADO` ou `ATRASADO`. Valida o novo horário e muda o status para `ATRASADO`.
- `embarcar()`: só de `PROGRAMADO` ou `ATRASADO` para `EMBARCANDO`.
- `decolar()`: só de `EMBARCANDO` para `DECOLOU`.
- `cancelar()`: de qualquer status, menos `DECOLOU` e `CANCELADO`.
- `reservar(nome)`: põe o nome nos `passageiros`; não pode se o voo já decolou ou foi cancelado.

Dica: `if self.status not in (StatusVoo.PROGRAMADO, StatusVoo.ATRASADO): raise ...`.

**Confira:**
- `decolar()` num voo programado dá a mensagem;
- `embarcar()` e depois `decolar()` funcionam, e `cancelar()` depois disso dá a mensagem;
- `reservar('Ana')` num voo não muda os `passageiros` de outro voo.

### Passo 6 · o `Painel`

`modelos/painel.py`, uma classe comum (muita regra, pouco dado):

- `adicionar(voo)`: código repetido dá `raise`;
- `__getitem__(codigo)`: devolve o voo; código que não existe dá `KeyError`;
- `__len__`, e um `__iter__` em ordem de horário: `iter(sorted(self._voos))`;
- `por_status(status)`: a lista dos voos com aquele status.

Para o `por_status`, um jeito curto de montar listas, a **list comprehension**:

```python
numeros = [5, 12, 8, 30]
grandes = [n for n in numeros if n > 10]     # [12, 30]
dobros = [n * 2 for n in numeros]            # [10, 24, 16, 60]
```

Leia assim: "`n`, para cada `n` em `numeros`, se `n > 10`". É o `for` com `append` do degrau 3, numa linha.

**Confira:** com os três voos do passo 4, atrase o `G31020` para `12:30`. O painel fica: 11:00 `AD4512`, 12:30 `G31020` (Atrasado), 14:30 `LA3456`. E `painel.por_status(StatusVoo.ATRASADO)` tem só o `G31020`.

### Passo 7 · a tela

`__str__` do `Voo`: `12:30  G31020  Salvador        Atrasado`. O `main.py` mostra o painel e um menu para atrasar, embarcar, decolar, cancelar, reservar e filtrar por status, pedindo o código do voo. Para escolher o status do filtro, mostre as opções numeradas com `enumerate(StatusVoo, start=1)` e pegue a escolhida com `list(StatusVoo)[numero - 1]`.

**Confira:** pelo menu, faça o roteiro do passo 6 e veja o painel mudar.

### Passo 8 · Ruff e testes

Rode `py -m ruff check .` e conserte o que ele apontar. No `testes.py`: a validação do horário e do código, o `==`, a ordem, cada mudança de status (as permitidas e as proibidas) e as listas de passageiros separadas.

**Confira:** o Ruff diz `All checks passed!` e `py testes.py` mostra `Todos os testes passaram.`.

## Pronto quando

- [ ] Sei explicar por que `StatusVoo.ATRASADO` é melhor que o texto `'atrasado'`.
- [ ] Sei dizer o que o `@dataclass` escreveu por mim.
- [ ] Sei explicar o `field(default_factory=list)` e a armadilha que ele evita.
- [ ] Sei explicar por que o `order=True` ordena pelo horário.

## Subindo um degrau (opcional)

- Um `@dataclass(frozen=True)` para uma `Reserva(nome, assento)`. Tente mudar o assento depois de criada e veja o erro.
- `atrasar_minutos(minutos)`, que calcula o novo horário somando minutos ao `HH:MM`. Dica: transforme tudo em minutos, some e volte com `divmod(total, 60)`.
