class Restaurante:
    restaurantes = []
    def __init__(self, nome, categoria):
        self._nome = nome
        self._categoria = categoria
        self._ativo = False
        Restaurante.restaurantes.append(self)
        
    def __str__(self):
        return f'{self._nome} | {self._categoria}'
    
    @classmethod
    def listar_restaurantes(cls):
        for restaurante in cls.restaurantes:
            print(f'{restaurante._nome} | {restaurante._categoria} | {restaurante._ativo}')
    
    def alternar_estado(self):
        self._ativo = not self._ativo
    
    @classmethod
    def total_restaurantes(cls):
        return len(cls.restaurantes)
        
        

            
restaurante_praca = Restaurante('mac', 'fast food')
restaurante_cantina = Restaurante('burg', 'gurme')

Restaurante.listar_restaurantes()
Restaurante.total_restaurantes()