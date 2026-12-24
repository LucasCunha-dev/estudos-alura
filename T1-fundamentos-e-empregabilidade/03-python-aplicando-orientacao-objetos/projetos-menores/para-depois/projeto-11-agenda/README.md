# Projeto 11 · Agenda de contatos (degrau 11 de 15)

Uma agenda de contatos que funciona como as coleções do Python: `len(agenda)`, `for contato in agenda`, `'ana' in agenda` e `agenda['ana']`.

**Tempo:** uns 75 minutos. **Para rodar:** de dentro desta pasta, `py main.py`; os testes, `py testes.py`.

**Arquivos** (já criados, vazios):

```
projeto-11-agenda/
├── main.py
├── testes.py            # os testes automáticos (a boa prática nova deste degrau)
└── modelos/
    ├── __init__.py
    ├── contato.py
    └── agenda.py
```

## O que você já sabe e vai usar

- Degraus 6 a 10: classe, `__init__`, `__str__`, `raise`, `@property`, dicas de tipo, composição e módulos.
- Degraus 1 a 5: dicionário (`in`, `.values()`), `for`, `match/case`, `main()`.

## A novidade: métodos especiais de coleção

### O que é

O `__init__` e o `__str__` são métodos especiais: você escreve, e o Python chama sozinho na hora certa. Existem vários outros, e cada um ensina o seu objeto a funcionar com um recurso da linguagem:

| Quando você escreve | O Python chama |
|---|---|
| `len(agenda)` | `agenda.__len__()` |
| `for contato in agenda:` | `agenda.__iter__()` |
| `'ana' in agenda` | `agenda.__contains__('ana')` |
| `agenda['ana']` | `agenda.__getitem__('ana')` |
| `if agenda:` | `agenda.__bool__()` (se ele não existir, o Python usa o `__len__`: zero conta como falso) |

Com eles, quem usa a agenda escreve do jeito que já escreve com listas e dicionários, sem decorar métodos novos e sem tocar no dicionário de dentro.

### Como usar

Um exemplo com outro assunto, um álbum de figurinhas:

```python
from collections.abc import Iterator


class Album:
    """Álbum de figurinhas: guarda os números das figurinhas coladas."""

    def __init__(self, dono: str) -> None:
        self.dono = dono
        self._figurinhas: list[int] = []

    def colar(self, numero: int) -> None:
        """Cola a figurinha, se ela ainda não estiver no álbum."""
        if numero in self:                              # usa o __contains__ lá de baixo
            raise ValueError(f'A figurinha {numero} já está colada.')
        self._figurinhas.append(numero)

    def __len__(self) -> int:                           # len(album)
        return len(self._figurinhas)

    def __iter__(self) -> Iterator[int]:                # for numero in album:
        return iter(self._figurinhas)

    def __contains__(self, numero: object) -> bool:     # numero in album
        return numero in self._figurinhas

    def __getitem__(self, posicao: int) -> int:         # album[0]
        return self._figurinhas[posicao]

    def __bool__(self) -> bool:                         # if album:
        return len(self._figurinhas) > 0


album = Album('Ana')
print(bool(album))          # False: álbum vazio
album.colar(10)
album.colar(7)
print(len(album))           # 2
print(7 in album)           # True
print(album[0])             # 10
for numero in album:        # 10, depois 7
    print(numero)
```

- `iter(lista)` devolve um "percorredor" da lista: é o que o `for` usa por baixo dos panos. `Iterator[int]` é a dica de tipo dele.
- O `__getitem__` recebe o que estiver entre os colchetes: um número (como na lista) ou um texto (como no dicionário).

### Padrões (o jeito certo)

- **Cada método especial devolve o tipo certo:** `__len__` devolve `int`; `__contains__` e `__bool__` devolvem `bool`; `__iter__` devolve o `iter(...)` de alguma coisa.
- **Quando não acha, levante o erro que o Python espera:** `KeyError` para chave (como o dicionário) e `IndexError` para posição (como a lista). Não devolva `None`: quem usa só vai descobrir o problema três linhas depois, num lugar que não tem nada a ver.
- **A coleção de dentro continua com `_`.** Os métodos especiais são a porta da frente.

### Erros comuns

- **`__len__` que devolve algo que não é `int`:** o `len()` dá `TypeError`.
- **`__iter__` que devolve a lista** (`return self._contatos`) em vez de `iter(...)`: dá `TypeError: iter() returned non-iterator of type 'list'`.
- **`print(erro)` de um `KeyError` mostra a mensagem entre aspas** (`'Zé não está na agenda.'`). É assim mesmo com o `KeyError`.
- **Chamar `agenda.__len__()` direto:** funciona, mas o certo é `len(agenda)`. O método especial é para o Python chamar.

## Boa prática nova: testes automáticos com `assert`

Até aqui, você conferia tudo com `print`, olhando a tela. O `assert` confere por você:

```python
assert 2 + 2 == 4                               # verdade: não acontece nada
assert len([1, 2, 3]) == 3, 'a lista devia ter 3'
assert 10 > 20, 'dez não é maior que vinte'     # falso: AssertionError: dez não é maior que vinte
```

- Se a condição for verdadeira, o `assert` não faz nada. Se for falsa, ele levanta `AssertionError` com a mensagem.
- Os testes ficam no `testes.py`, separados do programa, cada um numa função. No fim do arquivo, chame todas e mostre `Todos os testes passaram.`.
- Para testar que um erro **acontece**:

