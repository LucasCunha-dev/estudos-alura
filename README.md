# Estudos na Alura · Plano Cibersegurança

Os exercícios e projetos dos cursos da Alura do meu plano de estudos em cibersegurança, na ordem em que estudo: 7 trilhas, da programação em Python ao primeiro estágio em segurança e, depois, a nuvem, a segurança de aplicações e o pentest.

## As trilhas

| Trilha | O que é | Por que nessa ordem |
|---|---|---|
| [T1 · Python e SQL](T1-python-e-sql) | Python e PostgreSQL (Git e GitHub já aprendi na faculdade) | é a ferramenta que eu uso em todas as outras |
| [T2 · Base de TI](T2-base-de-ti) | Linux, Bash, PowerShell, redes e HTTP | todo ataque e todo alerta acontecem em cima disso |
| [T3 · Fundamentos de cibersegurança](T3-fundamentos-de-ciberseguranca) | princípios, Linux seguro, criptografia e falhas web | o vocabulário de toda entrevista da área |
| [T4 · SOC (Blue Team)](T4-soc-blue-team) | monitorar e responder a ataques | a porta de entrada: no fim da parte 1, começo as candidaturas a estágio |
| [T5 · Nuvem](T5-nuvem) | AWS e IAM | o que as vagas júnior de segurança mais pedem |
| [T6 · AppSec e DevSecOps](T6-appsec-e-devsecops) | segurança de aplicações | onde ser programador vira vantagem |
| [T7 · IA e ofensivo](T7-ia-e-ofensivo) | segurança de IA e pentest | a frente mais disputada, que pede toda a base anterior |

## Como está organizado

Uma pasta por trilha (`T1-...` a `T7-...`) e, dentro dela, uma pasta por curso, numerada de 01 na ordem em que faço. Cada curso tem:

- `codigo-das-aulas`: o código que eu escrevo acompanhando os vídeos, uma pasta por aula (`aula-1`, `aula-2`...);
- `projeto-final-do-curso`: um projeto que eu faço sozinho quando termino as aulas, com um tema novo e começando do zero.

No fim de cada trilha, faço o projeto da trilha em `projeto-final-da-trilha` e um teste de autonomia: refazer do zero uma versão pequena do que a trilha ensinou, só com a documentação oficial. Os temas que já usei ficam em [temas-usados.md](temas-usados.md).

Os cursos do plano antigo ficaram em [extra](extra): Java (curso 1 concluído, cursos 2 e 3 em andamento) e a T1 antiga de Python e Linux.

## Regra de laboratório

Só ataco o que é meu ou o que foi feito para ser atacado (laboratórios, CTFs e plataformas de treino). Nunca subo chave ou senha para cá: elas ficam num arquivo `.env`, que o `.gitignore` bloqueia.

## Cursos

