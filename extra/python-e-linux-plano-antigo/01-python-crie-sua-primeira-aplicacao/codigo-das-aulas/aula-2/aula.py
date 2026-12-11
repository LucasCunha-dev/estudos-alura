numero =  int(input('digite um numero; \n'))

if numero % 2 == 0:
    print(f'o seu numero {numero} é par')
else:
    print(f'o seu numero {numero} é impar')
    
nome = input('qual é o nome?')
senha = int(input("qual é a senha"))

if senha == 1:
    print('senha correta')
else:
    print('senha incorreta')

idade = int(input('qual e a sua idade'))

if idade < 18:
    print('vc é d menor')
elif 18 <= idade <= 50:
    print('vc é adulto')
else:
    print('vc é idoso')

x = int(input("cordenada x"))
y = int(input("cordenada y"))

if x > 0 and y > 0:
    print('primeiro quadrante')
elif x < 0 and y > 0:
    print('segundo quadrante')
elif x < 0 and y < 0:
    print('terceiro quadrante')
elif x > 0 and y < 0:
    print('quarto quadrante')
else:
    print("o ponto está localizado no eixo ou origem")
    