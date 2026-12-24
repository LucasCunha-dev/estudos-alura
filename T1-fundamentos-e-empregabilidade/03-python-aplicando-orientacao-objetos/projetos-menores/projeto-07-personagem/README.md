# Projeto 07 · Personagem de RPG (degrau 7 de 9)

Personagens que atacam, recebem dano e se curam, até um deles cair.

**Do curso (aula 3):** o `_` na frente do atributo (`_ativo`), o `@property` só de leitura e a property que mostra o dado de outro jeito (`'⌧' if self._ativo else '☐'`). O setter é o passo a mais: o curso não fez, mas é ele que impede o valor errado.

**Tempo:** uns 65 minutos. **Arquivo:** só o `main.py`. **Para rodar:** de dentro desta pasta, `py main.py`.

## O que você já sabe e vai usar

- Degrau 5: classe, `__init__`, métodos, `__str__`.
- Degrau 6: `raise`, `try/except`, "valide primeiro, faça depois".

## A novidade: `@property` e setter

### O que é

Até agora, qualquer um podia escrever `celular.bateria = -500` de fora da classe, e a regra do `if` era pulada. O `@property` resolve isso.

- **`_` na frente do atributo** (`self._vida`) é um combinado entre programadores: "este é interno, não mexa de fora". O Python não impede, mas todo mundo respeita.
- **`@property`** cria um atributo "de mentira": por fora parece atributo (`p.vida`); por dentro é um método que devolve o `_vida`. Se não tiver setter, é **só leitura**, e `p.vida = 10` dá erro.
- **Setter** (`@vida.setter`) é o porteiro da troca. Quando alguém escreve `p.vida = 10`, o Python chama o setter, e ele decide o que fazer com o valor.
- **Property calculada** não guarda nada: responde na hora, olhando os outros atributos.

No curso, o restaurante guardou `self._ativo = False` e criou uma property que **mostra** esse `True`/`False` de um jeito mais bonito:

```python
    @property
    def ativo(self):
        return '⌧' if self._ativo else '☐'
```

Por dentro continua `True` ou `False`; por fora, quem lê `restaurante.ativo` vê o símbolo. E, como não tem setter, ninguém troca o `ativo` de fora: só o `alternar_estado()` muda o `_ativo`.

Se você lembra do Java: é o lugar do `getVida()` e do `setVida()`. Em Python não se escrevem métodos `get` e `set`: usa-se `@property`, e quem usa a classe continua escrevendo `p.vida`.

### Como usar

Um exemplo com outro assunto, uma caixa de som:

```python
class CaixaDeSom:
    def __init__(self, marca, volume=20):
        self._marca = marca
        self.volume = volume             # sem _ : passa pelo setter lá embaixo

    @property
    def marca(self):                     # só getter: a marca é só leitura
        return self._marca

    @property
    def volume(self):                    # getter: devolve o valor guardado
        return self._volume

    @volume.setter
    def volume(self, novo):              # setter: toda troca passa por aqui
        if novo < 0:
            novo = 0
        elif novo > 100:
            novo = 100
        self._volume = novo              # aqui sim, com _

    @property
    def mudo(self):                      # calculada: não guarda nada, só responde
        return self._volume == 0


caixa = CaixaDeSom('Boom', 300)    # o setter já corrige: fica 100
print(caixa.volume)                # 100 (o Python chamou o getter)
caixa.volume = -5                  # o Python chama o setter: fica 0
print(caixa.mudo)                  # True
caixa.marca = 'Outra'              # AttributeError: property 'marca' of 'CaixaDeSom' object has no setter
```

Repare no `__init__`: `self.volume = volume`, **sem** `_`. Isso chama o setter, então a regra vale também quando o objeto nasce.

### Padrões (o jeito certo)

- Atributo com regra: `_atributo` guardado + `@property` para ler + setter, se ele puder mudar.
- Atributo que nunca muda depois de criado (como um nome): só `@property`, sem setter.
- Os outros métodos usam a property, e não o `_atributo` direto. Assim, a regra fica **num lugar só**: o setter.
- Setter que **corrige** ou setter que **recusa** (`raise`)? Corrija quando a correção é a regra (vida abaixo de 0 vira 0: é assim no jogo). Recuse quando o valor não faz sentido nenhum (vida máxima negativa).

### Erros comuns

- **Dentro do setter, escrever `self.vida = novo` em vez de `self._vida = novo`:** o setter chama ele mesmo sem parar, até dar `RecursionError`.
- **Esquecer o `@property` em cima do getter:** o `@vida.setter` dá `AttributeError: 'function' object has no attribute 'setter'`.
- **Nome diferente no setter:** a property, o `@vida.setter` e o `def vida(self, novo)` têm de usar o mesmo nome.

## Boa prática nova: dicas de tipo (type hints)

```python
    def receber_dano(self, dano: int) -> None:
        ...
```

`dano: int` diz que o dano é um número inteiro, e `-> None` diz que o método não devolve nada. As dicas **não mudam** como o programa roda. Elas servem para quem lê o código e para o VS Code, que passa a sublinhar alguns erros antes de você rodar (por exemplo, passar um texto onde era número).

