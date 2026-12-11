# Roteiro: projeto final do curso 1 de Python · Pet shop Patas & Cia

(Este é o roteiro. Ele não vai para o GitHub. Quando você terminar, eu troco este texto pelo README na sua voz e aí fazemos o commit.)

**Tempo:** de 3 a 4 horas (uns 4 blocos de 50 min). É grande de propósito.

**Regra:** tema novo e código do zero. Crie tudo nesta pasta (`projeto-final-do-curso`), num arquivo só: `app.py`. Não abra o código das aulas enquanto faz: o objetivo é escrever de cabeça. Se travar, olhe as colinhas lá embaixo ou me pergunte.

**O que você vai treinar (tudo o que o curso mostrou):**
- **aula 1, strings:** `print`, variáveis, f-string, texto de várias linhas com `"""`, `\n`, `.strip()`, `.lower()`, `.title()`, `.upper()`, `len()`, `'*' * 30`, `.ljust()`;
- **aula 2, módulos e funções:** `import os`, `os.system('cls')` para limpar a tela, `def`, parâmetros, `return`, `if`/`elif`/`else`, `and`/`or`/`not`;
- **aula 3, listas, laços e exceções:** lista, `append`, `for`, `range`, `while`, `break`, `continue`, `try`/`except ValueError`, `match`/`case`;
- **aula 4, dicionários:** dicionário com chave e valor, lista de dicionários, `in`, mudar um valor, `.items()`, contar coisas com um dicionário (como a contagem de palavras da aula 4);
- **aula 5, juntar tudo:** menu principal, `voltar_ao_menu_principal`, `opcao_invalida`, `main()` e `if __name__ == '__main__':`;
- **as 2 coisas que você pediu:** **operador ternário** e **docstrings** em todas as funções.

## O problema

O pet shop **Patas & Cia** cuida de cães e gatos: dá banho, tosa, consulta e vacina, e tem um hotelzinho para o pet passar o dia. Ele quer um programa no terminal para:
- cadastrar os pets e os tutores (os donos);
- ver todos os pets numa tabela alinhada;
- marcar quem entrou e quem saiu do hotelzinho;
- registrar os serviços feitos em cada pet e ver a conta dele;
- ver um relatório do dia: quantos pets de cada espécie, o serviço mais feito e quanto o pet shop faturou.

## Bloco 1 · o esqueleto do app (uns 50 min)

### Passo 1 · os dados no começo do arquivo

Logo depois do `import os`, crie duas variáveis:

- `pets`: uma **lista de dicionários**. Cada pet é um dicionário com as chaves `nome`, `especie`, `tutor`, `idade` (int), `hospedado` (bool) e `servicos` (uma lista, que começa vazia). Já deixe **3 pets** cadastrados aqui, de espécies diferentes, um deles com `hospedado` igual a `True`.
- `precos`: um **dicionário** com o serviço na chave e o preço no valor: `banho` 50, `tosa` 40, `consulta` 120, `vacina` 90, `hotelzinho` 70.

### Passo 2 · as funções da tela

Toda função leva uma **docstring** (veja a colinha). Crie:

- `limpar_tela()`: limpa o terminal com `os.system`. Use um **ternário** para escolher `'cls'` no Windows e `'clear'` no Linux (a fase T1 termina no Linux).
- `exibir_nome_do_programa()`: mostra o nome do pet shop com um texto de várias linhas (`"""`). Pode fazer uma letra grande em ASCII ou uma moldura com `*`.
- `exibir_subtitulo(texto)`: limpa a tela e mostra o texto entre duas linhas de `*` **do mesmo tamanho do texto** (use `len` e `'*' * ...`).
- `exibir_opcoes()`: mostra o menu.
- `voltar_ao_menu_principal()`: espera um Enter (`input`) e chama a `main()` de novo.
- `opcao_invalida()`: avisa "Opção inválida!" e volta ao menu.
- `finalizar_app()`: mostra o subtítulo "Até logo! 🐾" (ou o que quiser).

O menu:

```
1. Cadastrar pet
2. Listar pets
3. Entrada e saída do hotelzinho
4. Registrar serviço
5. Ver a conta de um pet
6. Tabela de preços
7. Relatório do dia
8. Sair
```

### Passo 3 · escolher a opção

`escolher_opcao()`: lê a opção com `int(input(...))` dentro de um `try`. Use `match`/`case` para chamar a função certa (`case 8:` chama `finalizar_app()`, `case _:` chama `opcao_invalida()`). Se a pessoa digitar letra, o `except ValueError` chama `opcao_invalida()`.

Por enquanto, as opções 1 a 7 podem só chamar `exibir_subtitulo('Em construção')` e `voltar_ao_menu_principal()`.

