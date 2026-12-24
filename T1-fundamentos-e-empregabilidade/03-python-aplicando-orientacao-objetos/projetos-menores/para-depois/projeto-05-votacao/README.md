# Projeto 05 · Votação do mascote (degrau 5 de 15)

A empresa vai escolher o mascote. O programa é a urna: recebe os votos, não deixa ninguém votar duas vezes e mostra o resultado.

Este degrau fecha a revisão do básico: ele usa tudo dos degraus 1 a 4.

**Tempo:** uns 75 minutos. **Arquivo:** só o `main.py`. **Para rodar:** de dentro desta pasta, `py main.py`.

## O que você já sabe e vai usar

- Degraus 1 a 4: variáveis, textos, decisões, listas, laços, funções e `try/except`.

## A novidade: dicionários e o programa completo

### O que é

- **Dicionário** guarda pares **chave → valor**. Na lista você acha um item pela posição; no dicionário, pela chave: `capitais['Bahia']` dá `'Salvador'`.
- `dicionario[chave] = valor` cria a chave, ou troca o valor se ela já existir.
- `chave in dicionario` pergunta se a chave existe.
- `for chave, valor in dicionario.items():` percorre os pares.
- `dicionario.get(chave, padrao)` devolve o valor ou, se a chave não existir, o `padrao`, sem dar erro.
- **`match/case`** escolhe entre opções fixas. Fica mais limpo que uma fila de `elif`.

### Como usar

```python
capitais = {'Bahia': 'Salvador', 'Pará': 'Belém'}
capitais['Ceará'] = 'Fortaleza'          # chave nova
print(capitais['Bahia'])                 # Salvador
print('Piauí' in capitais)               # False
print(capitais.get('Piauí', '?'))        # ?   (capitais['Piauí'] daria KeyError)
for estado, capital in capitais.items():
    print(f'{estado}: {capital}')
```

O padrão de **contar com dicionário**, quando você não sabe as chaves antes:

```python
frutas = ['maçã', 'uva', 'maçã', 'pera', 'maçã']
contagem = {}
for fruta in frutas:
    contagem[fruta] = contagem.get(fruta, 0) + 1   # se ainda não tem, começa do 0
print(contagem)                                     # {'maçã': 3, 'uva': 1, 'pera': 1}
```

Guarde esse padrão: no projeto final da trilha, é assim que você vai contar as tentativas de login por endereço IP.

E o `match/case`:

```python
opcao = '2'
match opcao:
    case '1':
        print('Votar')
    case '2':
        print('Ver a parcial')
    case '0':
        print('Sair')
    case _:                              # o _ pega qualquer outra coisa
        print('Opção inválida')
```

### Padrões (o jeito certo)

- **Dados que andam juntos ficam juntos**, numa estrutura: os candidatos num dicionário, e não em variáveis soltas (`candidato1`, `candidato2`...).
- **Dados que não mudam em MAIÚSCULAS** (`CANDIDATOS`): quem lê sabe que é para consultar, não para mudar.
- **Lista e dicionário passados para uma função podem ser mudados por ela.** A função recebe o mesmo dicionário, e não uma cópia: se ela soma um voto, o voto fica lá depois que ela acaba, sem precisar de `return`.

### Erros comuns

- `dicionario['chave_que_nao_existe']` dá `KeyError`. Pergunte antes com `in`, ou use `.get()`.
- O que vem do `input` é texto. Se as chaves são números (`10`), `'10' in CANDIDATOS` dá `False`. Transforme com `int()` antes.
- Esquecer o `case _:` no `match`: uma opção inválida não faz nada, e a pessoa fica sem resposta.

## Boa prática nova: o programa completo

Cada parte do programa numa função, e tudo começa numa função `main()`. No fim do arquivo:

```python
if __name__ == '__main__':
    main()
```

Esse `if` faz o `main()` rodar quando você roda o arquivo. Ele vai fazer diferença no degrau 10, quando um arquivo importar outro.

## As regras da votação

```python
CANDIDATOS = {10: 'Capivara Byte', 20: 'Coruja Debug', 30: 'Tatu Firewall'}
```

