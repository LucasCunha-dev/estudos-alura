# Roteiro: super projeto do curso 3 · Biblioteca do bairro

(Este é o roteiro. Ele não vai para o GitHub. Quando você terminar, eu troco este texto pelo README na sua voz e aí fazemos o commit.)

**Tempo:** de 2 a 3 horas (uns 3 blocos de 50 min).

**Regra:** tema novo e código do zero. Crie tudo nesta pasta (`super-projeto-do-curso/src`). Não abra o código das aulas enquanto faz: o objetivo é escrever de cabeça. Se travar, olhe a "Colinha do HashMap" lá embaixo ou me pergunte.

**O que você vai treinar:**
- do curso 3: `List` e `ArrayList` (`add`, `get`, `size`, `contains`, `remove`, `for`), lista com objetos de classes diferentes (`instanceof` e cast), `Comparable` com `compareTo`, `Comparator` (`comparing`, `reversed`, `thenComparing`), `Collections.sort`, `Collections.max` e `forEach`;
- **novo: `HashMap`** (o curso não mostrou nos seus arquivos de aula; a colinha explica);
- dos cursos 1 e 2: classe mãe e filhas com `super` e `@Override`, `private` com getters, `throw new IllegalArgumentException` no setter, `Scanner`, `while` e `switch`.

## O problema

Uma biblioteca de bairro empresta livros e revistas. Ela quer um programa no terminal para:
- achar um item rápido pelo código (ex.: `L01`);
- emprestar e devolver, no máximo **3 itens por pessoa**;
- ver o acervo em ordens diferentes;
- saber quais itens são os mais emprestados.

## Bloco 1 · os modelos (uns 50 min)

Pacote `br.com.lucas.biblioteca.modelos`.

### Passo 1 · a classe mãe `Item`

Atributos `private`: `codigo` (String), `titulo` (String), `ano` (int) e `emprestado` (boolean, começa `false`).

- Construtor com código, título e ano, chamando os setters.
- `setTitulo`: recusa título vazio com `throw new IllegalArgumentException(...)`.
- `setAno`: recusa ano menor que 1500 ou maior que 2026.
- Getters para tudo, e `setEmprestado(boolean)`.
- `toString()`: `L01 | Dom Casmurro (1899) | disponível` (ou `emprestado`).

### Passo 2 · duas filhas

- **`Livro extends Item`**: mais `autor` (String) e `paginas` (int, recusa 0 ou menos). O `toString` usa `super.toString()` e acrescenta ` | Machado de Assis, 256 págs.`
- **`Revista extends Item`**: mais `edicao` (int). O `toString` acrescenta ` | edição 112`.

### Passo 3 · ordem natural com `Comparable`

Faça `Item implements Comparable<Item>`. O `compareTo` ordena pelo **título**, em ordem alfabética.

**Confira (num `main` de teste):** crie 3 itens numa `ArrayList<Item>`, chame `Collections.sort(lista)` e imprima com `forEach`. Eles devem sair em ordem alfabética do título. Depois tente criar um `Livro` com 0 páginas: o programa tem que parar com a sua mensagem de erro. Apague esse teste depois.

## Bloco 2 · a classe `Biblioteca` (uns 50 min)

Pacote `br.com.lucas.biblioteca.servicos`. É aqui que entram as coleções. Atributos `private`:

| Atributo | Tipo | Para que serve |
|---|---|---|
| `acervo` | `List<Item>` | todos os itens, na ordem em que entraram |
| `porCodigo` | `Map<String, Item>` | achar um item pelo código sem percorrer a lista |
| `emprestimos` | `Map<String, List<Item>>` | nome da pessoa → itens que estão com ela |
| `vezesEmprestado` | `Map<String, Integer>` | código do item → quantas vezes já saiu |

Crie todos no construtor (`new ArrayList<>()` e `new HashMap<>()`).

### Passo 4 · cadastrar e buscar

- `boolean cadastrar(Item item)`: se o código já existe (`porCodigo.containsKey`), mostra "Código repetido" e devolve `false`. Senão, põe na lista **e** no mapa e devolve `true`.
- `Item buscar(String codigo)`: devolve `porCodigo.get(codigo)`. Se não existir, o `get` devolve `null`.

### Passo 5 · emprestar

`boolean emprestar(String pessoa, String codigo)`, nesta ordem:
1. Busca o item. Se for `null`, "Item não encontrado" e `false`.
2. Se já está emprestado, "Já está emprestado" e `false`.
3. Se a pessoa ainda não tem lista no mapa `emprestimos`, cria uma `new ArrayList<>()` e põe com `put`.
4. Se a lista dela já tem 3 itens (`size()`), "Limite de 3 itens" e `false`.
5. Adiciona o item na lista dela, marca `setEmprestado(true)` e soma 1 em `vezesEmprestado` (use `getOrDefault(codigo, 0) + 1`).

