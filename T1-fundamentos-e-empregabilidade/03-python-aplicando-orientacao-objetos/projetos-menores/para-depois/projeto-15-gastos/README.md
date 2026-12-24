# Projeto 15 · Controle de gastos (degrau 15 de 15)

Registra os gastos do dia a dia, mostra o resumo do mês por categoria e **guarda tudo num arquivo**, para nada sumir quando o programa fecha.

**Tempo:** umas 2 horas. **Para rodar:** de dentro desta pasta, `py main.py`; os testes, `py -m pytest`.

**Arquivos** (já criados, vazios): `main.py`, `test_gastos.py`, `modelos/__init__.py`, `modelos/categoria.py`, `modelos/gasto.py` e `modelos/controle.py`. O `gastos.json` o próprio programa cria.

## O que você já sabe e vai usar

- Degraus 6 a 14: tudo de orientação a objetos, `@dataclass`, `StrEnum`, arquivos com `with` e `pathlib`, testes com `assert`.
- Degrau 5: contar e somar com dicionário.

## A novidade: salvar e carregar com JSON, e datas

### O que é

- Até agora, tudo o que o programa guardava sumia quando ele fechava. **Persistência** é guardar o estado num arquivo e carregar de volta na próxima vez.
- **JSON** é um formato de texto para listas, dicionários, textos, números e `True`/`False`. Quase toda linguagem e quase toda API da internet falam JSON.
- `json.dump(dados, arquivo)` grava; `json.load(arquivo)` lê de volta.
- O JSON **não sabe guardar objetos nem datas**. Por isso, o objeto ganha dois métodos: `para_dict()` (objeto → dicionário) e `de_dict()` (dicionário → objeto, um `@classmethod` como o `de_linha` do degrau 14).
- **`datetime.date`** é uma data. Para guardar, ela vira texto no formato ISO (`'2026-12-15'`: ano-mês-dia); para usar, volta a ser data.

### Como usar: JSON

Salve num arquivo de rascunho e rode com `py`:

```python
import json
from pathlib import Path

caminho = Path(__file__).parent / 'preferencias.json'
preferencias = {'tema': 'escuro', 'volume': 70, 'atalhos': ['ctrl+s', 'ctrl+z']}

with open(caminho, 'w', encoding='utf-8') as arquivo:       # 'w' = escrever (apaga o que tinha)
    json.dump(preferencias, arquivo, ensure_ascii=False, indent=2)

with open(caminho, encoding='utf-8') as arquivo:
    lidas = json.load(arquivo)

print(lidas == preferencias)    # True: voltou igual
```

- `ensure_ascii=False` grava `ç` e `ã` como estão (sem ele, viram `ç`).
- `indent=2` deixa o arquivo arrumado, uma informação por linha:

```json
{
  "tema": "escuro",
  "volume": 70,
  "atalhos": [
    "ctrl+s",
    "ctrl+z"
  ]
}
```

### Como usar: datas

```python
from datetime import date, datetime

hoje = date.today()                     # por exemplo, 2026-12-15
print(hoje.day, hoje.month, hoje.year)  # 15 12 2026
print(f'{hoje:%d/%m/%Y}')               # 15/12/2026: o formato vai depois dos dois-pontos
texto = hoje.isoformat()                # '2026-12-15': para guardar no JSON
de_volta = date.fromisoformat(texto)    # e de volta para data
natal = datetime.strptime('25/12/2026', '%d/%m/%Y').date()   # o que a pessoa digitou
print(natal - hoje)                     # 10 days, 0:00:00 (se hoje for 15/12/2026)
print(natal > hoje)                     # True: datas se comparam
```

- `%d` é o dia, `%m` o mês e `%Y` o ano com 4 dígitos.
- Uma data que não existe (`'31/02/2026'`) faz o `strptime` dar `ValueError`.

### Padrões (o jeito certo)

- **`para_dict` e `de_dict` andam juntos** e são testados juntos: o objeto vai para o dicionário e volta igual.
- **Quem salva e carrega é a classe que guarda os dados** (`ControleDeGastos`), e não o `main`. O `main` nem sabe que existe JSON.
- **O arquivo pode não existir ainda** (é a primeira vez que o programa roda): o `FileNotFoundError` vira "começar vazio", e não erro.
- **No arquivo, datas sempre no formato ISO** (`2026-12-15`), que qualquer sistema entende. O `dd/mm/aaaa` é só para a tela.

