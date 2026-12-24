# Projeto 06 · Elevador (degrau 6 de 9)

Um elevador que leva pessoas entre os andares e **recusa** o que não pode: ir para um andar que não existe ou levar gente demais.

**Do curso:** a comparação encadeada `0 < nota <= 5` que o curso usou no `receber_avaliacao` (aula 4). O `raise` não está no curso: ele conserta uma coisa que o curso deixou passar (veja abaixo).

**Tempo:** uns 50 minutos. **Arquivo:** só o `main.py`. **Para rodar:** de dentro desta pasta, `py main.py`.

## O que você já sabe e vai usar

- Degrau 5: classe, `__init__`, `self`, métodos, `__str__`, valor padrão.
- Degraus 1 a 4: `while`, `match/case`, `input`, `int()`, `main()` e o `try/except` que segura o erro do `int('abc')` (degrau 4).

## A novidade: `raise` (e o `try/except` do outro lado)

### O que é

No celular do degrau 5, quando a bateria ia ficar negativa, você **corrigia** (voltava para 0). Às vezes não dá para corrigir: o pedido está errado, e o certo é **recusar**.

- **`raise`** quer dizer "levantar" um erro. O método **para na hora** e avisa a quem chamou que deu errado. As linhas de baixo não rodam.
- É o mesmo erro vermelho de quando você faz `int('abc')`. A diferença é que agora quem decide o erro é você.
- **`try/except`** você já conhece do degrau 4: ele **segura** o erro. Até agora, quem levantava o erro era o Python (no `int('abc')`). Agora você levanta os seus, e o `try/except` segura do mesmo jeito.

### Como usar

Um exemplo com outro assunto, uma garrafa de água:

```python
class Garrafa:
    def __init__(self, capacidade_ml):
        self.capacidade_ml = capacidade_ml
        self.ml = capacidade_ml              # nasce cheia

    def beber(self, ml):
        if ml <= 0:
            raise ValueError('Beba uma quantidade maior que zero.')
        if ml > self.ml:
            raise ValueError(f'Só tem {self.ml} ml na garrafa.')
        self.ml -= ml                        # só chega aqui se passou pelos dois if


garrafa = Garrafa(500)
try:
    garrafa.beber(200)       # funciona: ficam 300
    garrafa.beber(400)       # raise! pula direto para o except
    print('esta linha não roda')
except ValueError as erro:
    print(f'Não deu: {erro}')    # Não deu: Só tem 300 ml na garrafa.
print(garrafa.ml)                # 300: o gole que deu erro não aconteceu
```

- `ValueError` é o tipo do erro: "o valor que você me deu está errado". Existem outros tipos (`TypeError`, `KeyError`...), e alguns aparecem nos próximos degraus.
- O texto entre parênteses é a mensagem. No `except ValueError as erro`, a variável `erro` guarda essa mensagem.

### O que o curso fez, e o que faltou

No curso, o restaurante recebia avaliações assim:

```python
    def receber_avaliacao(self, cliente, nota):
        if 0 < nota <= 5:                 # comparação encadeada
            avaliacao = Avaliacao(cliente, nota)
            self._avaliacao.append(avaliacao)
```

- **`0 < nota <= 5`** é uma **comparação encadeada**: quer dizer `0 < nota and nota <= 5`, escrito do jeito que se escreve na matemática. Serve para conferir se um número está dentro de uma faixa.
- O que faltou: com nota 8, o `if` só **pula** a avaliação, e ninguém fica sabendo. Quem chamou acha que deu certo. Com `raise`, quem chamou fica sabendo na hora:

```python
        if not 0 < nota <= 5:
            raise ValueError(f'A nota {nota} não vale. Use de 1 a 5.')
```

Por que não um `print('valor inválido')` no lugar do `raise`? Porque o `print` só mostra a frase, e o método **continua**: a garrafa ficaria com água negativa. O `raise` impede a mudança.

### Padrões (o jeito certo)

- **Valide primeiro, faça depois.** Os `if ... raise` ficam no começo do método, um para cada regra. O trabalho de verdade fica no fim. Quem lê o método vê as regras logo de cara.
- **Mensagem que ajuda.** Diga o que está errado e o que vale: `'O andar 15 não existe. Este prédio vai do 0 ao 10.'` é muito melhor que `'Erro!'`.
- **Valide também no `__init__`.** Se o objeto não pode nascer errado, nenhum outro método precisa se preocupar com isso.
- **Quem faz `raise` é a classe; quem faz `try/except` é quem usa a classe** (o `main`). A classe não sabe se está num menu, num site ou num teste: ela só avisa.
- **Nunca `except:` sozinho**, sem o tipo do erro. Ele segura qualquer erro, até um erro de digitação seu no código, e esconde o problema.

### Como ler o erro vermelho (traceback)

Quando ninguém segura o erro, o programa para e mostra um traceback. Leia **de baixo para cima**:

```
Traceback (most recent call last):
  File "C:\...\main.py", line 48, in <module>
    main()
  File "C:\...\main.py", line 42, in main
    elevador.ir_para(15)
  File "C:\...\main.py", line 13, in ir_para
    raise ValueError(
ValueError: O andar 15 não existe. Este prédio vai do 0 ao 10.
```

