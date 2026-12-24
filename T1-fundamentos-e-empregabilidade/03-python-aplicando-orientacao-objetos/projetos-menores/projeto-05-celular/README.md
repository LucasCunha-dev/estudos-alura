# Projeto 05 · Celular (degrau 5 de 9)

Um celular com bateria: usar gasta, carregar enche.

**Do curso (aulas 1 e 2):** classe com atributos, criar objetos, `vars()` e `dir()`, `__init__`, `__str__`, métodos, `alternar_estado` com `not` e uma lista de objetos com `for`.

**Tempo:** uns 55 minutos. **Arquivo:** só o `main.py`. **Para rodar:** de dentro desta pasta, `py main.py`.

## O que você já sabe e vai usar

- Degraus 1 a 4: variáveis, `print`, f-string, `if`, listas, funções com `def` e `return`, e o programa com `main()` e `if __name__ == '__main__':`.

## A novidade: classe, objeto e construtor

### O que é

- **Classe** é o molde. Ela diz que dados e que ações uma coisa tem. Todo celular tem modelo e bateria, e todo celular pode ser usado e carregado.
- **Objeto** é uma coisa feita com o molde. O seu celular e o meu são dois objetos da mesma classe, e cada um tem a sua bateria.
- **Atributo** é um dado do objeto (`modelo`, `bateria`).
- **Método** é uma função que mora dentro da classe e mexe no objeto (`usar`, `carregar`).
- **Construtor** (`__init__`) é o método que roda sozinho quando o objeto nasce. É ali que os atributos ganham o primeiro valor.
- **`self`** quer dizer "este objeto aqui". Quando você chama `meu.usar(30)`, dentro do método o `self` é o `meu`.

### O primeiro jeito do curso: atributo direto na classe

Na aula 1, o curso criou o restaurante assim, sem `__init__`:

```python
class Restaurante:
    nome = ''
    categoria = ''
    ativo = False


restaurante_praca = Restaurante()
restaurante_praca.nome = 'Praça'          # preenchido de fora, um por um
restaurante_praca.categoria = 'Gourmet'
```

Funciona, mas todo restaurante nasce vazio, e quem cria tem de lembrar de preencher cada atributo depois. Se esquecer um, o restaurante fica sem nome e ninguém avisa. Por isso a aula 2 trouxe o `__init__`: com ele o objeto já **nasce pronto**, `Restaurante('Praça', 'Gourmet')`, e esquecer um dado dá erro na hora.

### Espiando o objeto: `vars()` e `dir()`

Duas funções que o curso usou para ver o que tem dentro de um objeto:

- **`vars(objeto)`** mostra os atributos do objeto num dicionário: `{'comodo': 'sala', 'potencia': 60, 'ligada': False}`.
- **`dir(objeto)`** lista **tudo** o que o objeto tem: os atributos, os métodos e um monte de nomes com `__` que o Python cria sozinho. Os seus aparecem no fim da lista.

### Como usar

Um exemplo com outro assunto, uma lâmpada:

```python
class Lampada:
    def __init__(self, comodo, potencia=60):   # potencia=60 é o valor padrão
        self.comodo = comodo
        self.potencia = potencia
        self.ligada = False                    # toda lâmpada nasce apagada

    def ligar(self):
        self.ligada = True

    def desligar(self):
        self.ligada = False

    def __str__(self):
        estado = 'acesa' if self.ligada else 'apagada'
        return f'Lâmpada ({self.comodo}, {self.potencia} W): {estado}'


sala = Lampada('sala')          # potencia fica 60
quarto = Lampada('quarto', 40)
sala.ligar()
print(sala)     # Lâmpada (sala, 60 W): acesa
print(quarto)   # Lâmpada (quarto, 40 W): apagada
```

Repare:
- `Lampada('sala')` cria o objeto e chama o `__init__` sozinho. O `self` você não passa: o Python passa.
- `sala.ligar()` mudou só a `sala`. O `quarto` continuou apagado, porque cada objeto tem os seus atributos.
- `__str__` é um **método especial**: tem dois sublinhados de cada lado, e o Python chama ele sozinho. Você nunca escreve `sala.__str__()`: o `print(sala)` chama por você. Ele tem de **devolver** (`return`) um texto.

### Padrões (o jeito certo)

- Nome de classe com a primeira letra de cada palavra maiúscula: `Celular`, `LampadaInteligente`.
- Nome de atributo, método e variável em minúsculas, com `_` entre as palavras: `bateria`, `carregar_rapido`.
- Todo atributo nasce no `__init__`, até os que começam com um valor fixo (como o `ligada = False`). Assim, olhando o `__init__`, dá para ver tudo o que o objeto guarda.
- O método muda o objeto pelo `self`: `self.bateria = ...`. Sem o `self.`, você cria só uma variável que some quando o método acaba.

### Erros comuns

- **Esquecer o `self` no método:** `def usar(minutos):` dá `TypeError: Celular.usar() takes 1 positional argument but 2 were given`. Quer dizer: "o método recebe 1 coisa, mas chegaram 2" (o objeto e os minutos).
- **Errar o nome do `__init__`** (um sublinhado só, ou `__int__`): o Python não acha o construtor, e `Celular('Moto G')` dá `TypeError: Celular() takes no arguments`.
- **`print` no lugar do `return` dentro do `__str__`:** dá `TypeError: Celular.__str__() must return a str, not NoneType`. Quer dizer: o `__str__` devolveu `None` (nada), e ele tem de devolver um texto.

## Boa prática nova: nome de classe com maiúscula