### Erros comuns

- **`TypeError: Object of type date is not JSON serializable`:** tentou gravar uma data direto. Use o `isoformat()` no `para_dict`.
- **`json.decoder.JSONDecodeError`:** o arquivo foi editado à mão e ficou com uma vírgula a mais ou uma aspa faltando.
- **`io.UnsupportedOperation: not writable`:** faltou o `'w'` no `open` que grava.
- **`0.1 + 0.2` dá `0.30000000000000004`.** Com dinheiro em `float`, a soma quase nunca bate exata: mostre com `:.2f` e, nos testes, compare com `pytest.approx` (veja abaixo).

## Boa prática nova: testes com o pytest

O pytest é a ferramenta de testes mais usada em Python. Ele faz o que o seu `testes.py` fazia, com menos trabalho:
- você não chama os testes: ele acha sozinho todo arquivo `test_*.py` e toda função `test_...`;
- quando um `assert` falha, ele mostra os dois valores que estavam sendo comparados;
- ele tem ajudas prontas, como o `pytest.raises` e uma pasta temporária para testar arquivos.

```
py -m pip install pytest
py -m pytest
```

```python
from pathlib import Path

import pytest


def test_soma() -> None:
    assert 2 + 2 == 4


def test_int_de_letra_da_erro() -> None:
    with pytest.raises(ValueError):              # passa se der ValueError aqui dentro
        int('abc')


def test_dinheiro() -> None:
    assert 0.1 + 0.2 == pytest.approx(0.3)       # "quase igual", para float


def test_arquivo(tmp_path: Path) -> None:        # tmp_path: uma pasta temporária que o pytest cria
    caminho = tmp_path / 'teste.txt'
    caminho.write_text('oi', encoding='utf-8')
    assert caminho.read_text(encoding='utf-8') == 'oi'
```

- `py -m pytest` roda todos; `py -m pytest -v` mostra o nome de cada teste.
- Na saída, cada `.` é um teste que passou, e cada `F`, um que falhou.
- O `tmp_path` é o jeito certo de testar arquivos: o teste nunca mexe no seu `gastos.json` de verdade.
- Os `testes.py` dos degraus 11 a 14 viram isso com pouca mudança: o arquivo passa a se chamar `test_....py`, as funções passam a se chamar `test_...`, e as chamadas e o `print` do fim do arquivo somem.

## As categorias

`Categoria(StrEnum)`: `ALIMENTACAO = 'Alimentação'`, `TRANSPORTE = 'Transporte'`, `MORADIA = 'Moradia'`, `LAZER = 'Lazer'` e `OUTROS = 'Outros'`.

## Passo a passo

### Passo 1 · o `Gasto`

`modelos/categoria.py` com a `Categoria`. Em `modelos/gasto.py`, um `@dataclass` com `descricao`, `valor`, `categoria` e `data` (por padrão, hoje: `field(default_factory=date.today)`).

- `__post_init__`: descrição vazia e valor menor ou igual a 0 dão `raise`.
- `__str__`: `15/12 · Mercado · Alimentação · R$ 87.40`.

**Confira:** `Gasto('Mercado', 87.4, Categoria.ALIMENTACAO, date(2026, 12, 15))` mostra exatamente isso.

### Passo 2 · ida e volta

- `para_dict()` devolve `{'descricao': 'Mercado', 'valor': 87.4, 'categoria': 'Alimentação', 'data': '2026-12-15'}`: a categoria pelo `.value` e a data pelo `isoformat()`.
- `@classmethod de_dict(cls, dados) -> Self` faz o caminho de volta.

Esqueleto do `de_dict`, para completar:

```python
    @classmethod
    def de_dict(cls, dados: dict) -> Self:
        """Recria o gasto a partir do dicionário que veio do JSON."""
        return cls(
            descricao=dados['descricao'],
            valor=dados[___],
            categoria=Categoria(dados[___]),
            data=date.___(dados['data']),
        )
```

**Confira:** no `test_gastos.py`, o primeiro teste: `Gasto.de_dict(gasto.para_dict()) == gasto`. Rode `py -m pytest`: `1 passed`.

### Passo 3 · o `ControleDeGastos`

`modelos/controle.py`: `ControleDeGastos(caminho, gastos=None)`. O `gastos=None` é o jeito certo de receber uma lista opcional numa classe comum (a armadilha do degrau 10): no `__init__`, `self._gastos = gastos if gastos is not None else []`. A dica de tipo é `list[Gasto] | None`: "uma lista de gastos, ou `None`".

