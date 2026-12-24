# Projeto 08 · Chamados de suporte de TI (degrau 8 de 9)

Um sistema de chamados (tickets) de suporte: cada problema vira um chamado numerado, com prioridade, que depois é fechado.

**Do curso (aulas 2, 3 e 5):** a lista da classe com todos os objetos (`restaurantes = []` e `Restaurante.restaurantes.append(self)`), o `@classmethod listar_restaurantes` que mostra uma tabela com `ljust`, o `total_restaurantes` com `len`, o `.title()` e o `.upper()` para arrumar texto, e o `@staticmethod` do exercício da biblioteca.

**Tempo:** uns 75 minutos. **Arquivo:** só o `main.py`. **Para rodar:** de dentro desta pasta, `py main.py`.

## O que você já sabe e vai usar

- Degraus 5 a 7: classe, `__init__`, métodos, `__str__`, `raise`, `try/except`, `@property` e dicas de tipo.
- Degraus 1 a 4: listas, `for`, `try/except`, métodos de texto (`strip`, `lower`).

## A novidade: atributo de classe, `@classmethod` e `@staticmethod`

### O que é

Até agora, tudo pertencia a **um objeto**: a bateria deste celular, a vida deste personagem. Algumas coisas pertencem à **classe inteira**:

- **Atributo de classe** é escrito direto dentro da classe, fora do `__init__`. Existe **um só**, dividido por todos os objetos. Serve para constantes (a lista de prioridades que valem) e para contadores (o número do próximo chamado).
- **`@classmethod`** é um método da classe, e não do objeto. Ele recebe `cls` (a própria classe) no lugar do `self`. Tem dois usos:
  1. responder sobre a classe toda ("quantos chamados já foram criados?");
  2. ser um **segundo construtor**, que cria o objeto a partir de outro formato (um texto, por exemplo) e no fim chama `cls(...)`.
- **`@staticmethod`** é uma função comum que mora dentro da classe porque tem a ver com ela, mas não precisa nem do objeto nem da classe. Não recebe `self` nem `cls`.

### O jeito do curso: a classe guarda todos os objetos

O `Restaurante` do curso tinha uma lista **da classe**, e cada restaurante se colocava nela ao nascer:

```python
class Restaurante:
    restaurantes = []                          # atributo de classe: uma lista só

    def __init__(self, nome, categoria):
        self._nome = nome.title()              # 'praça' vira 'Praça'
        self._categoria = categoria.upper()    # 'gourmet' vira 'GOURMET'
        self._ativo = False
        Restaurante.restaurantes.append(self)  # "me põe na lista"

    @classmethod
    def listar_restaurantes(cls):
        print(f'{"Nome".ljust(25)} | {"Categoria".ljust(25)} | Status')
        for restaurante in cls.restaurantes:
            print(f'{restaurante._nome.ljust(25)} | {restaurante._categoria.ljust(25)} | {restaurante.ativo}')

    @classmethod
    def total_restaurantes(cls):
        return len(cls.restaurantes)
```

- **`append(self)`** dentro do `__init__`: o `self` é o objeto que está nascendo, então todo restaurante criado entra na lista sozinho.
- **`texto.ljust(25)`** devolve o texto completado com espaços até ter 25 letras. Assim as colunas ficam alinhadas, uma embaixo da outra. `'Ana'.ljust(6)` dá `'Ana   '`.
- **`.title()`** põe a primeira letra de cada palavra em maiúscula; **`.upper()`** põe tudo em maiúscula. O curso usou os dois no `__init__` para o texto ficar sempre igual, não importa como foi digitado.
- No seu código da aula 4 apareceu `restaurantes: ClassVar[list] = []`. O `ClassVar` (de `typing`) é só uma dica de tipo que diz "este é atributo de classe". Com ou sem ele, funciona igual.

### Como usar

Um exemplo com outro assunto, os visitantes da portaria de um prédio:

```python
from typing import Self


class Visitante:
    """Visitante de um prédio, com crachá numerado."""

    ANDARES = (1, 2, 3)          # atributo de classe: um só, para todos
    _proximo_cracha = 1          # contador: também da classe

    def __init__(self, nome: str, andar: int) -> None:
        nome = Visitante.limpar_nome(nome)
        if not nome:
            raise ValueError('O nome não pode ficar vazio.')
        if andar not in Visitante.ANDARES:
            raise ValueError(f'O andar {andar} não existe. Andares: {Visitante.ANDARES}.')
        self.nome = nome
        self.andar = andar
        self.cracha = Visitante._proximo_cracha   # pega o número da vez...
        Visitante._proximo_cracha += 1            # ...e já prepara o próximo

    @classmethod
    def total_de_visitantes(cls) -> int:
        """Quantos visitantes já entraram."""
        return cls._proximo_cracha - 1

    @classmethod
    def de_texto(cls, texto: str) -> Self:
        """Cria o visitante a partir de um texto como 'Ana;2' (nome;andar)."""
        nome, andar = texto.split(';')
        return cls(nome, int(andar))              # cls é a própria classe: chama o __init__

    @staticmethod
    def limpar_nome(nome: str) -> str:
        """Tira os espaços das pontas e põe as iniciais em maiúscula."""
        return nome.strip().title()


v1 = Visitante('  ana souza ', 2)
v2 = Visitante.de_texto('beto;3')
print(v1.nome, v1.cracha)                 # Ana Souza 1
print(v2.nome, v2.cracha)                 # Beto 2
print(Visitante.total_de_visitantes())    # 2
```

