from typing import ClassVar


class Livro:
    lista_livros: ClassVar[list] = []
    def __init__(self, titulo, autor, ano_de_publicacao):
        self._titulo = titulo
        self._autor = autor
        self._ano_de_publicacao = ano_de_publicacao
        self._disponivel = True
        Livro.lista_livros.append(self)
        
    def __str__(self):
        return f'{self._titulo} | {self._autor} | {self._ano_de_publicacao}'
    
    def alterar_disponibilidade(self):
        self._disponivel = not self._disponivel
        disponibilidade = 'Disponivel' if self._disponivel else 'Emprestado'
        print(disponibilidade)
        
    @staticmethod
    def verificar_disponibilidade(ano):
        for livro in Livro.lista_livros:
            if livro._ano_de_publicacao == ano and livro._disponivel:
                print(livro)
        
