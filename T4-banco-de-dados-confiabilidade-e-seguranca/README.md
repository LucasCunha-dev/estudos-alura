# T4 · Banco de dados, confiabilidade e segurança

**Objetivo:** Transações, consistência, desempenho do banco e segurança desde o projeto.

## Cursos, nesta ordem

| # | Curso | Carga | Mini-projetos em |
|---|---|---|---|
| 01 | [PostgreSQL: Views, Sub-Consultas e Funções](01-postgresql-views-sub-consultas-funcoes) | 6h | SQL (PostgreSQL) |
| 02 | [PostgreSQL: Triggers, transações, erros e cursores](02-postgresql-triggers-transacoes-erros-cursores) | 8h | SQL (PostgreSQL) |
| 03 | [Administração com PostgreSQL: desempenho e otimização](03-administracao-postgresql-desempenho-otimizacao) | 12h | SQL (PostgreSQL) |
| 04 | [Segurança no desenvolvimento: Integrando Security by Design no SDLC](04-gestao-requisitos-seguranca) | 8h | Documento técnico (Markdown) |

## Projeto da etapa (sábados)

**Confiabilidade do sistema bancário**, na pasta [projeto-da-etapa](projeto-da-etapa):

- Dois saques simultâneos de R$ 80 numa conta com R$ 100: só um passa, saldo final R$ 20
- Medir as consultas antes e depois de criar índices
- Documentar as regras de autorização
- Recuperar operações interrompidas
- Registrar as decisões técnicas
