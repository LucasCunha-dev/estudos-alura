# Projeto 04 · Conversor de unidades (degrau 4 de 9)

Converte temperatura, distância e peso, com cada conversão numa função.

**Tempo:** uns 60 minutos. **Arquivo:** só o `main.py`. **Para rodar:** de dentro desta pasta, `py main.py`.

## O que você já sabe e vai usar

- Degraus 1 a 3: variáveis, textos, `input`, `if/elif/else`, listas, `for`, `while`, `break`, `continue`.

## A novidade: funções (`def`, parâmetros, `return`) e `try/except`

### O que é

- **Função** é um pedaço de código com nome, que você escreve uma vez e usa quantas vezes quiser.
- **Parâmetro** é a variável que a função recebe, entre os parênteses: em `def dobro(numero):`, o `numero`.
- **Argumento** é o valor que você manda quando chama: em `dobro(21)`, o `21`. Dentro da função, `numero` vale `21`.
- **`return`** devolve um resultado para quem chamou, e a função acaba ali. Função sem `return` devolve `None` (nada).
- **Escopo:** uma variável criada **dentro** de uma função só existe lá dentro. Para um valor **entrar** na função, use parâmetro; para **sair**, use `return`.
- **`try/except`** segura um erro: se o código do `try` der erro, em vez de o programa fechar, roda o bloco do `except`.

### Como usar

```python
def area_do_retangulo(base, altura):
    """Devolve a área de um retângulo."""
    area = base * altura
    return area                        # devolve para quem chamou


resultado = area_do_retangulo(3, 4)    # base vale 3 e altura vale 4
print(resultado)                       # 12
print(area_do_retangulo(10, 2) + 1)    # 21: o resultado pode entrar numa conta
# print(area)                          # NameError: o 'area' só existia dentro da função
```

Valor padrão: o parâmetro que tem `=` pode ficar de fora na chamada.

```python
def saudar(nome, saudacao='Olá'):
    return f'{saudacao}, {nome}!'


print(saudar('Ana'))                   # Olá, Ana!
print(saudar('Beto', 'Bom dia'))       # Bom dia, Beto!
```

Uma função que pergunta até a resposta ser boa:

```python
def pedir_inteiro(pergunta):
    """Mostra a pergunta e só devolve quando a pessoa digitar um número inteiro."""
    while True:
        texto = input(pergunta)        # pergunta: o que MOSTRAR. texto: o que a pessoa DIGITOU
        try:
            return int(texto)          # deu certo: devolve, e a função acaba (o while junto)
        except ValueError:
            print('Digite só números inteiros.')   # deu errado: avisa, e o while pergunta de novo


idade = pedir_inteiro('Sua idade: ')
```

Leia essa última com calma:
- `pergunta` é o **texto da pergunta**, que vem de quem chamou (`'Sua idade: '`). Ele **não** é a resposta.
- A **resposta** é o que o `input` devolve: a variável `texto`.
- Se `int(texto)` der certo, o `return` devolve o número e encerra a função, e com ela o `while`.
- Se der `ValueError`, o `except` mostra o aviso, e o `while True` pergunta de novo.

### Padrões (o jeito certo)

- **Uma função, uma tarefa.** `celsius_para_fahrenheit` só converte. Quem pergunta é outra função; quem mostra é outra.
- **Nome com verbo** para a função que faz alguma coisa (`pedir_numero`, `mostrar_menu`), e **nome do resultado** para a que calcula (`celsius_para_fahrenheit`, `area_do_retangulo`).
- **Função de conta devolve com `return` e não faz `print`.** Assim o resultado pode entrar numa conta, num texto ou num teste.
- **Valores passam de uma função para outra por parâmetro e por `return`**, nunca "pegando" a variável de dentro da outra.

### Erros comuns

- **`NameError: name 'area' is not defined`:** a variável foi criada dentro de uma função e você tentou usar fora. Devolva com `return` e guarde: `area = area_do_retangulo(3, 4)`.
- **Chamar a função sem guardar o resultado:** `area_do_retangulo(3, 4)` sozinho numa linha calcula e joga fora.
- **`print` no lugar do `return`:** o número aparece na tela, mas quem chamou recebe `None`, e `None + 1` dá `TypeError`.
- **Esquecer os parênteses:** `print(area_do_retangulo)` mostra `<function area_do_retangulo at 0x...>` e não chama a função.

