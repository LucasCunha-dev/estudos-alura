# Projeto 12 · Tabela do campeonato (degrau 12 de 15)

A tabela de um campeonato de futebol: registrar os jogos, calcular os pontos e montar a classificação com os critérios de desempate.

**Tempo:** uns 90 minutos. **Para rodar:** de dentro desta pasta, `py main.py`; os testes, `py testes.py`.

**Arquivos** (já criados, vazios): `main.py`, `testes.py`, `modelos/__init__.py`, `modelos/clube.py` e `modelos/tabela.py`.

## O que você já sabe e vai usar

- Degraus 6 a 11: classes, `raise`, `@property`, composição, módulos, `enumerate`, métodos especiais de coleção e testes com `assert`.
- Degraus 1 a 5: dicionário, `for`, funções.

## A novidade: métodos especiais de comparação e ordenação

### O que é

- **`__repr__`**: como o objeto aparece para **quem programa** (numa lista, no terminal, no depurador). O `__str__` é para **quem usa** o programa.
- **`__eq__`**: o que faz dois objetos serem **iguais** (`==`). Sem ele, dois objetos só são iguais se forem o mesmo objeto na memória.
- **`__hash__`**: o número que o Python usa para guardar o objeto num `set` ou como chave de dicionário. **Quando você escreve o `__eq__`, o Python apaga o `__hash__`**, e o objeto deixa de entrar num `set`. Se precisar, escreva o `__hash__` com o mesmo critério do `__eq__`.
- **`__lt__`** (de *less than*, "menor que"): o que faz um objeto vir **antes** de outro. Com ele, `sorted()`, `min()` e `max()` funcionam sem mais nada.
- **`key=` com `lambda`**: um jeito de ordenar por outro critério, sem mudar a classe.

### Como usar

Um exemplo com outro assunto, figurinhas:

```python
class Figurinha:
    def __init__(self, numero: int, selecao: str) -> None:
        self.numero = numero
        self.selecao = selecao

    def __repr__(self) -> str:
        return f'Figurinha({self.numero}, {self.selecao!r})'

    def __eq__(self, outra: object) -> bool:
        if not isinstance(outra, Figurinha):
            return NotImplemented              # "não sei comparar com isso"
        return self.numero == outra.numero

    def __hash__(self) -> int:
        return hash(self.numero)               # o mesmo critério do __eq__

    def __lt__(self, outra: object) -> bool:
        if not isinstance(outra, Figurinha):
            return NotImplemented
        return self.numero < outra.numero


pacote = [Figurinha(30, 'Gana'), Figurinha(2, 'Brasil'), Figurinha(15, 'Japão'), Figurinha(2, 'Brasil')]
print(pacote[0])                  # Figurinha(30, 'Gana'): sem __str__, o print usa o __repr__
print(pacote[1] == pacote[3])     # True: o mesmo número
print(len(set(pacote)))           # 3: o set tirou a repetida
print(sorted(pacote))             # [Figurinha(2, 'Brasil'), Figurinha(2, 'Brasil'), Figurinha(15, 'Japão'), Figurinha(30, 'Gana')]
print(max(pacote))                # Figurinha(30, 'Gana')
```

- `isinstance(outra, Figurinha)` pergunta: "a outra é uma `Figurinha`?".
- `return NotImplemented` (é `return`, e não `raise`) avisa o Python que este método não sabe comparar com aquele tipo. O Python então tenta pelo outro lado e, se ninguém souber, o `==` dá `False`.
- `{self.selecao!r}` mostra o texto com aspas, como ele aparece no código: `'Gana'`.

Ordenar por outro critério, com `key=` e `lambda`:

```python
palavras = ['abacaxi', 'uva', 'banana']
print(sorted(palavras, key=len))                  # ['uva', 'banana', 'abacaxi']
print(max(palavras, key=len))                     # abacaxi
print(sorted(pacote, key=lambda f: f.selecao))    # em ordem alfabética de seleção
```

- `key=` recebe uma função que diz **por qual informação** comparar.
- `lambda f: f.selecao` é uma função de uma linha só, sem nome: recebe `f` e devolve `f.selecao`.

