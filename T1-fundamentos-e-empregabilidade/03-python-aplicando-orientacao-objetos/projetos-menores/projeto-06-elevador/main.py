class Elevador:
    def __init__(self, total_andares, capacidade):
        if total_andares < 1:
            raise ValueError('O prédio precisa ter pelo menos 1 andar.')
        if capacidade < 1:
            raise ValueError('O elevador precisa caber pelo menos 1 pessoa.')
        self._total_andares = total_andares
        self._capacidade = capacidade
        self._andar_atual = 0
        self._pessoas_dentro = 0
    
    def ir_para(self, andar):
        if not 0 <= andar <= self._total_andares:
            raise ValueError(f'O andar {andar} não existe. Este prédio vai do 0 ao {self._total_andares}.')
        if andar == self._andar_atual:
            raise ValueError(f'Você já está nesse andar {andar}')
        self._andar_atual = andar
    
    def entrar(self, quantidade):
        if quantidade <= 0:
            raise ValueError('A quantidade precisa ser maior que zero.')
        if self._pessoas_dentro + quantidade > self._capacidade:
            raise ValueError(f'Não cabe: tem {self._pessoas_dentro} pessoas e cabem {self._capacidade}.')
        self._pessoas_dentro += quantidade
    
    def sair(self, quantidade):
        if quantidade <= 0:
            raise ValueError('A quantidade precisa ser maior que zero.')
        if quantidade > self._pessoas_dentro:
            raise ValueError(f'Não dá: só tem {self._pessoas_dentro} pessoas no elevador.')
        self._pessoas_dentro -= quantidade   
        
          
    def __str__(self):
        return f'Andar {self._andar_atual} | {self._pessoas_dentro}/{self._capacidade} pessoas'



def main():
    elevador = Elevador(10, 8)
    try:
        elevador.entrar(5)
        elevador.sair(2)
    except ValueError as erro:
        print(erro)
    print(elevador)


main()