Os tipos que você vai usar agora: `int`, `float`, `str`, `bool` e `None`. Uma property leva a dica no retorno: `def vida(self) -> int:`. O `self` não leva dica.

A partir deste degrau, todo método leva dicas de tipo.

## Passo a passo

### Passo 1 · o problema

Crie a classe `Personagem` com `nome`, `vida_maxima` (padrão 100) e `vida` (nasce igual à vida máxima), do jeito do degrau 5, tudo sem `_`. Faça `p = Personagem('Lia')` e teste `p.vida = -50` e `p.vida = 9999`.

**Confira:** as duas linhas funcionam, e o personagem fica com vida negativa ou maior que a máxima. É esse o defeito.

### Passo 2 · vida só para ler

No `__init__`, troque `self.vida` por `self._vida` e crie o `@property vida`, que devolve `self._vida`.

**Confira:** `print(p.vida)` mostra `100`, e `p.vida = 50` dá `AttributeError`.

### Passo 3 · o setter

Crie o `@vida.setter`: abaixo de 0 vira 0; acima da vida máxima vira a vida máxima.

Esqueleto para completar:

```python
    @vida.setter
    def vida(self, nova):
        if nova < 0:
            nova = ___
        elif nova > self.___:
            nova = ___
        self.___ = nova
```

**Confira:** `p.vida = 9999` deixa em `100`, e `p.vida = -50` deixa em `0`.

### Passo 4 · o setter no `__init__`

No `__init__`, troque `self._vida = vida_maxima` por `self.vida = vida_maxima`. Atenção à ordem: o setter usa a vida máxima, então ela tem de ser guardada **antes**.

**Confira:** tudo dos passos 2 e 3 continua funcionando.

### Passo 5 · nome e vida máxima só para ler

`_nome` e `_vida_maxima`, cada um com `@property` sem setter. No `__init__`, `raise` se o nome estiver vazio ou se a vida máxima for menor que 1.

**Confira:** `p.nome = 'Outro'` dá `AttributeError`, e `Personagem('')` dá `ValueError`.

### Passo 6 · uma property calculada

`@property esta_vivo`: devolve `True` se a vida for maior que 0.

**Confira:** depois de `p.vida = 0`, `p.esta_vivo` é `False`.

### Passo 6b · uma property que mostra com símbolo (a do curso)

Do jeito do `ativo` do restaurante: `@property simbolo`, que devolve `'♥'` se o personagem estiver vivo e `'✖'` se não estiver. Use o `esta_vivo` do passo 6 e o ternário.

```python
    @property
    def simbolo(self):
        return ___ if self.___ else ___
```

**Confira:** com vida 100, `p.simbolo` é `♥`; depois de `p.vida = 0`, é `✖`. E `p.simbolo = '♥'` dá `AttributeError`, porque não tem setter.

### Passo 7 · dano e cura

- `receber_dano(dano)`: dano negativo dá `raise` (`'Dano não pode ser negativo. Para curar, use curar().'`). Depois, `self.vida -= dano`: o setter já cuida de não passar de 0.
- `curar(pontos)`: pontos menor ou igual a 0 dá `raise`; personagem fora de combate também (`'Lia está fora de combate: não dá para curar.'`).

**Confira**, com um `p = Personagem('Lia')` novo:
- `p.receber_dano(30)` → vida `70`;
- `p.curar(50)` → vida `100`, e não `120`;
- `p.receber_dano(150)` → vida `0`;
- `p.curar(10)` → a mensagem de fora de combate.

### Passo 8 · ataque, `__str__` e dicas de tipo

- Novo atributo `ataque` (padrão 10), só para ler.
- `atacar(self, outro)`: o outro personagem recebe dano igual ao seu ataque. Repare: um objeto chamando o método de outro objeto.
- `__str__`: `Lia | vida 70/100`, ou `Lia | fora de combate` quando a vida chegar a 0.
- Coloque dicas de tipo em todos os métodos.

**Confira:** `print(p)` mostra o formato certo nos dois casos.

### Passo 9 · a batalha

No `main`: `lia = Personagem('Lia', 100, 15)` e `orc = Personagem('Orc', 80, 20)`. Num `while`, enquanto os dois estiverem vivos: a Lia ataca; se o Orc ainda estiver vivo, ele ataca de volta. Mostre os dois a cada rodada.

**Confira:** na 5ª rodada a Lia cai, e o Orc vence com 5 de vida.

## Pronto quando

- [ ] Sei explicar o que o `_` na frente do atributo quer dizer.
- [ ] Sei explicar o que acontece quando alguém escreve `p.vida = 10`: quem o Python chama?
- [ ] Sei explicar por que o `__init__` usa `self.vida = ...` sem `_`.
- [ ] Sei a diferença entre uma property guardada (`vida`) e uma calculada (`esta_vivo`).
- [ ] Sei explicar o que o `ativo` do restaurante do curso devolvia, e por que ninguém conseguia trocar ele de fora.

## Subindo um degrau (opcional)

- Dano que varia: `import random` e `random.randint(self.ataque - 3, self.ataque + 3)`. A batalha deixa de dar sempre o mesmo resultado.
- Experiência: `ganhar_experiencia(pontos)` e uma `@property nivel` calculada, que começa em 1 e sobe 1 a cada 100 pontos.