Tuplas se comparam por partes: a primeira posição decide; se empatar, a segunda; e assim por diante.

```python
print((6, 2, 4) > (6, 2, 1))      # True: empatou no 6 e no 2, e 4 é maior que 1
```

### Padrões (o jeito certo)

- **Uma ordem natural no `__lt__`; as outras, com `key=`.** A classificação é o jeito natural de ordenar clubes. "Melhor ataque" é outro critério, e vai num `key=`.
- **`__eq__` e `__hash__` usam o mesmo atributo**, e esse atributo não pode mudar depois. Por isso, o nome do clube é só de leitura.
- **`return NotImplemented`** quando o outro lado não é do seu tipo.
- **`__repr__` em toda classe**: é o que você vai ver quando algo der errado.

### Erros comuns

- **`__eq__` sem `__hash__`, e depois um `set` de clubes:** dá `TypeError: unhashable type: 'Clube'`.
- **`raise NotImplemented` em vez de `return NotImplemented`:** dá `TypeError`, porque `NotImplemented` não é um erro.
- **Tabela de cabeça para baixo:** faltou o `reverse=True`. No `__lt__`, o "menor" é o pior colocado.

## Boa prática nova: uma ordem natural, as outras com `key=`

É o primeiro padrão aí de cima. Antes de escrever um `__lt__`, pergunte: "existe **um** jeito óbvio de ordenar isto?". Se existe, ele vai no `__lt__`. Se depende da tela ou da pergunta, use `key=`.

## As regras do campeonato

- Vitória vale 3 pontos; empate, 1; derrota, 0.
- Saldo de gols = gols marcados − gols sofridos.
- Desempate, nesta ordem: pontos, vitórias, saldo de gols, gols marcados.

Os clubes, na ordem de inscrição: **Trovão, Ventania, Maré Alta, Serra Azul**. Os jogos:

| Jogo | Mandante | Placar | Visitante |
|---|---|---|---|
| 1 | Ventania | 3 x 0 | Maré Alta |
| 2 | Trovão | 2 x 1 | Ventania |
| 3 | Ventania | 2 x 0 | Serra Azul |
| 4 | Trovão | 1 x 0 | Serra Azul |
| 5 | Maré Alta | 2 x 1 | Trovão |
| 6 | Maré Alta | 1 x 1 | Serra Azul |

## Passo a passo

### Passo 1 · o `Clube`

`modelos/clube.py`: `Clube(nome)`, com `vitorias`, `empates`, `derrotas`, `gols_pro` e `gols_contra` começando em 0.

- `nome` só de leitura (`@property`): ele vai ser a identidade do clube no `__eq__` e no `__hash__`, então não pode mudar. Os números ficam públicos, para o código não crescer demais; só o `registrar_jogo` mexe neles.
- `registrar_jogo(gols_feitos, gols_sofridos)`: gols negativos dão `raise`. Soma os gols e conta a vitória, o empate ou a derrota.
- `@property` calculadas: `pontos`, `jogos` e `saldo`.

**Confira:** um `Clube('Ventania')` com os jogos 3 x 0, 1 x 2 e 2 x 0 fica com 6 pontos, 3 jogos e saldo +4.

### Passo 2 · `__repr__`

**Confira:** `print([clube])` mostra `[Clube('Ventania', pontos=6)]`, e não `[<modelos.clube.Clube object at 0x...>]`.

### Passo 3 · `__eq__`

Dois clubes são iguais quando têm o mesmo nome.

Esqueleto para completar:

```python
    def __eq__(self, outro: object) -> bool:
        if not isinstance(outro, ___):
            return ___
        return self.___ == outro.___
```

**Confira:** `Clube('Ventania') == Clube('Ventania')` dá `True` (antes do `__eq__`, dava `False`), e `Clube('Ventania') == 'Ventania'` dá `False`.

### Passo 4 · `__hash__`

Antes de escrever, teste `{Clube('Ventania'), Clube('Ventania')}`: dá `TypeError: unhashable type: 'Clube'`. Agora escreva o `__hash__`, usando o nome.

**Confira:** `len({Clube('Ventania'), Clube('Ventania'), Clube('Trovão')})` dá `2`.

