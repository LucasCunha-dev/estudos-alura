# Projeto 14 · Boletim da turma (degrau 14 de 15)

Lê as notas de uma turma de um arquivo, calcula a média e a situação de cada aluno, monta o ranking e grava o resultado em outro arquivo.

**Tempo:** uns 90 minutos. **Para rodar:** de dentro desta pasta, `py main.py`; os testes, `py testes.py`.

**Arquivos:** `main.py`, `testes.py`, `modelos/__init__.py`, `modelos/aluno.py` e `modelos/turma.py` (já criados, vazios), e `dados/notas.csv` (já preenchido).

## O que você já sabe e vai usar

- Degraus 6 a 13: classes, `raise`, `@property`, `@classmethod`, composição, métodos especiais, `sorted` com `key`, `@dataclass` e testes com `assert`.
- Degrau 5: contar com dicionário (`.get(chave, 0) + 1`).

## A novidade: ler e gravar arquivos

### O que é

- Até aqui, os dados vinham do `input` ou estavam escritos no código. Na vida real, eles vêm de arquivos: planilhas, logs, exportações de sistemas.
- **`pathlib.Path`** representa o caminho de um arquivo. `Path(__file__).parent` é a pasta do arquivo `.py` que está rodando, e a `/` junta os pedaços do caminho: `Path(__file__).parent / 'dados' / 'notas.csv'`.
- **`with open(caminho, encoding='utf-8') as arquivo:`** abre o arquivo e **fecha sozinho** no fim do bloco, mesmo se der erro no meio.
- **CSV** é uma tabela em texto: uma linha por registro, valores separados por vírgula, e a primeira linha com os nomes das colunas.
- **`csv.DictReader`** lê o CSV e entrega cada linha como um **dicionário**, com os nomes do cabeçalho como chaves.

### Como usar

Salve num arquivo de rascunho e rode com `py` (no `py` interativo não existe `__file__`):

```python
import csv
from pathlib import Path

PASTA = Path(__file__).parent
caminho = PASTA / 'temperaturas.csv'

# gravar um CSV de exemplo
with open(caminho, 'w', encoding='utf-8', newline='') as arquivo:   # 'w' = escrever (apaga o que tinha)
    escritor = csv.writer(arquivo)
    escritor.writerow(['cidade', 'maxima'])
    escritor.writerow(['Recife', '31'])
    escritor.writerow(['Curitiba', 'vinte'])                          # linha com problema
    escritor.writerow(['Manaus', '34'])

# ler, sem parar na linha ruim
maximas = {}
erros = []
with open(caminho, encoding='utf-8') as arquivo:
    leitor = csv.DictReader(arquivo)
    for numero_da_linha, linha in enumerate(leitor, start=2):         # a linha 1 é o cabeçalho
        try:
            maximas[linha['cidade']] = int(linha['maxima'])
        except ValueError as erro:
            erros.append(f'Linha {numero_da_linha}: {erro}')

print(maximas)   # {'Recife': 31, 'Manaus': 34}
print(erros)     # ["Linha 3: invalid literal for int() with base 10: 'vinte'"]
```

- `newline=''` na hora de **gravar** um CSV evita uma linha em branco entre os registros no Windows.
- O `try` fica **dentro** do `for`: a linha ruim cai no `except`, vai para a lista de erros, e o `for` segue para a próxima. Se o `try` ficasse fora do `for`, a primeira linha ruim pararia a leitura inteira.

### Padrões (o jeito certo)

- **Caminho a partir do próprio arquivo** (`Path(__file__).parent`), e não `'dados/notas.csv'` solto: assim o programa funciona de qualquer pasta em que for rodado.
- **Sempre `with`, e sempre `encoding='utf-8'`.** Sem o `encoding`, os acentos podem virar `Ã©` no Windows.
- **Não pare no primeiro erro: registre e siga.** Arquivo de verdade sempre tem linha quebrada. Guarde o número da linha e o motivo, e mostre tudo no fim.
- **Ler o arquivo é trabalho de um construtor alternativo** (`Turma.de_arquivo(caminho)`), como o `de_texto` do degrau 9.

### Erros comuns

- **`FileNotFoundError: [Errno 2] No such file or directory: 'dados/notas.csv'`:** o caminho foi procurado a partir da pasta do terminal, e não da pasta do arquivo. Use o `Path(__file__).parent`.
- **`KeyError: 'nota1'` no `DictReader`:** o nome da coluna no código está diferente do cabeçalho do arquivo (maiúsculas e espaços contam).
- **Linhas em branco entre os registros do CSV gravado:** faltou o `newline=''`.
- **`ValueError: could not convert string to float: ''`:** a célula estava vazia.

## Boa prática nova: não pare no primeiro erro

É o terceiro padrão aí de cima, e é o que separa um script de brinquedo de um programa de verdade. O analisador de log da trilha vai ler arquivos com milhares de linhas, e algumas sempre vêm quebradas.

## O arquivo

O `dados/notas.csv` traz o nome do aluno e quatro notas de 0 a 10. Três linhas estão com problema de propósito: uma nota vazia, uma escrita por extenso e uma acima de 10. Abra o arquivo no VS Code e ache as três antes de começar.

## Passo a passo

### Passo 1 · o `Aluno`

`modelos/aluno.py`, um `@dataclass` com `nome: str` e `notas: list[float]`.

- `__post_init__`: nome vazio, quantidade de notas diferente de 4 ou nota fora de 0 a 10 dão `raise`.
- `@property media`: a média das notas, **sem arredondar**. Arredonde só na hora de mostrar, com `:.1f`.
- `@property situacao`: `'Aprovado'` com média 7 ou mais; `'Recuperação'` de 5 até menos de 7; `'Reprovado'` abaixo de 5. Os limites 7 e 5 são constantes da classe. Num dataclass, constante de classe leva `ClassVar` (como o `restaurantes` do curso), senão o dataclass acha que ela é um parâmetro do `__init__`:

