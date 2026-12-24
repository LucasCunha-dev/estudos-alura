class Carro:
    def __init__(self, modelo = '', cor = '', ano = 0):
        self._modelo = modelo
        self._cor = cor
        self._ano = ano

class Restaurante:
    def __init__(self, nome = '', categoria ='', nota = 0):
        self._nome = nome
        self._categoria = categoria
        self._nota = nota
        self._ativo = False
    
    @property    
    def ativo(self):
        return 'verdade' if self._ativo else 'mentira'
    
    def __str__(self):
        return f'{self.nome} | {self.categoria} | {self.nota} | {self.ativo}'


        