- `texto.split(';')` quebra o texto onde tem `;` e devolve uma lista: `'Ana;2'.split(';')` dá `['Ana', '2']`. Com duas variáveis antes do `=`, cada uma pega um pedaço.
- `-> Self` (de `typing`) é a dica de tipo para "devolve um objeto desta classe".
- Repare que o `de_texto` não repete as validações: ele chama `cls(...)`, que passa pelo `__init__`. A regra fica num lugar só.
- O contador só sobe **depois** das validações. Se subisse antes, um visitante recusado gastaria um número, e ficaria um buraco na numeração.

### Padrões (o jeito certo)

- Leia e mude o atributo de classe pelo **nome da classe** (`Visitante._proximo_cracha`) ou pelo `cls`, nunca pelo `self` (veja os erros comuns).
- `self` quando o método precisa **deste objeto**; `cls` quando precisa **da classe**; nenhum dos dois (`@staticmethod`) quando só precisa dos parâmetros.
- Segundo construtor em `@classmethod`, com nome que diz de onde vêm os dados: `de_texto`, `de_linha`, `de_dict`. É assim no próprio Python: `datetime.fromisoformat('2026-12-15')`, `dict.fromkeys(...)`.
- A lista da classe do curso tem um cuidado: tudo o que você cria entra nela, até os objetos de teste. No degrau 9 você vê o outro jeito: um objeto que guarda os outros.

### Erros comuns

- **`self._proximo_cracha += 1`:** parece certo, mas cria um atributo novo **só neste objeto**, e o da classe fica parado. Resultado: todo mundo ganha o crachá 1.
- **Esquecer o `cls` no `@classmethod`:** `def total_de_visitantes():` dá `TypeError` quando você chama.
- **Validar depois de pegar o número:** o objeto recusado gasta um número (veja o terceiro item do "Repare" acima).

## Boa prática nova: docstrings e constantes

- **Docstring** é o texto entre `"""` logo na primeira linha da classe ou do método, dizendo o que ele faz. O VS Code mostra esse texto quando você passa o mouse em cima do nome. Você já viu nos exemplos do degrau 4 e usou no pet shop do curso 1. A partir daqui, toda classe e todo método levam uma.
- **Constante** é um valor fixo com nome, em LETRAS MAIÚSCULAS, como `ANDARES` ou `PRIORIDADES`. Em vez de um `'alta'` ou um `3` soltos no meio dos `if`, o valor aparece uma vez, com nome. Se mudar, muda num lugar só.

## Passo a passo

### Passo 1 · o chamado básico

`Chamado(titulo, prioridade='normal')`. Ele nasce aberto (`aberto = True`). Título vazio dá `raise`.

`__str__`: `[alta] Impressora não liga (aberto)`.

**Confira:** `print(Chamado('Impressora não liga', 'alta'))` mostra exatamente isso.

### Passo 2 · as prioridades que valem

Constante de classe `PRIORIDADES = ('baixa', 'normal', 'alta')`. No `__init__`, prioridade fora dessa lista dá `raise ValueError("Prioridade 'urgente' não existe. Use: baixa, normal ou alta.")`, com a prioridade certa na mensagem.

**Confira:** `Chamado('Wi-Fi caiu', 'urgente')` dá a mensagem.

### Passo 3 · `@staticmethod` para limpar o texto

Quem abre o chamado escreve como quiser: `'  ALTA '`, `'Alta'`. Crie `@staticmethod normalizar(texto: str) -> str`, que tira os espaços das pontas e põe tudo em minúsculas. Use no `__init__`, antes de conferir a prioridade.

**Confira:** `Chamado('Mouse', '  ALTA ')` funciona e mostra `[alta] Mouse (aberto)`.

### Passo 4 · o número automático

Contador de classe `_proximo_numero = 1`. No `__init__`, **depois** das validações, o chamado pega o número da vez e o contador sobe.

Esqueleto para completar:

```python
class Chamado:
    PRIORIDADES = ('baixa', 'normal', 'alta')
    _proximo_numero = ___

    def __init__(self, titulo: str, prioridade: str = 'normal') -> None:
        # ... as validações dos passos 1 a 3 ...
        self._numero = Chamado.___
        Chamado.___ += 1
```

Crie a `@property numero` (só leitura) e mude o `__str__` para `#1 [alta] Impressora não liga (aberto)`.

**Confira:** três chamados seguidos ganham os números 1, 2 e 3. Um chamado recusado entre eles não gasta número.

### Passo 5 · a lista da classe e quantos foram criados

