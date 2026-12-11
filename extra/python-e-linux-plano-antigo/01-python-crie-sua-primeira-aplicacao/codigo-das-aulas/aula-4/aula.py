dados_pessoais = {
    "nome": "Lucas",
    "idade": 20,
    "cidade": "Rio de Janeiro"
}

dados_pessoais["nome"] = "leo"
dados_pessoais["idade"] = 30

dados_pessoais["profição"] = "engenheiro"

print(dados_pessoais)

quadrados = {
    1: 1,
    2: 4,
    3: 9,
    4: 16,
    5: 25,
}

if 1 in quadrados:
    print("tem 1")

estoque = {
    "maçã": 10,
    "banana": 25,
    "laranja": 7
}

chave = "banana"

if chave in estoque:
    print(f"A chave '{chave}' existe, valor: {estoque[chave]}")
else:
    print(f"A chave '{chave}' não existe no dicionário")

frase = "o gato viu o rato e o rato fugiu do gato"
palavras = frase.split()

frequencia = {}

for palavra in palavras:
    if palavra in frequencia:
        frequencia[palavra] += 1
    else:
        frequencia[palavra] = 1

for palavra, quantidade in frequencia.items():
    print(f"{palavra}: {quantidade}")