## Boa prática nova: uma função, uma tarefa

É o primeiro padrão aí de cima. Se você precisa da palavra "e" para dizer o que a função faz ("pergunta o número **e** converte **e** mostra"), ela está fazendo coisas demais: quebre em várias.

## As fórmulas

- Celsius para Fahrenheit: `F = C × 9 / 5 + 32`
- Fahrenheit para Celsius: `C = (F − 32) × 5 / 9`
- Quilômetros para milhas: `milhas = km × 0,621371`
- Quilos para libras: `libras = kg × 2,20462`

## Passo a passo

### Passo 1 · a primeira conversão

Esqueleto para completar:

```python
def celsius_para_fahrenheit(celsius):
    return ___ * 9 / 5 + ___
```

Teste com `print(celsius_para_fahrenheit(100))`.

**Confira:** dá `212.0`. E `celsius_para_fahrenheit(0)` dá `32.0`.

### Passo 2 · as outras três

`fahrenheit_para_celsius`, `km_para_milhas` e `kg_para_libras`, do mesmo jeito: cada uma recebe um número e devolve outro.

**Confira:** `fahrenheit_para_celsius(212)` dá `100.0`, `km_para_milhas(10)` dá `6.21371` e `kg_para_libras(70)` dá `154.3234`.

### Passo 3 · formatar o resultado

`formatar(valor, unidade, casas=2)` devolve um texto como `97.70 °F`. O `casas=2` é valor padrão: quem não informa ganha 2 casas. Dica: `f'{valor:.{casas}f} {unidade}'` (o `{casas}` dentro do formato vira o número de casas).

**Confira:** `formatar(97.7, '°F')` devolve `'97.70 °F'`, e `formatar(6.21371, 'mi', 1)` devolve `'6.2 mi'`.

### Passo 4 · `pedir_numero`

Escreva o `pedir_numero(pergunta)`, como o `pedir_inteiro` do exemplo, mas aceitando número quebrado (`float`) e vírgula (`36,5`).

Esqueleto para completar:

```python
def pedir_numero(pergunta):
    while True:
        texto = input(___)
        texto = texto.replace(___, ___)
        try:
            return ___(texto)
        except ___:
            print('Digite só números, por exemplo 36,5.')
```

**Confira:** digite `abc` (aparece o aviso e a pergunta volta) e depois `36,5`: a função devolve `36.5`.

### Passo 5 · o menu

Uma função `mostrar_menu()` que só mostra as opções:

```
1 - Celsius para Fahrenheit
2 - Fahrenheit para Celsius
3 - Quilômetros para milhas
4 - Quilos para libras
0 - Sair
```

Tudo isso dentro de uma função `main()`, com um `while True`: mostre o menu e peça a opção. Em cada opção, chame o `pedir_numero`, a conversão e o `formatar`, e mostre o resultado. Para escolher a opção, use o `match/case` do pet shop do curso 1:

```python
    while True:
        mostrar_menu()
        opcao = input('Opção: ').strip()
        match opcao:
            case '1':
                ...             # pedir_numero, a conversão, o formatar e o print
            case '0':
                break           # sai do while
            case _:             # o _ pega qualquer outra coisa
                print('Opção inválida.')
```

No fim do arquivo, também como no curso 1:

```python
if __name__ == '__main__':
    main()
```

**Confira:** 36,5 °C → `97.70 °F`; 212 °F → `100.00 °C`; 10 km → `6.21 mi`; 70 kg → `154.32 lb`.

### Passo 6 · teste o escopo

No fim do programa, tente `print(texto)`: a variável de dentro do `pedir_numero`.

**Confira:** dá `NameError`. Explique com as suas palavras por quê, e depois apague a linha.

## Pronto quando

- [ ] Sei a diferença entre parâmetro e argumento.
- [ ] Sei explicar, no `pedir_numero`, a diferença entre o `pergunta` e o `texto`.
- [ ] Sei explicar por que uma variável criada dentro da função não existe fora, e como tirar um valor de lá.
- [ ] Sei explicar por que a função de conta usa `return`, e não `print`.

## Subindo um degrau (opcional)

- Conversão de moeda: `reais_para_dolares(reais, cotacao)`, com dois parâmetros. A cotação a pessoa informa.
- Um `pedir_opcao(pergunta, opcoes)` que só aceita uma resposta que esteja na lista `opcoes` (ex.: `['0', '1', '2', '3', '4']`).
