idade = int(input("Idade: "))
estudante = input("É estudante? (s/n): ").strip().lower() == 's'
com_adulto = input("Está acompanhado de um adulto? (s/n): ").strip().lower() == 's'
dia = input("Dia da semana: ").strip().lower()
altura = float(input("Altura em metros (ex: 1,45): ").strip().replace(',', '.'))


if idade <= 5:
    preco = 0.0
    motivo = "grátis até 5 anos"
elif idade <= 12 or idade >= 60:
    preco = 40.0
    motivo = "meia por idade"
elif estudante:
    preco = 40.0
    motivo = "meia estudante"
else:
    preco = 80.0
    motivo = "inteira"


if dia in ('terça', 'terca') and preco > 0:
    preco *= 0.8
    motivo += ", com desconto de terça"


montanha_russa = 'pode' if idade >= 10 and altura >= 1.40 else 'não pode'
roda_gigante = 'pode' if idade > 12 or com_adulto else 'não pode'


preco_formatado = f"{preco:.2f}".replace('.', ',')

print("\n--- Resumo ---")
print(f"Ingresso: R$ {preco_formatado} ({motivo})")
print(f"Montanha-russa: {montanha_russa}")
print(f"Roda-gigante: {roda_gigante}")
