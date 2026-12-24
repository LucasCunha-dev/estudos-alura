from typing import ClassVar

from modelos.avaliacao import Avaliacao


class Restaurante:
    restaurantes: ClassVar[list] = []
    def __init__(self, nome, categoria):
        self._nome = nome
        self._categoria = categoria
        self._ativo = False
        self._avaliacao = []
        Restaurante.restaurantes.append(self)
        
    def __str__(self):
        return f'{self._nome} | {self._categoria}'
    
    @classmethod
    def listar_restaurantes(cls):
        print(f'{'Nome do restaurante'.ljust(25)} | {'Categoria'.ljust(25)} | {'Avaliação'.ljust(25)} |{'Status'}')
        for restaurante in cls.restaurantes:
            print(f'{restaurante._nome.ljust(25)} | {restaurante._categoria.ljust(25)} | {str(restaurante.media_avaliacao).ljust(25)} |{restaurante.ativo}')
    
    def alternar_estado(self):
        self._ativo = not self._ativo
    
    @classmethod
    def total_restaurantes(cls):
        return len(cls.restaurantes)
    
    @property
    def ativo (self):
        return 'true' if self._ativo else 'false'
    
    def receber_avaliacao(self, cliente, nota):
        avaliacao = Avaliacao(cliente, nota)
        self._avaliacao.append(avaliacao)
        
    @property
    def media_avaliacao(self):
        if not self._avaliacao:
            return 0
        soma_das_notas = sum(avaliacao._nota for avaliacao in self._avaliacao)
        total_de_avaliacao = len(self._avaliacao)
        media = round(soma_das_notas / total_de_avaliacao, 1)
        return media
    
    
    
    
        
        

            
restaurante_praca = Restaurante('mac', 'fast food')
restaurante_cantina = Restaurante('burg', 'gurme')

Restaurante.listar_restaurantes()
Restaurante.total_restaurantes()