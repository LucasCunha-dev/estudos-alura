numeros = [1,2,3,4,5,6,7,8,9,10]
nomes = ['Alexsandra','Leandro','Lucas','Bia']
datas = [2006,2026]

for numero in numeros:
    print(numero)
    
print()

soma_numero = 0
for numero in numeros:
    if numero % 2 == 1:
        soma_numero += numero
        print(soma_numero)

print()

for numero in range(10, 0, -1):
    print(numero)
    
def tabuada(indice):
    for numero in range(1,11):
            print(indice, 'x' , numero, '=' , numero * indice)
            
try:            
    set_numero = int(input('de qual numero vc quer ver a tabuada: '))
    tabuada(set_numero)
except ValueError:
    print('invalido')

lista_de_numeros = []
recomeçar = True
continuar = True
while continuar:
    try:
        lista_de_numeros.append(int(input('escolha um numero para acrescentar a uma lista')))
    except ValueError:
        print("lista não aceita letras") 
        continue
    while recomeçar:
        try:        
            sair = int(input('vc quer continuar? 1-não 2-sim'))
            match sair:
                case 1:
                    continuar = False
                case 2:
                    continuar = True
                case defalt:
                    continuar = False
                    print('opição invalida, escolha automatica sair')
        except ValueError:
            recomeçar = True
print(lista_de_numeros)
      



        