Do jeito do curso: atributo de classe `chamados = []`, e no fim do `__init__`, `Chamado.chamados.append(self)`. Depois, `@classmethod total_criados(cls) -> int`, que devolve o tamanho dessa lista (o `total_restaurantes` do curso).

```python
    @classmethod
    def total_criados(cls) -> int:
        return ___(cls.___)
```

**Confira:** depois dos três chamados do passo 4, `Chamado.total_criados()` dá `3`, e `len(Chamado.chamados)` também.

### Passo 6 · o segundo construtor

`@classmethod de_texto(cls, linha: str) -> Self`, para linhas como `'Impressora não liga;alta'`. Se a linha não tiver exatamente um `;`, dê `raise ValueError('Formato esperado: título;prioridade.')`. Dica: `linha.count(';')`.

**Confira:** `Chamado.de_texto('Trocar mouse;baixa')` cria o chamado certo, e `Chamado.de_texto('Monitor piscando')` dá a mensagem do formato.

### Passo 7 · fechar

Método `fechar()`. Fechar um chamado que já está fechado dá `raise`. Crie também a `@property aberto` (só leitura): de fora, só o `fechar()` muda o estado.

**Confira:** o `__str__` passa a mostrar `(fechado)`, e o segundo `fechar()` dá a mensagem.

### Passo 8 · a tabela (o `listar_restaurantes` do curso)

`@classmethod listar_chamados(cls) -> None`, que mostra todos os chamados da lista da classe numa tabela alinhada com `ljust`:

- coluna `Nº` com `ljust(4)` (o número é `int`: transforme com `str()` antes, como o curso fez com a média);
- `Título` com `ljust(22)`;
- `Prioridade` em maiúsculas com `.upper()`, e `ljust(10)`;
- `Situação`: `aberto` ou `fechado`, com o ternário.

Esqueleto da linha de cada chamado:

```python
        for chamado in cls.chamados:
            situacao = 'aberto' if chamado.aberto else ___
            print(f'{str(chamado.numero).ljust(___)} | {chamado._titulo.ljust(22)} | {chamado._prioridade.___().ljust(10)} | {situacao}')
```

(Esta é a única exceção à "cada parte faz a sua parte" do degrau 9: o curso fez o `listar` com `print` dentro da classe, e aqui você treina o jeito dele.)

**Confira:** as barras `|` de todas as linhas ficam exatamente uma embaixo da outra.

### Passo 9 · a caixa de entrada

Antes, apague do `main` os chamados de teste dos passos anteriores. O contador e a lista são da classe: cada chamado de teste gastaria um número e apareceria na tabela.

No `main`, estes são os e-mails que chegaram ao suporte:

```python
emails = [
    'Impressora não liga;alta',
    'Trocar mouse;baixa',
    'Wi-Fi caiu;URGENTE',
    'Senha expirou;  Normal ',
    'Monitor piscando',
]
```

Para cada e-mail, tente `Chamado.de_texto(...)`. Se der `ValueError`, mostre `Não deu para abrir 'Wi-Fi caiu;URGENTE': ...` com a mensagem e siga para o próximo. Não precisa de lista no `main`: quem deu certo já entrou sozinho na `Chamado.chamados`. Depois, feche o chamado 1 (`Chamado.chamados[0].fechar()`), chame o `Chamado.listar_chamados()` e mostre o total.

**Confira:** a saída fica assim:

```
Não deu para abrir 'Wi-Fi caiu;URGENTE': Prioridade 'urgente' não existe. Use: baixa, normal ou alta.
Não deu para abrir 'Monitor piscando': Formato esperado: título;prioridade.
Nº   | Título                 | Prioridade | Situação
1    | Impressora não liga    | ALTA       | fechado
2    | Trocar mouse           | BAIXA      | aberto
3    | Senha expirou          | NORMAL     | aberto
Chamados criados: 3
```

### Passo 10 · docstrings

Uma docstring em cada classe e em cada método.

**Confira:** passe o mouse em cima de `Chamado.de_texto` no `main` e veja a sua docstring aparecer.

## Pronto quando

- [ ] Sei explicar a diferença entre um atributo de classe e um atributo de objeto.
- [ ] Sei explicar quando o método recebe `self`, quando recebe `cls` e quando não recebe nenhum dos dois.
- [ ] Sei explicar por que o contador sobe depois das validações.
- [ ] Sei explicar o que o `cls(...)` faz dentro do `de_texto`.
- [ ] Sei explicar como o `append(self)` no `__init__` coloca todo chamado na lista da classe.
- [ ] Sei para que serve o `ljust`, e a diferença entre `.title()` e `.upper()`.

## Subindo um degrau (opcional)

- `de_texto` aceitando linha sem prioridade: `'Monitor piscando'` vira um chamado `normal`.
- Método `escalar()`, que sobe a prioridade um nível (baixa → normal → alta). Na `alta`, dá `raise`. Dica: `Chamado.PRIORIDADES.index('normal')` dá `1`.
