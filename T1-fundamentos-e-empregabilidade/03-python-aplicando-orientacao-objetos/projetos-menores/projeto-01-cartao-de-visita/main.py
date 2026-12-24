from datetime import date

nome = input("Me diga seu nome: ").strip().title()
cidade = input("Me diga o nome da sua cidade: ").strip().title()
profisao = input("Me diga o nome da sua profissão: ").strip().capitalize()
email = input("Me diga o seu email: ").strip().lower()
ano_de_nascimento = int(input("Qual é o seu ano de nascimento? "))
idade = date.today().year - ano_de_nascimento


local_e_idade = f"{cidade} · {idade} anos"


largura = max(len(nome), len(profisao), len(local_e_idade), len(email))


print('*' * (largura + 4))


print(f'* {nome.ljust(largura)} *')
print(f'* {profisao.ljust(largura)} *')
print(f'* {local_e_idade.ljust(largura)} *')
print(f'* {email.ljust(largura)} *')


print('*' * (largura + 4))