Variáveis e funções você já escreve em minúsculas, com `_` (degrau 1). Classe é diferente: cada palavra começa com maiúscula, sem `_` (`Celular`, `LampadaInteligente`). Assim, quem lê `Celular('Moto G')` sabe na hora que ali nasce um objeto, e não que uma função comum está sendo chamada.

## Passo a passo

### Passo 1 · a classe e o primeiro objeto

No `main.py`:

```python
class Celular:
    pass


meu = Celular()
print(meu)
```

`pass` quer dizer "por enquanto, nada".

**Confira:** aparece algo como `<__main__.Celular object at 0x000001A2B3C4D5E6>`. É o objeto: o Python só ainda não sabe mostrar ele bonito (isso fica para o passo 8).

### Passo 2 · o construtor

Troque o `pass` por um `__init__` que recebe `modelo` e guarda em `self.modelo`. A bateria **não** vem de fora: todo celular nasce com `self.bateria = 100`.

Esqueleto para completar:

```python
class Celular:
    def __init__(self, ___):
        self.modelo = ___
        self.bateria = ___
```

Troque `meu = Celular()` por `meu = Celular('Moto G')` e mostre `meu.modelo` e `meu.bateria`.

**Confira:** aparecem `Moto G` e `100`.

### Passo 3 · valor padrão e dois objetos

Nem todo celular está com 100%. Faça o `__init__` receber também a `bateria`, com valor padrão 100 (como a `potencia=60` da lâmpada).

Crie dois: `c1 = Celular('Moto G')` e `c2 = Celular('iPhone', 50)`.

**Confira:** `c1.bateria` é `100` e `c2.bateria` é `50`.

### Passo 4 · espiando com `vars` e `dir`

Mostre `vars(c1)` e `dir(c1)`.

**Confira:** `vars(c1)` mostra `{'modelo': 'Moto G', 'bateria': 100}`. Na lista do `dir(c1)`, os dois últimos nomes são `'bateria'` e `'modelo'`: os seus atributos, depois de todos os que começam com `__`. Rode o `dir` de novo depois do passo 5 e veja o `usar` aparecer.

### Passo 5 · o método `usar`

`usar(self, minutos)`: cada 5 minutos de uso gastam 1% de bateria. Dica: `//` é a divisão que joga fora a parte quebrada (`100 // 5` dá `20`, `12 // 5` dá `2`).

**Confira:** depois de `c1.usar(100)`, `c1.bateria` é `80`, e `c2.bateria` continua `50`.

### Passo 6 · a bateria não fica negativa

Teste `c2.usar(600)`. A bateria vai para `-70`, o que não existe. Depois de gastar, se ficou abaixo de 0, volte para 0 (um `if`):

```python
    def usar(self, minutos):
        self.bateria -= minutos // ___
        if self.bateria < ___:
            self.bateria = ___
```

**Confira:** `c2.usar(600)` deixa `c2.bateria` em `0`.

### Passo 7 · o método `carregar`

`carregar(self, minutos)`: cada minuto na tomada enche 1%. Nunca passa de 100.

**Confira:** com a bateria em 0, `c2.carregar(30)` deixa em `30`. Depois, `c2.carregar(200)` deixa em `100`, e não em `230`.

### Passo 8 · `__str__`

Escreva o `__str__` para o `print(c1)` mostrar `Moto G | bateria 80%`.

**Confira:** `print(c1)` e `print(c2)` mostram os dois celulares bonitos.

### Passo 9 · ligar e desligar com `not` (o `alternar_estado` do curso)

Todo celular nasce desligado: `self.ligado = False` no `__init__`. Crie o método `alternar_estado(self)`, que liga quem está desligado e desliga quem está ligado. É o mesmo método que o curso fez no restaurante (`ativo`), numa linha só:

```python
    def alternar_estado(self):
        self.ligado = ___ self.ligado
```

No `__str__`, acrescente `ligado` ou `desligado` no fim. Use o ternário do degrau 2: `'ligado' if self.ligado else 'desligado'`.

**Confira:** `print(c1)` mostra `Moto G | bateria 80% | desligado`. Depois de `c1.alternar_estado()`, mostra `ligado`. Chame de novo e volta para `desligado`.

### Passo 10 · uma lista de celulares e o `main()`

No curso, os restaurantes foram guardados numa lista e mostrados com `for`. Faça o mesmo: `celulares = [c1, c2]` e um `for` que dá `print` em cada um. Repare que a lista guarda os **objetos**, e o `print` de cada um chama o `__str__`.

Depois, leve todo o código de teste para dentro de `def main():` e coloque o `if __name__ == '__main__':` no fim do arquivo.

**Confira:** `py main.py` mostra os dois celulares, um em cada linha, no formato do passo 9.

## Pronto quando

Responda em voz alta, sem olhar o código:
- [ ] O que é o `self`?
- [ ] Quando o `__init__` roda? Quem chama ele?
- [ ] Por que `c1.usar(100)` não mudou a bateria do `c2`?
- [ ] Quem chama o `__str__`?
- [ ] Por que o `__init__` é melhor que os atributos direto na classe, como na aula 1?
- [ ] O que o `vars()` mostra, e o que o `dir()` mostra a mais?
- [ ] O que faz `self.ligado = not self.ligado`?

## Subindo um degrau (opcional)

- Método `esta_descarregado()` que **devolve** `True` ou `False`.
- Método `barra()` que devolve a bateria desenhada: com 80%, `■■■■■■■■□□` (um quadrado cheio a cada 10%). Dica: `'■' * 8`.