- `registrar(gasto)`;
- `__len__`, `__iter__` e `__bool__` (degrau 11);
- `total_do_mes(ano, mes)`;
- `por_categoria(ano, mes)`: um dicionário com o total de cada categoria no mês. É o padrão de contar do degrau 5, somando o valor em vez de 1.

**Confira**, no `test_gastos.py`: com Aluguel (1200.00, Moradia, 05/12/2026), Mercado (87.40, Alimentação, 15/12/2026) e Ônibus (4.40, Transporte, 15/12/2026), o `total_do_mes(2026, 12)` é `pytest.approx(1291.80)`, e o `por_categoria(2026, 12)[Categoria.MORADIA]` é `1200.0`.

### Passo 4 · salvar

`salvar()`: grava a lista de `para_dict()` no arquivo JSON, com `ensure_ascii=False` e `indent=2`.

**Confira:** registre 2 gastos, salve e abra o arquivo no VS Code: uma lista com 2 dicionários, com os acentos certos.

### Passo 5 · carregar

`@classmethod carregar(cls, caminho) -> Self`: lê o JSON e recria cada gasto com o `de_dict`. Se o arquivo não existir, devolve um controle vazio.

Teste com o `tmp_path`, para completar:

```python
def test_salvar_e_carregar(tmp_path: Path) -> None:
    caminho = tmp_path / 'gastos.json'
    controle = ControleDeGastos(caminho)
    controle.registrar(Gasto('Mercado', 87.4, Categoria.ALIMENTACAO, date(2026, 12, 15)))
    controle.salvar()
    de_novo = ControleDeGastos.carregar(___)
    assert len(de_novo) == ___
```

E outro teste para o arquivo que não existe: `ControleDeGastos.carregar(tmp_path / 'nao_existe.json')` tem 0 gastos.

**Confira:** `py -m pytest -v` mostra todos os testes como `PASSED`.

### Passo 6 · o menu

`main.py`, com o arquivo em `Path(__file__).parent / 'gastos.json'`:

```
1 - registrar gasto
2 - ver os gastos de um mês
3 - resumo de um mês por categoria
0 - sair
```

- Registrar: descrição; valor (aceitando vírgula); categoria escolhida por número, com `enumerate(Categoria, start=1)`; e data em `dd/mm/aaaa`, ou vazia para hoje. Salve logo depois de registrar.
- Ver os gastos e o resumo: pergunte o mês como `12/2026` (vazio é o mês atual).
- No resumo, cada categoria com o total, o percentual e uma barra (`█` a cada 5%), como na votação do degrau 5.

**Confira:**
- registre os 3 gastos do passo 3 e peça o resumo de `12/2026`: Moradia R$ 1200.00 (92.9%), Alimentação R$ 87.40 (6.8%) e Transporte R$ 4.40 (0.3%);
- feche o programa e abra de novo: os gastos continuam lá;
- digite a data `31/02/2026`: aparece a mensagem, e a pergunta volta;
- apague o `gastos.json` e rode: começa vazio, sem erro.

## Pronto quando

- [ ] Sei explicar por que a data vira texto antes de ir para o JSON.
- [ ] Sei explicar o que o `para_dict` e o `de_dict` fazem, e por que o teste de ida e volta prova os dois.
- [ ] Sei explicar por que o teste usa o `tmp_path`, e não o `gastos.json` de verdade.
- [ ] Sei dizer o que o pytest faz que o meu `testes.py` não fazia.

## Subindo um degrau (opcional)

- Dinheiro sem erro de arredondamento: `from decimal import Decimal`. `Decimal('0.1') + Decimal('0.2')` dá exatamente `Decimal('0.3')`. É o que os sistemas de banco usam. (No JSON, guarde o valor como texto.)
- `__add__` no `ControleDeGastos`: `controle_ana + controle_beto` devolve um controle **novo**, com os gastos dos dois, para ver o gasto da casa. Decida que arquivo ele recebe, para nunca gravar por cima do arquivo de um dos dois.
- Exportar o resumo do mês para um CSV, como no degrau 14.

## Depois deste degrau

Você terminou a escada. O próximo é o super projeto do curso, que junta os 15 degraus num tema novo. Veja o README da pasta `projetos-menores`.
