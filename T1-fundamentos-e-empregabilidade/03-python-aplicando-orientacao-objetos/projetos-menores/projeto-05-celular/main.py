class Celular:
    celulares = []
    def __init__(self, modelo, bateria=100):
        self.modelo = modelo.title()
        self.bateria = bateria
        self.ligado = False
        Celular.celulares.append(self)

    def alterna_estado(self):
        self.ligado = not self.ligado

    def usar(self, minutos):
        uso = minutos // 5
        self.bateria -= uso
        self.bateria = max(0, self.bateria)

    def carregar(self, minuto):
        self.bateria += minuto
        self.bateria = min(100, self.bateria)

    @classmethod
    def ver_lista(cls):
        for celular in cls.celulares:
            print(celular)

    def __str__(self):
        estado = 'Ligado' if self.ligado else 'Desligado'
        return f'modelo:{self.modelo} | bateria: {self.bateria} | Estado: {estado}'


def main():
    c1 = Celular('moto g')
    c2 = Celular('iphone', 50)

    print(c1)
    c1.usar(30)

    print(c1)

    c1.carregar(200)

    print(c1)

    # passo 10: uma lista comum, no main
    print('--- lista do main ---')
    celulares = [c1, c2]
    for celular in celulares:
        print(celular)

    # o mesmo, com a lista da classe (o jeito do degrau 8)
    print('--- lista da classe ---')
    Celular.ver_lista()


if __name__ == '__main__':
    main()
