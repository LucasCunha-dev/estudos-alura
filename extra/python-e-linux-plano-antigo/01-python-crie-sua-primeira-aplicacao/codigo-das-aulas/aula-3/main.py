
def pedir_numero():
    while True:
        try:
            return int(input('Escolha um numero para acrescentar à lista: '))
        except ValueError:
            print("Digite apenas números.")
            
def quer_continuar():
    while True:
        resposta = input('Quer continuar? (s/n): ').strip().lower()
        if resposta in ('s', 'n'):
            return resposta == 's'
        print('Opção inválida.')


def main():
    numeros = []
    while True:
        numeros.append(pedir_numero())
        if not quer_continuar():
            break
    print(numeros)

if __name__ == '__main__':
    main()        