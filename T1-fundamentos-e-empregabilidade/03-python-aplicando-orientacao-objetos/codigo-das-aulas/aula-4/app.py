from modelos.restaurante import Restaurante
 
restaurante_praça = Restaurante('praça', 'gourmet')
restaurante_praça.receber_avaliacao('Gui', 10)
restaurante_praça.receber_avaliacao('Lais', 8)
restaurante_praça.receber_avaliacao('Emi', 5)



def main():
    Restaurante.listar_restaurantes()

if __name__ == '__main__':
    main() 