### Passo 4 · o `main`

`main()`: limpa a tela, mostra o nome, as opções e chama `escolher_opcao()`. No fim do arquivo:

```python
if __name__ == '__main__':
    main()
```

**Confira:** rode `python app.py`. Digite `9`, depois `abc`, depois `8`. Nenhum dos três pode quebrar o programa.

## Bloco 2 · cadastrar e listar (uns 50 min)

### Passo 5 · funções que perguntam até a resposta ser boa

Crie duas funções de ajuda, com `while True`:

- `pedir_texto(pergunta)`: lê com `input`, tira os espaços das pontas com `.strip()` e só devolve (`return`) se o texto não estiver vazio. Se estiver, avisa e pergunta de novo.
- `pedir_numero(pergunta)`: usa `try`/`except ValueError` e só devolve um `int` **maior que zero**. Letra ou número negativo: avisa e pergunta de novo.

### Passo 6 · cadastrar pet

`cadastrar_pet()`:
1. Pede nome, tutor e idade com as funções do passo 5. Guarde o nome e o tutor com `.title()` (`thor` vira `Thor`).
2. Pede a espécie: só aceita `cachorro` ou `gato`. Use `.lower()` para aceitar `GATO` e `Gato` também, e guarde com `.title()`.
3. **Nome repetido não entra:** percorra a lista com `for` e, se já existir um pet com o mesmo nome, avise e não cadastre.
4. Monte o dicionário do pet (`hospedado` começa `False`, `servicos` começa `[]`), faça o `append` na lista e mostre "Thor foi cadastrado com sucesso!".

### Passo 7 · listar pets numa tabela

`listar_pets()`: mostra um cabeçalho e uma linha por pet, tudo alinhado com `.ljust()`:

```
Nome            Espécie     Tutor           Idade   Hotelzinho
Thor            Cachorro    Ana             3       sim
Mia             Gato        Bruno           1       não
```

- A coluna Hotelzinho usa um **ternário**: `'sim' if ... else 'não'`.
- A idade escreve `1 ano`/`3 anos` usando outro ternário.
- Se a lista estiver vazia, mostre "Nenhum pet cadastrado" (use `if not pets:`).

**Confira:** cadastre um pet com nome em branco, idade `abc`, idade `-2` e espécie `peixe`. Tudo tem que ser recusado sem quebrar. Depois cadastre `Thor` de novo: tem que dar "nome repetido".

## Bloco 3 · hotelzinho e serviços (uns 50 min)

### Passo 8 · buscar um pet

`buscar_pet(nome)`: percorre a lista e devolve (`return`) o dicionário do pet cujo nome é igual ao procurado, **sem ligar para maiúsculas** (compare os dois com `.lower()`). Se não achar, devolve `None`.

Use essa função nos passos 9, 10 e 11. Se ela devolver `None`, mostre "Pet não encontrado" e volte ao menu.

### Passo 9 · entrada e saída do hotelzinho

`alternar_hotelzinho()`: pede o nome, busca o pet e troca o valor com `not` (`True` vira `False` e o contrário). A mensagem usa um **ternário**: "Thor entrou no hotelzinho" ou "Thor saiu do hotelzinho".

Quando o pet **entra**, o serviço `hotelzinho` vai para a lista `servicos` dele (ele paga a diária).

### Passo 10 · registrar serviço

`registrar_servico()`:
1. Pede o nome e busca o pet.
2. Mostra os serviços com o preço, percorrendo `precos.items()`.
3. Pede o serviço e confere com `in` se ele existe no dicionário `precos`. Se não, "Serviço não existe".
4. **Regra:** `tosa` só para cachorro. Gato pedindo tosa: "Não fazemos tosa em gatos".
5. Faz o `append` do serviço na lista `servicos` do pet.

### Passo 11 · a conta do pet

`ver_conta()`: mostra cada serviço do pet com o preço (pegue o preço em `precos[servico]`), a quantidade de serviços (`len`) e o total, somando num `for`.

- **Desconto:** pet com 3 serviços ou mais ganha 10% de desconto. Calcule com um **ternário** e mostre o total com e sem desconto.
- Mostre o dinheiro com 2 casas: `f'R$ {total:.2f}'`.
- Se o pet não tiver serviço, mostre "Nenhum serviço ainda".

## Bloco 4 · tabela de preços e relatório (uns 50 min)

### Passo 12 · tabela de preços

`exibir_precos()`: percorre `precos.items()` e mostra o serviço com `.title()` e `.ljust(15)`, e o preço com 2 casas.

### Passo 13 · relatório do dia