```python
try:
    int('abc')
    assert False, 'devia ter dado ValueError'   # se chegou aqui, o erro não aconteceu
except ValueError:
    pass                                         # era esperado: o teste passou
```

Rode `py testes.py` sempre que mudar alguma coisa. Se aparecer `AssertionError`, o traceback mostra qual `assert` falhou.

Isso só funciona porque, no degrau 10, as classes pararam de fazer `input` e `print`: dá para testar a `Agenda` sem ninguém digitar nada.

## Passo a passo

### Passo 1 · o `Contato`

`modelos/contato.py`: `Contato(nome, telefone)`.

- Nome vazio dá `raise`. O telefone tem de ter só números, com 10 ou 11 dígitos (DDD e número); senão, `raise`. Dica: `'11987654321'.isdigit()` dá `True`.
- `nome` e `telefone` com `@property`, só de leitura.
- `__str__`: `Ana · (11) 98765-4321`. Para fatiar o texto: `t[:2]` são os 2 primeiros caracteres, `t[2:-4]` é o meio e `t[-4:]` são os 4 últimos.

**Confira:**
- `Contato('Ana', '11987654321')` mostra `Ana · (11) 98765-4321`;
- `Contato('Beto', '1133334444')` mostra `Beto · (11) 3333-4444`;
- `Contato('Carla', '123')` e `Contato('Dani', '11 98765-4321')` dão erro.

### Passo 2 · a `Agenda` e o primeiro teste

`modelos/agenda.py`: `Agenda()`, que guarda os contatos num dicionário, com o nome **em minúsculas** como chave. Assim, `'ana'`, `'Ana'` e `'ANA'` acham a mesma pessoa. Método `adicionar(contato)`: nome repetido dá `raise`.

Depois, escreva o `__len__` e o primeiro teste, no `testes.py`:

```python
from modelos.agenda import Agenda
from modelos.contato import Contato


def testar_tamanho() -> None:
    agenda = Agenda()
    assert len(agenda) == ___
    agenda.adicionar(Contato('Ana', '11987654321'))
    assert len(agenda) == ___


testar_tamanho()
print('Todos os testes passaram.')
```

**Confira:** `py testes.py` mostra `Todos os testes passaram.`. Troque um dos números do `assert` por um errado e veja o `AssertionError`. Depois, desfaça.

### Passo 3 · `__contains__`

`'ana' in agenda` dá `True` se o contato existe, sem ligar para maiúsculas.

Esqueleto para completar:

```python
    def __contains__(self, nome: str) -> bool:
        return nome.___() in self.___
```

**Confira:** com a Ana na agenda, `'ANA' in agenda` é `True` e `'Zé' in agenda` é `False`. Escreva o teste `testar_contem()`.

### Passo 4 · `__getitem__`

`agenda['ana']` devolve o `Contato`. Nome que não existe: `raise KeyError(f'{nome} não está na agenda.')`.

**Confira:** `agenda['ANA']` devolve a Ana, e `agenda['Zé']` dá `KeyError`. Teste os dois no `testes.py` (o segundo com o `try/except` da boa prática).

### Passo 5 · `__iter__`

`for contato in agenda:` percorre os contatos (os valores do dicionário), na ordem em que foram adicionados.

**Confira:** com a Ana e o Beto na agenda, um `for` que mostra cada contato mostra a Ana e depois o Beto.

### Passo 6 · `__bool__`

`if not agenda:` mostra `Agenda vazia.`. Depois que funcionar, faça um experimento: ponha `#` na frente das linhas do `__bool__` e rode os testes de novo.

**Confira:** continua funcionando, porque sem o `__bool__` o Python usa o `__len__`. Tire os `#`.

### Passo 7 · remover

`remover(nome)`: tira o contato. Nome que não existe dá `KeyError`, como no `__getitem__`.

**Confira:** depois de remover a Ana, `len(agenda)` dá `1` e `'ana' in agenda` dá `False`.

### Passo 8 · o menu

`main.py`: 1 adicionar, 2 buscar por nome, 3 listar, 4 remover, 0 sair. O `try/except` segura os dois tipos de erro de uma vez: `except (ValueError, KeyError) as erro:`.

**Confira:** com a agenda vazia, listar mostra `Agenda vazia.`; buscar um nome que não existe mostra a mensagem, sem fechar o programa.

### Passo 9 · os testes completos

No `testes.py`, uma função de teste para cada método especial e para cada regra do `Contato` (telefone curto, telefone com letra ou espaço, nome repetido).

**Confira:** `py testes.py` mostra `Todos os testes passaram.`.

## Pronto quando

- [ ] Sei dizer qual método especial o Python chama em `len(x)`, `for i in x`, `a in x`, `x[a]` e `if x:`.
- [ ] Sei explicar por que o `__getitem__` levanta `KeyError` em vez de devolver `None`.
- [ ] Sei explicar o que o `assert` faz e por que os testes ficam num arquivo separado.
- [ ] Sei explicar por que dá para testar a `Agenda` sem digitar nada.

## Subindo um degrau (opcional)

- `__delitem__`: `del agenda['ana']` remove o contato. É mais um método especial.
- Aceitar telefone digitado com espaço, traço e parênteses, guardando só os dígitos. Dica: `''.join(c for c in texto if c.isdigit())`.
