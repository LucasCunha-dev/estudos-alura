# Java: aplicando a Orientação a Objetos

O segundo curso da fase T1. Ele ensina orientação a objetos com Java: classes, atributos, métodos, encapsulamento, herança, polimorfismo e interfaces. [Página do curso](https://www.alura.com.br/curso-online-java-aplicando-orientacao-objetos)

## Como eu estou estudando

No fim de cada aula, faço um projeto pequeno sozinho, usando o que aprendi até ali. Cada projeto fica numa pasta própria dentro de `projetos`, com o código e um README explicando o que eu fiz e por quê. O código que escrevo acompanhando os vídeos fica em `codigo-das-aulas`.

## Aulas e projetos

| Aula | O que a aula ensina | Meu projeto |
|---|---|---|
| 1. Modelando o ScreenMatch | criar classes e objetos, atributos e métodos | [Comparador de investimentos](projetos/projeto-aula-1) |
| 2. Controlando o acesso e a escrita nos dados da aplicação | encapsulamento, getters e setters | [Investimento protegido](projetos/projeto-aula-2) |
| 3. Reaproveitando características e comportamentos | herança e sobrescrita de métodos | [CDB x LCI com herança](projetos/projeto-aula-3) |
| 4. Aplicando comportamentos em comum | interfaces e polimorfismo | [Analisador de risco com interface](projetos/projeto-aula-4) |
| 5. Consolidando conhecimentos | juntar tudo num projeto com classes | [Minha carteira de investimentos](projetos/projeto-aula-5) |
| Super projeto do curso | tudo o que o curso ensinou, com um tema novo | em breve |

## O que aprendi no curso

Os cinco projetos são o mesmo programa crescendo aos poucos: um simulador de investimentos que começou com uma classe só e terminou como uma carteira com CDB, LCI, poupança e ações.

- **Classes e objetos (projeto 1).** Uma classe é o molde, e o objeto é a coisa feita com ele. Criei o `Investimento`, com atributos e métodos que calculam o valor final com juros compostos.
- **Encapsulamento (projeto 2).** Com os atributos `private`, só os getters e setters mexem neles, e o setter pode recusar um valor inválido. Também aprendi que nem todo atributo precisa de setter: na carteira, os totais só mudam pelo `adiciona`.
- **Herança e sobrescrita (projeto 3).** O `Cdb` e a `LciLca` são filhas de `Investimento` e herdam tudo dela. Cada uma muda só o que é diferente, como o imposto, com `@Override`. Com `super`, a filha aproveita o método da mãe e acrescenta o que falta.
- **Interfaces (projeto 4).** A interface é um contrato: diz quais métodos a classe tem que ter. A `Acao` não é um `Investimento`, mas assina a `TemRisco`, e por isso o analisador de risco aceita ela junto com o CDB e a LCI.
- **Polimorfismo (projetos 4 e 5).** Um método que recebe a mãe ou a interface funciona com qualquer classe que se encaixe, até as que eu criar depois. O tipo da variável decide o que pode ser chamado, e o objeto de verdade decide qual versão roda.
- **Testar o que dá errado.** A partir do projeto 3, eu quebrei o código de propósito para ler o erro do compilador. No último, também testei os casos estranhos: uma carteira vazia dava `NaN`, e um investimento com lucro 0 deixava o melhor como `null`.