### Passo 6 · devolver

`boolean devolver(String pessoa, String codigo)`:
- pega a lista da pessoa; se for `null` ou não tiver o item (`contains`), "Esse item não está com essa pessoa" e `false`;
- senão, `remove` o item da lista dela e marca `setEmprestado(false)`;
- se a lista ficou vazia (`isEmpty()`), tira a pessoa do mapa com `emprestimos.remove(pessoa)`.

### Passo 7 · as listagens

- `void listarPorTitulo()`: copia o acervo (`new ArrayList<>(acervo)`), usa `Collections.sort` e imprime. Copiar é para não bagunçar a ordem do acervo.
- `void listarPorAno()`: o mais novo primeiro; no empate de ano, ordem do título. Use `Comparator.comparingInt(Item::getAno).reversed().thenComparing(Item::getTitulo)`.
- `void listarRevistas()`: percorre o acervo e imprime só o que for `instanceof Revista`, fazendo o cast para mostrar a edição.
- `void listarEmprestimos()`: percorre `emprestimos.entrySet()` e mostra cada pessoa com os itens dela.
- `void ranking()`: mostra os itens do mais emprestado para o menos, com o número de vezes. Dica: monte uma lista com os itens que estão em `vezesEmprestado` e ordene com um `Comparator` que usa `vezesEmprestado.get(item.getCodigo())`.
- `Item maisEmprestado()`: use `Collections.max` com o mesmo `Comparator`.

## Bloco 3 · o menu (uns 50 min)

Na classe `Principal` (pacote `br.com.lucas.biblioteca`).

### Passo 8 · o acervo inicial

Cadastre pelo menos 8 itens no código: 5 livros e 3 revistas, de anos diferentes, com pelo menos dois do mesmo ano (para ver o desempate). Tente cadastrar um código repetido de propósito e veja a mensagem.

### Passo 9 · o menu com `Scanner`

```
1 - Ver acervo por título
2 - Ver acervo por ano
3 - Ver só as revistas
4 - Buscar pelo código
5 - Emprestar
6 - Devolver
7 - Quem está com o quê
8 - Ranking dos mais emprestados
0 - Sair
```

Use `while` e `switch`. Para nome e código, use `leitura.next()` (sem espaços: `Ana`, `L01`).

### Confira (faça nesta ordem e compare)

1. Empreste `L01` para `Ana`: dá certo.
2. Empreste `L01` para `Bia`: "Já está emprestado".
3. Empreste mais 3 itens para `Ana`: o quarto item dela dá "Limite de 3 itens".
4. Opção 7: `Ana` com 3 itens.
5. Devolva `L01` da `Ana` e empreste de novo para `Bia`.
6. Opção 8: `L01` aparece em primeiro, com 2 empréstimos.
7. Devolva tudo da `Ana`: na opção 7 ela some da lista.
8. Busque `X99`: "Item não encontrado", sem o programa quebrar.

## Para ir além (se sobrar tempo)

- Opção 9: buscar por autor (percorre o acervo, só os `Livro`).
- Mostrar quantos itens estão disponíveis agora.
- Trocar a regra do `compareTo` para ordenar pelo ano e ver o que muda no menu 1.

## Colinha do HashMap

O `HashMap` guarda pares **chave → valor**, como uma agenda: pela chave (o nome) você acha o valor (o telefone) direto, sem percorrer tudo como numa lista.

```java
Map<String, Integer> idades = new HashMap<>();
idades.put("Ana", 20);              // guarda (ou troca, se a chave já existe)
idades.get("Ana");                  // 20
idades.get("Zé");                   // null (não existe)
idades.containsKey("Ana");          // true
idades.getOrDefault("Zé", 0);       // 0 em vez de null
idades.remove("Ana");               // apaga o par
idades.size();                      // quantos pares

for (Map.Entry<String, Integer> par : idades.entrySet()) {
    System.out.println(par.getKey() + " tem " + par.getValue());
}
```

Duas coisas que pegam todo mundo:
- a chave não repete: um segundo `put("Ana", 30)` troca o 20 pelo 30;
- o `HashMap` **não guarda ordem**. Se precisar de ordem, copie para uma lista e ordene (é o que o passo 7 faz).

## Quando terminar

Me avise. Eu leio o código, a gente corrige o que precisar, eu escrevo o README na sua voz, ponho "Biblioteca" no `temas-usados.md` e faço o commit.