### Passo 5 · a `Tabela`

`modelos/tabela.py`: guarda os clubes num dicionário, pelo nome.

- `inscrever(nome)`: cria o `Clube`; nome repetido dá `raise`.
- `registrar_partida(mandante, gols_mandante, visitante, gols_visitante)`: clube não inscrito dá `KeyError`; um clube contra ele mesmo dá `ValueError`. Chama o `registrar_jogo` dos dois clubes.
- `__len__` e `__getitem__` (pelo nome), como no degrau 11.

**Confira:** inscreva os 4 clubes, registre os 6 jogos e veja `tabela['Trovão']`: `Clube('Trovão', pontos=6)`.

### Passo 6 · ordenar só pelos pontos

Método `classificacao()`, por enquanto assim: `sorted(..., key=lambda clube: clube.pontos, reverse=True)`.

**Confira:** o Trovão aparece em 1º e o Ventania em 2º, os dois com 6 pontos. Está **errado**: eles empataram nos pontos e nas vitórias, e o Ventania tem saldo melhor (+4 contra +1). O `sorted` deixou os empatados na ordem de inscrição.

### Passo 7 · desempate com tupla

Troque o `key` por uma tupla com os 4 critérios: `key=lambda clube: (clube.pontos, clube.vitorias, clube.saldo, clube.gols_pro)`.

**Confira:** agora o Ventania é o 1º e o Trovão, o 2º.

### Passo 8 · a ordem natural no `__lt__`

Leve a comparação da tupla para o `__lt__` do `Clube` (o "menor" é o pior colocado). A `classificacao()` vira só `sorted(self._clubes.values(), reverse=True)`, e o `lider()` vira `max(...)`, sem `key`.

**Confira:** a mesma classificação do passo 7, e `tabela.lider()` é o Ventania.

### Passo 9 · outro critério com `key=`

`melhor_ataque()`: o clube com mais gols marcados, com `max(..., key=lambda ...)`.

**Confira:** o Ventania, com 6 gols.

### Passo 10 · a tabela na tela

`__str__` do `Clube` como uma linha da tabela. Para alinhar, use o formato dentro da f-string: `{self.nome:<12}` (texto à esquerda, ocupando 12 espaços), `{self.pontos:>3}` (número à direita, em 3) e `{self.saldo:+}` (com sinal: `+4`, `-2`). O `main.py` mostra a classificação com a posição (`enumerate`), o líder e o melhor ataque.

**Confira:**

```
 #  Clube         P   J   V  SG
 1  Ventania      6   3   2  +4
 2  Trovão        6   3   2  +1
 3  Maré Alta     4   3   1  -2
 4  Serra Azul    1   3   0  -3
```

Os espaços podem variar; os números e a ordem, não.

### Passo 11 · testes

No `testes.py`: os pontos e o saldo de um clube, o `__eq__`, o `set`, a classificação na ordem certa, o líder e o melhor ataque.

**Confira:** `py testes.py` mostra `Todos os testes passaram.`.

## Pronto quando

- [ ] Sei explicar a diferença entre `__str__` e `__repr__`.
- [ ] Sei explicar por que o `set` parou de aceitar o clube depois do `__eq__`, e como resolvi.
- [ ] Sei explicar por que o `__lt__` compara uma tupla, e não só os pontos.
- [ ] Sei dizer quando uso o `__lt__` e quando uso `key=`.

## Subindo um degrau (opcional)

- `from functools import total_ordering` e `@total_ordering` em cima da classe: a partir do `__eq__` e do `__lt__`, ele cria o `<=`, o `>` e o `>=`. Atenção: aqui o `__eq__` usa o nome e o `__lt__` usa os números. Teste dois clubes diferentes empatados em tudo e veja o que o `<=` responde.
- Registrar os jogos a partir de textos como `'Ventania 3 x 0 Maré Alta'`, com um `@classmethod`. Dica: `texto.split(' x ')` dá `['Ventania 3', '0 Maré Alta']`; depois, `'Ventania 3'.rsplit(' ', 1)` dá `['Ventania', '3']` e `'0 Maré Alta'.split(' ', 1)` dá `['0', 'Maré Alta']`.
