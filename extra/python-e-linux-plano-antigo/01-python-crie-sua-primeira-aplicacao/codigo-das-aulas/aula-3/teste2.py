lista_de_numeros = []
continuar = True

while continuar:
    try:
        lista_de_numeros.append(int(input('escolha um numero para acrescentar a uma lista: ')))
        
    except ValueError:
        print("lista não aceita letras")
         
    recomecar = True
    
    while recomecar:
        try:        
            sair = int(input('vc quer continuar? 1-não 2-sim: \n'))
            match sair:
                case 1:
                    continuar = False
                    recomecar = False
                case 2:
                    continuar = True
                    recomecar = False
                    
                case _:
                    print('opção invalida\n')
        except ValueError:
            print('\nproibido letra\n')
print(lista_de_numeros)