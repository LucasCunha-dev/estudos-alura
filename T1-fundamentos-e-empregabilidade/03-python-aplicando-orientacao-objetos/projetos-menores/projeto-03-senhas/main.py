import string

vazadas = ['123456', 'senha123', 'qwerty', 'admin', '12345678', 'password']

while True:
    senha = input('\nDigite uma senha (ou "sair" para encerrar): ').strip()

    # Enter sem digitar nada -> pula para a próxima repetição
    if not senha:
        continue

    # 'sair' -> encerra o loop
    if senha.lower() == 'sair':
        print('Programa encerrado.')
        break

    # Contagem de caracteres
    numeros = 0
    minusculas = 0
    maiusculas = 0
    simbolos = 0

    for caractere in senha:
        if caractere.isupper():
            maiusculas += 1
        elif caractere.islower():
            minusculas += 1
        elif caractere.isnumeric():
            numeros += 1
        elif caractere in string.punctuation:
            simbolos += 1

    # Lista do que falta
    problemas = []

    if len(senha) < 8:
        problemas.append('tem menos de 8 caracteres')
    if maiusculas == 0:
        problemas.append('não tem letra maiúscula')
    if minusculas == 0:
        problemas.append('não tem letra minúscula')
    if numeros == 0:
        problemas.append('não tem número')
    if simbolos == 0:
        problemas.append('não tem símbolo')
    if senha.lower() in vazadas:
        problemas.append('está na lista das vazadas')

    # Pontuação e força
    pontos = 6 - len(problemas)

    if pontos == 6:
        forca = 'forte'
    elif pontos >= 4:
        forca = 'média'
    else:
        forca = 'fraca'

    # Exibição com senha mascarada
    mascara = '*' * len(senha)
    print(f'Senha {mascara}: {forca} ({pontos}/6 pontos)')

    if problemas:
        print('O que falta:')
        for problema in problemas:
            print(f'- {problema}')
    else:
        print('O que falta: nada!')