- A pessoa informa a matrícula. Cada matrícula vota uma vez só.
- Depois, digita o número do candidato. `0` é voto em branco. Um número que não existe é voto nulo.
- O resultado mostra os votos de cada um, o branco e o nulo, o percentual de cada um e quem venceu.

## Passo a passo

### Passo 1 · a contagem

Crie o dicionário `votos` com todos os candidatos, mais `'Branco'` e `'Nulo'`, todos com 0. Faça com um `for` em `CANDIDATOS.values()`, sem escrever os nomes de novo.

**Confira:** `print(votos)` mostra `{'Capivara Byte': 0, 'Coruja Debug': 0, 'Tatu Firewall': 0, 'Branco': 0, 'Nulo': 0}`.

### Passo 2 · um voto

Função `registrar_voto(numero, votos)`: descobre para onde vai o voto e soma 1.

Esqueleto para completar:

```python
def registrar_voto(numero, votos):
    if numero == ___:
        chave = 'Branco'
    elif numero in ___:
        chave = CANDIDATOS[___]
    else:
        chave = ___
    votos[chave] ___ 1
```

**Confira:** depois de `registrar_voto(10, votos)`, `registrar_voto(0, votos)` e `registrar_voto(99, votos)`, a Capivara, o Branco e o Nulo têm 1 voto cada.

### Passo 3 · cada pessoa vota uma vez

Uma lista `ja_votaram = []` e uma função `votar(votos, ja_votaram)`:
1. pede a matrícula;
2. se ela já está na lista, avisa `A matrícula 101 já votou.` e encerra a função com um `return` sozinho;
3. se não, pede o número do candidato, registra o voto e guarda a matrícula na lista.

Para pedir o número, escreva de novo uma função como a `pedir_inteiro` do degrau 4 (escreva, não copie: é assim que fixa).

**Confira:** a matrícula 101 vota; na segunda vez, aparece o aviso, e o voto não conta.

### Passo 4 · o resultado

Função `mostrar_resultado(votos)`:
- o total de votos: `sum(votos.values())`;
- uma linha para cada um, com o nome, os votos, o percentual (com `:.1f`) e uma barra de `█`, um quadradinho a cada 5%;
- quem venceu: percorra só os candidatos (sem o branco e o nulo), guardando o que tem mais votos até agora;
- com 0 votos, mostre `Nenhum voto ainda.` e pare (não dá para dividir por zero).

**Confira**, com estes votos (matrícula → número): 101 → 10, 102 → 20, 103 → 10, 104 → 0, 105 → 99, 101 → 30 (recusado), 106 → 30 e 107 → 10:

```
Capivara Byte    3 votos  42.9%  ████████
Coruja Debug     1 votos  14.3%  ██
Tatu Firewall    1 votos  14.3%  ██
Branco           1 votos  14.3%  ██
Nulo             1 votos  14.3%  ██
Total: 7 votos. Venceu: Capivara Byte, com 3 votos.
```

Os espaços podem ficar diferentes; os números, não.

### Passo 5 · o programa completo

`mostrar_menu()` e uma `main()` com o `while True` e o `match/case`:

```
1 - Votar
2 - Ver o resultado parcial
0 - Encerrar a votação
```

O `0` mostra o resultado final e encerra. No fim do arquivo, o `if __name__ == '__main__':`.

**Confira:** faça pelo menu a votação inteira do passo 4, do começo ao fim.

## Pronto quando

- [ ] Sei explicar a diferença entre achar um item na lista (pela posição) e no dicionário (pela chave).
- [ ] Sei explicar o padrão `contagem.get(chave, 0) + 1`.
- [ ] Sei explicar por que a `registrar_voto` muda o dicionário sem precisar de `return`.
- [ ] Consigo refazer este programa do zero, sem olhar, em menos de uma hora. É o sinal de que o básico está firme.

## Subindo um degrau (opcional)

- Empate: se dois candidatos tiverem o mesmo número de votos, mostre `Empate entre Coruja Debug e Tatu Firewall`.
- Candidatos com mais dados, numa lista de dicionários (como os pets do curso 1): `[{'numero': 10, 'nome': 'Capivara Byte', 'bicho': 'capivara'}, ...]`, e uma função que acha o candidato pelo número com `for`.