- A **última linha** diz o tipo do erro e a mensagem.
- As de cima mostram o caminho: o `main` chamou o `ir_para` na linha 42, e o `raise` está na linha 13. (Os números do seu arquivo vão ser outros.)

## Boa prática nova: valide primeiro, faça depois

É a primeira dos padrões aí de cima, e vale para todos os próximos degraus: num método com regras, primeiro todos os `if ... raise`, depois o trabalho. Programadores chamam esses `if` do começo de **cláusulas de guarda**.

## Passo a passo

### Passo 1 · a classe, do jeito do degrau 5

`Elevador(total_andares, capacidade)`. O prédio vai do andar 0 (o térreo) até o `total_andares`. O elevador nasce no térreo e vazio: `andar_atual = 0` e `pessoas = 0`.

`__str__`: `Andar 0 | 0/8 pessoas`.

**Confira:** `print(Elevador(10, 8))` mostra `Andar 0 | 0/8 pessoas`.

### Passo 2 · `ir_para`, ainda sem regra

`ir_para(self, andar)` muda o `andar_atual`. Teste `ir_para(15)` num prédio de 10 andares.

**Confira:** funciona, e o elevador vai para o andar 15, que não existe. É esse o defeito que o passo 3 conserta.

### Passo 3 · o primeiro `raise`

No começo do `ir_para`: se o andar **não** estiver entre 0 e `total_andares`, faça `raise ValueError(...)` com a mensagem do traceback lá de cima. Use a comparação encadeada do curso.

Esqueleto para completar:

```python
    def ir_para(self, andar):
        if not ___ <= andar <= self.___:
            raise ValueError(f'O andar {andar} não existe. Este prédio vai do 0 ao {___}.')
        self.andar_atual = ___
```

**Confira:** `ir_para(15)` mostra o erro vermelho e o programa para. É isso mesmo! Leia o traceback de baixo para cima e ache a linha do seu `raise`.

### Passo 4 · segurar com `try/except`

No `main`, coloque o `ir_para(15)` dentro de um `try` e, no `except ValueError as erro:`, mostre a mensagem.

**Confira:** aparece a mensagem, sem vermelho, e o programa segue para a linha de baixo. Mostre o elevador: ele continua no andar onde estava.

### Passo 5 · a segunda regra do `ir_para`

Ir para o andar em que o elevador já está não faz sentido: `raise ValueError('O elevador já está no andar 3.')`, com o andar certo na mensagem.

**Confira:** o primeiro `ir_para(3)` funciona; o segundo mostra a mensagem.

### Passo 6 · `entrar` e `sair`

- `entrar(self, quantidade)`: recusa quantidade menor ou igual a 0, e recusa se passar da capacidade (`'Não cabe: tem 5 pessoas e cabem 8.'`).
- `sair(self, quantidade)`: recusa quantidade menor ou igual a 0, e recusa se for mais gente do que tem dentro.

Valide primeiro, faça depois.

**Confira**, num `Elevador(10, 8)` novo:
- `entrar(5)` → `Andar 0 | 5/8 pessoas`;
- `entrar(4)` → mensagem de que não cabe, e continua com 5;
- `sair(6)` → mensagem, e continua com 5;
- `sair(2)` → `Andar 0 | 3/8 pessoas`.

### Passo 7 · o elevador não nasce errado

No `__init__`: `total_andares` menor que 1 e `capacidade` menor que 1 dão `raise`.

**Confira:** `Elevador(0, 8)` e `Elevador(10, -1)` dão erro.

### Passo 8 · o menu

No `main`, um `while True` com `match/case`:

```
1 - ir para um andar
2 - entrar pessoas
3 - sair pessoas
0 - desligar
```

Os `int(input(...))` e as chamadas ao elevador ficam dentro de **um só** `try/except ValueError`. Ele segura os dois tipos de problema: o `raise` do elevador e o `int('abc')`, porque o próprio Python também faz `raise ValueError` quando não consegue converter.

**Confira:** digite `abc`, um andar que não existe, mais gente do que cabe e a opção 9. O programa não fecha em nenhum dos quatro.

## Pronto quando

- [ ] Sei explicar o que o `raise` faz e por que ele é melhor que um `print` dentro do método.
- [ ] Sei dizer o que acontece com as linhas que vêm depois do `raise`.
- [ ] Sei achar, num traceback, o tipo do erro, a mensagem e a linha onde ele nasceu.
- [ ] Sei explicar por que o `raise` fica na classe e o `try/except` fica no `main`.
- [ ] Sei ler `0 < nota <= 5` em voz alta e dizer o que faltou no `receber_avaliacao` do curso.

## Subindo um degrau (opcional)

- Atributo `andares_percorridos`: ir do 0 ao 3 e depois ao 1 soma 3 + 2 = 5. Dica: `abs(-2)` dá `2`.
- No `__str__`, mostrar `Térreo` em vez de `Andar 0`.