```python
from typing import ClassVar

    MEDIA_APROVACAO: ClassVar[float] = 7.0
```

**Confira:**
- `Aluno('Ana', [8.5, 7.0, 9.0, 10.0])` tem média `8.625` (mostrada como `8.6`) e está `Aprovado`;
- `Aluno('X', [5, 5, 5, 5]).situacao` é `'Recuperação'`;
- `Aluno('Y', [11, 5, 5, 5])` dá erro.

### Passo 2 · da linha do CSV para o `Aluno`

`@classmethod de_linha(cls, linha: dict[str, str]) -> Self`: recebe o dicionário do `DictReader` (`{'nome': 'Ana', 'nota1': '8.5', ...}`), transforma as notas em `float` e chama `cls(...)`.

Se o `float()` não conseguir converter, segure o `ValueError` e levante outro, com uma mensagem sua: `Nota 'dez' não é um número.`.

**Confira:** `Aluno.de_linha({'nome': 'Ana', 'nota1': '8.5', 'nota2': '7.0', 'nota3': '9.0', 'nota4': '10.0'})` é igual (`==`) à Ana do passo 1.

### Passo 3 · ler o arquivo

`modelos/turma.py`: a `Turma` guarda a lista de alunos e a lista de erros.

Esqueleto do construtor alternativo, para completar:

```python
    @classmethod
    def de_arquivo(cls, caminho: Path) -> Self:
        """Lê o CSV de notas. Linha com problema vai para a lista de erros."""
        turma = cls()
        with open(caminho, encoding=___) as arquivo:
            leitor = csv.DictReader(arquivo)
            for numero, linha in enumerate(leitor, start=___):
                try:
                    turma._alunos.append(Aluno.de_linha(linha))
                except ___ as erro:
                    turma._erros.append(f'Linha {numero} ({linha["nome"]}): {erro}')
        return turma
```

Também: `__len__`, `__iter__` e uma `@property erros`, que devolve uma cópia da lista de erros. No `main.py`: `PASTA = Path(__file__).parent` e `Turma.de_arquivo(PASTA / 'dados' / 'notas.csv')`.

**Confira:** 9 alunos e 3 erros, nas linhas 7 (Felipe), 10 (Isabela) e 12 (Larissa).

### Passo 4 · as contas da turma

- `ranking()`: os alunos da maior média para a menor (`sorted` com `key`, como no degrau 12);
- `melhor()`: com `max`;
- `media_geral()`: a média das médias;
- `contagem_por_situacao()`: um dicionário com quantos alunos há em cada situação, com o padrão do degrau 5 (`.get(chave, 0) + 1`).

**Confira:**
- ranking: Gabriela 9.5, Carla 9.2, Ana 8.6, Eduarda 7.0, João 6.1, Bruno 5.6, Henrique 5.1, Diego 3.6 e Marcos 3.2;
- melhor: Gabriela;
- média geral: 6.5;
- contagem: `{'Aprovado': 4, 'Recuperação': 3, 'Reprovado': 2}`.

A Carla tem média 9.25 e aparece como `9.2`, e não `9.3`: quando o número fica exatamente no meio, o Python arredonda para o lado par. Não é erro seu.

### Passo 5 · gravar o resultado

`salvar_resultado(caminho)`: grava um CSV com `nome`, `media` (com 1 casa) e `situacao`, na ordem do ranking. Use `csv.DictWriter`, o `'w'` e o `newline=''`:

```python
with open(caminho, 'w', encoding='utf-8', newline='') as arquivo:
    escritor = csv.DictWriter(arquivo, fieldnames=['nome', 'media', 'situacao'])
    escritor.writeheader()
    escritor.writerow({'nome': 'Ana', 'media': '8.6', 'situacao': 'Aprovado'})
```

**Confira:** abra o `dados/resultado.csv` no VS Code: 10 linhas (o cabeçalho e os 9 alunos), sem linhas em branco no meio.

### Passo 6 · o `main` e os testes

O `main.py` carrega a turma e mostra os erros, o ranking numerado, a média geral, o melhor aluno e a contagem. Depois, grava o resultado.

No `testes.py`: as regras do `Aluno` nos limites (média 7.0 é Aprovado, 5.0 é Recuperação, 4.9 é Reprovado), o `de_linha` com nota vazia e com `'dez'`, e a turma lida do arquivo de verdade (9 alunos e 3 erros).

**Confira:**
- mude uma nota no CSV, rode de novo e veja o ranking mudar; depois, desfaça;
- rode o programa de **outra pasta** (de dentro de `projetos-menores`: `py projeto-14-boletim/main.py`). Tem de funcionar igual.

## Pronto quando

- [ ] Sei explicar por que o `try` fica dentro do `for`.
- [ ] Sei explicar o problema que o `Path(__file__).parent` resolve.
- [ ] Sei explicar o que o `with` faz por mim.
- [ ] Sei dizer o que o `DictReader` entrega a cada volta do `for`.

## Subindo um degrau (opcional)

- O nome do arquivo pela linha de comando: `py main.py outra_turma.csv`. Dica: `import sys`; o `sys.argv` é a lista do que foi digitado (`sys.argv[1]` é o arquivo). Sem nada, use o `notas.csv`. É assim que o analisador de log da trilha vai receber o arquivo de log.
- `from collections import Counter`: `Counter(aluno.situacao for aluno in turma)` faz a contagem numa linha.