| Trilha | Curso | Carga | Situação |
|---|---|---|---|
| [T1 · Python e SQL](T1-python-e-sql) | [Python: crie a sua primeira aplicação](T1-python-e-sql/01-python-crie-sua-primeira-aplicacao) | 8h | em andamento |
| [T1 · Python e SQL](T1-python-e-sql) | [Python: aplicando a Orientação a Objetos](T1-python-e-sql/02-python-aplicando-orientacao-objetos) | 6h | não começado |
| [T1 · Python e SQL](T1-python-e-sql) | [Python: avance na Orientação a Objetos e consuma API](T1-python-e-sql/03-python-avance-orientacao-objetos-consuma-api) | 8h | não começado |
| [T1 · Python e SQL](T1-python-e-sql) | [PostgreSQL](T1-python-e-sql/04-postgresql) | 8h | não começado |
| [T2 · Base de TI](T2-base-de-ti) | [Linux: diretórios, permissões e processos](T2-base-de-ti/01-linux-diretorios-permissoes-processos) | 8h | não começado |
| [T2 · Base de TI](T2-base-de-ti) | [Linux: script para processamento de arquivos de logs](T2-base-de-ti/02-linux-script-processamento-logs) | 10h | não começado |
| [T2 · Base de TI](T2-base-de-ti) | [Redes](T2-base-de-ti/03-redes) | 16h | não começado |
| [T2 · Base de TI](T2-base-de-ti) | [HTTP](T2-base-de-ti/04-http) | 10h | não começado |
| [T2 · Base de TI](T2-base-de-ti) | [Pentest em aplicações web: fundamentos](T2-base-de-ti/05-pentest-aplicacoes-web-fundamentos) | 6h | não começado |
| [T2 · Base de TI](T2-base-de-ti) | [PowerShell parte 1: a linguagem de scripting moderna](T2-base-de-ti/06-powershell-parte-1) | 20h | não começado |
| [T3 · Fundamentos de cibersegurança](T3-fundamentos-de-ciberseguranca) | [Cibersegurança: princípios](T3-fundamentos-de-ciberseguranca/01-ciberseguranca-principios) | 20h | não começado |
| [T3 · Fundamentos de cibersegurança](T3-fundamentos-de-ciberseguranca) | [Linux para cibersegurança](T3-fundamentos-de-ciberseguranca/02-linux-para-ciberseguranca) | 14h | não começado |
| [T3 · Fundamentos de cibersegurança](T3-fundamentos-de-ciberseguranca) | [Criptografia](T3-fundamentos-de-ciberseguranca/03-criptografia) | 18h | não começado |
| [T3 · Fundamentos de cibersegurança](T3-fundamentos-de-ciberseguranca) | [Pentest: explorando vulnerabilidades em aplicações web](T3-fundamentos-de-ciberseguranca/04-pentest-explorando-vulnerabilidades-web) | 10h | não começado |
| [T4 · SOC (Blue Team)](T4-soc-blue-team) | [SOC: gestão e operação](T4-soc-blue-team/01-soc-gestao-e-operacao) | 14h | não começado |
| [T4 · SOC (Blue Team)](T4-soc-blue-team) | [Active Directory para SOC](T4-soc-blue-team/02-active-directory-para-soc) | 12h | não começado |
| [T4 · SOC (Blue Team)](T4-soc-blue-team) | [SIEM](T4-soc-blue-team/03-siem) | 8h | não começado |
| [T4 · SOC (Blue Team)](T4-soc-blue-team) | [EDR e resposta a incidentes](T4-soc-blue-team/04-edr-e-resposta-a-incidentes) | 12h | não começado |
| [T4 · SOC (Blue Team)](T4-soc-blue-team) | [Phishing](T4-soc-blue-team/05-phishing) | 8h | não começado |
| [T4 · SOC (Blue Team)](T4-soc-blue-team) | [SOC: resposta a incidentes, automação e playbooks](T4-soc-blue-team/06-soc-resposta-incidentes-playbooks) | 18h | não começado |
| [T4 · SOC (Blue Team)](T4-soc-blue-team) | [Threat Intelligence: MISP e Wazuh](T4-soc-blue-team/07-threat-intelligence-misp-wazuh) | 8h | não começado |
| [T4 · SOC (Blue Team)](T4-soc-blue-team) | [Sigma: engenharia de detecção](T4-soc-blue-team/08-sigma-engenharia-de-deteccao) | 12h | não começado |
| [T4 · SOC (Blue Team)](T4-soc-blue-team) | [Threat Hunting](T4-soc-blue-team/09-threat-hunting) | 6h | não começado |
| [T4 · SOC (Blue Team)](T4-soc-blue-team) | [SOAR e automação de SOC](T4-soc-blue-team/10-soar-e-automacao-de-soc) | 14h | não começado |
| [T5 · Nuvem](T5-nuvem) | [Computação em Nuvem: fundamentos e segurança](T5-nuvem/01-computacao-em-nuvem-fundamentos-e-seguranca) | 20h | não começado |
| [T5 · Nuvem](T5-nuvem) | [AWS Cloud Practitioner: Domain 1 e 2](T5-nuvem/02-aws-cloud-practitioner-domain-1-e-2) | 8h | não começado |
| [T5 · Nuvem](T5-nuvem) | [AWS Cloud Practitioner: Domain 3 e 4](T5-nuvem/03-aws-cloud-practitioner-domain-3-e-4) | 10h | não começado |
| [T5 · Nuvem](T5-nuvem) | [IAM](T5-nuvem/04-iam) | 12h | não começado |
| [T6 · AppSec e DevSecOps](T6-appsec-e-devsecops) | [AppSec: fundamentos](T6-appsec-e-devsecops/01-appsec-fundamentos) | 10h | não começado |
| [T6 · AppSec e DevSecOps](T6-appsec-e-devsecops) | [OWASP Top 10](T6-appsec-e-devsecops/02-owasp-top-10) | 14h | não começado |
| [T6 · AppSec e DevSecOps](T6-appsec-e-devsecops) | [Segurança em aplicações web](T6-appsec-e-devsecops/03-seguranca-em-aplicacoes-web) | 20h | não começado |
| [T6 · AppSec e DevSecOps](T6-appsec-e-devsecops) | [Segurança de APIs](T6-appsec-e-devsecops/04-seguranca-de-apis) | 5h | não começado |
| [T6 · AppSec e DevSecOps](T6-appsec-e-devsecops) | [Gerenciamento de segredos](T6-appsec-e-devsecops/05-gerenciamento-de-segredos) | 10h | não começado |
| [T6 · AppSec e DevSecOps](T6-appsec-e-devsecops) | [Modelagem de ameaças](T6-appsec-e-devsecops/06-modelagem-de-ameacas) | 10h | não começado |
| [T6 · AppSec e DevSecOps](T6-appsec-e-devsecops) | [SAST](T6-appsec-e-devsecops/07-sast) | 8h | não começado |
| [T6 · AppSec e DevSecOps](T6-appsec-e-devsecops) | [SCA](T6-appsec-e-devsecops/08-sca) | 6h | não começado |
| [T6 · AppSec e DevSecOps](T6-appsec-e-devsecops) | [DAST](T6-appsec-e-devsecops/09-dast) | 8h | não começado |
| [T7 · IA e ofensivo](T7-ia-e-ofensivo) | [Usos de IA para segurança](T7-ia-e-ofensivo/01-usos-de-ia-para-seguranca) | 8h | não começado |
| [T7 · IA e ofensivo](T7-ia-e-ofensivo) | [Segurança com agentes e MCPs](T7-ia-e-ofensivo/02-seguranca-com-agentes-e-mcps) | 10h | não começado |
| [T7 · IA e ofensivo](T7-ia-e-ofensivo) | [Segurança de LLMs](T7-ia-e-ofensivo/03-seguranca-de-llms) | 20h | não começado |
| [T7 · IA e ofensivo](T7-ia-e-ofensivo) | [Pentest: metodologia](T7-ia-e-ofensivo/04-pentest-metodologia) | 12h | não começado |
| [T7 · IA e ofensivo](T7-ia-e-ofensivo) | [Burp Suite](T7-ia-e-ofensivo/05-burp-suite) | 8h | não começado |

## Autor

Lucas Dos Santos Cunha
