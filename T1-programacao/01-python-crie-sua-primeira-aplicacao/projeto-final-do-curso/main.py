pets = []


def buscar_pet(nome):
    """Procura um pet pelo nome, sem ligar para maiúsculas, e devolve o dicionário dele ou None."""
    
    for p in pets:
        if p["pet"].lower() == nome.lower():
            return p
    return None

    
def listar_pets():
    """Mostra todos os pets numa tabela alinhada, com a coluna do hotelzinho."""
    if not pets:
        print("Nenhum pet cadastrado")
        return
    print(f"{'Nome do pet'.ljust(15)}{'Espécie'.ljust(15)}{'Nome do dono'.ljust(15)}{'Hotelzinho'.ljust(15)}")
    for p in pets:
        hotel = "sim" if p["hospedado"] else "não"
        print(f"{p['pet'].ljust(15)}{p['animal'].ljust(15)}{p['dono'].ljust(15)}{hotel.ljust(15)}")


def saber_animal(pergunta):
    """Pergunta 1 (cachorro) ou 2 (gato) até a resposta ser válida e devolve a espécie."""
    while True:
        try:
            resposta = int(input(pergunta))
        except ValueError:
            print("Digite um número")
            continue
        match resposta:
            case 1:
                return "Cachorro"
            case 2:
                return "Gato"
            case _:
                print("Digite 1 ou 2")


def pedir_texto(pergunta):
    """Pergunta até a pessoa digitar algo e devolve o texto sem espaços nas pontas e com .title()."""
    while True:
        resposta = input(pergunta).strip().title()
        if resposta == "":
            print("Resposta inválida, escreva novamente")
        else:
            return resposta


def cadastrar_pet_e_dono():
    """Cadastra um pet com espécie e dono na lista pets, recusando nome repetido."""
    dados_pet = {}
    while True:
        pet = pedir_texto("Qual é o nome do pet? \n")
        if buscar_pet(pet):
            print("Esse pet já foi cadastrado")
            continue
        animal = saber_animal("Cachorro - 1 | Gato - 2 \n")
        dono = pedir_texto("Qual é o nome do dono? \n")
        dados_pet["pet"] = pet
        dados_pet["animal"] = animal
        dados_pet["dono"] = dono
        dados_pet["hospedado"] = False
        pets.append(dados_pet)
        return dados_pet


cadastrar_pet_e_dono()
cadastrar_pet_e_dono()
listar_pets()