`exibir_relatorio()` mostra quatro coisas. Faça cada uma numa função pequena, com docstring, que devolve o valor com `return`:

1. **Pets por espécie:** monte um dicionário vazio e conte, igual à contagem de palavras da aula 4 (`if especie in contagem:` soma 1, senão começa com 1). Mostre com `.items()`.
2. **Serviço mais feito:** conte todos os serviços de todos os pets num outro dicionário (um `for` dentro de outro `for`). Depois ache o maior com um `for` e duas variáveis (`mais_feito` e `maior_quantidade`), sem usar `max`.
3. **Faturamento:** a soma das contas de todos os pets (sem o desconto, para simplificar).
4. **Quantos pets estão no hotelzinho agora.**

### Passo 14 · revisão final

- Toda função tem docstring? Teste com `help(cadastrar_pet)`, digitando `python` no terminal e depois `from app import *`. Como o `main()` está dentro do `if __name__`, o menu **não** abre no import. É para isso que ele serve.
- Tem pelo menos **4 ternários** no código?
- Os nomes estão em `snake_case`?

### Confira (faça nesta ordem e compare)

1. Opção 2: aparecem os 3 pets iniciais, alinhados.
2. Cadastre `luna`, gata, tutor `carla`, 2 anos: na lista ela aparece como `Luna` e `Carla`.
3. Opção 4: registre `tosa` na Luna. Tem que dar "Não fazemos tosa em gatos".
4. Registre `banho`, `consulta` e `vacina` na Luna. Opção 5: 3 serviços, R$ 260,00 sem desconto e R$ 234,00 com desconto.
5. Opção 3 na Luna: "Luna entrou no hotelzinho". Na opção 2, a coluna Hotelzinho dela está "sim", e a conta tem mais R$ 70,00.
6. Opção 3 na Luna de novo: "Luna saiu do hotelzinho".
7. Busque `Rex` (que não existe): "Pet não encontrado", sem quebrar.
8. Opção 7: o número de gatos subiu 1, e o serviço mais feito e o faturamento batem com o que você registrou.
9. Digite `abc` no menu e depois `8`: o programa termina com a mensagem de saída.

## Para ir além (se sobrar tempo)

- Opção 9: **remover pet** (ache a posição com `for i in range(len(pets))` e use `del pets[i]`, ou use `pets.remove(pet)`).
- Mostrar a idade do pet em "anos de humano" (cachorro × 7, gato × 6), com um ternário para escolher o número.
- Listar só os pets de um tutor.
- Trocar o `voltar_ao_menu_principal()` que chama `main()` de novo por um `while True` dentro do `main` com `break` no "Sair". Pense: por que isso é melhor? (Dica: cada `main()` chamado de novo fica "empilhado" na memória.)

## Colinha: limpar a tela com `os`

```python
import os

os.system('cls')     # Windows
os.system('clear')   # Linux e Mac
```

O `os.system` manda o texto para o terminal como se você tivesse digitado. O `os.name` diz em que sistema você está: `'nt'` no Windows e `'posix'` no Linux e no Mac. Junte isso com um ternário no passo 2.

## Colinha: operador ternário

É um `if`/`else` numa linha só, que **devolve um valor**:

```python
# jeito longo
if idade >= 18:
    situacao = 'adulto'
else:
    situacao = 'menor'

# ternário: valor_se_verdade if condição else valor_se_falso
situacao = 'adulto' if idade >= 18 else 'menor'

print(f'Status: {"ativo" if ativo else "inativo"}')   # dentro da f-string também
```

Use quando são **só dois caminhos** e cada um é um valor. Com `elif` ou com várias linhas de código, use o `if` normal.

## Colinha: docstring

É um texto entre `"""` logo na **primeira linha** dentro da função. Ele explica o que a função faz, e o Python guarda esse texto: `help(funcao)` mostra ele, e o VS Code mostra quando você passa o mouse no nome da função.

```python
def calcular_desconto(total, quantidade):
    """Devolve o total com 10% de desconto se forem 3 serviços ou mais.

    total: a soma dos preços dos serviços.
    quantidade: quantos serviços o pet fez.
    """
    return total * 0.9 if quantidade >= 3 else total
```

Diferença para o comentário `#`: o comentário é só para quem lê o código; a docstring vira parte da função.

## Colinha: `ljust`

```python
print('Thor'.ljust(10) + '|')   # 'Thor      |'  (completa com espaços até 10)
print(f'{"Thor".ljust(10)}{"Ana".ljust(8)}')
```

## Quando terminar

Me avise. Eu leio o código, a gente corrige o que precisar, eu escrevo o README na sua voz, ponho "Pet shop" no `temas-usados.md` e faço o commit.
