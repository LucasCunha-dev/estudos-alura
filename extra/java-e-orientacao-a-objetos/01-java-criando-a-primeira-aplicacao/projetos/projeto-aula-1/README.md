# Tela de boas-vindas da Carteira de Investimentos

Meu primeiro programa em Java, feito depois da aula 1. É a tela que aparece quando a minha carteira de investimentos abre no terminal.

## O que eu fiz

Quando o programa roda, aparece isto:

```
==============================
   CARTEIRA DE INVESTIMENTOS
==============================

Bem-vindo(a) à sua carteira de investimentos!
Investidor: Lucas
Saldo atual: R$ 10.000,00
Objetivo: Aumentar o patrimônio e alcançar a independência financeira.
versão: 1.0.0
```

## Por que eu fiz assim

- Comecei pela tela de abertura porque a carteira de investimentos é um projeto que eu quero ir aumentando conforme aprendo coisas novas.
- Coloquei o saldo e o objetivo porque é o que eu quero ver primeiro quando abro uma carteira. Por enquanto o saldo é um número fixo no código. Quando eu aprender a guardar dados, ele vai vir dos investimentos de verdade.
- Para o título, usei um bloco de texto com três aspas (`"""`) em vez de um `println` para cada linha. Assim, a moldura fica no código do mesmo jeito que aparece na tela.
- Coloquei a versão porque o programa vai mudar, e eu quero saber qual versão estou rodando.

## Como rodar

```
cd src
javac BoasVindas.java
java BoasVindas
```

## O que aprendi

- Todo programa Java começa pelo método `main`, dentro de uma classe com o mesmo nome do arquivo.
- O `javac` transforma o `.java` num arquivo `.class`, e é esse `.class` que o comando `java` roda.
- O `System.out.println` escreve uma linha na tela e pula para a próxima.
