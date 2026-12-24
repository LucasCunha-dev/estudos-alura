class ContaBancaria():
    
    def __init__(self, titular ='', saldo = 0.0):
        self._titular = titular
        self._saldo = saldo
        self._ativo = False
    
    def __str__(self):
    
        return f'{self._titular} | {self._saldo}'

    @property
    def ativo(self):
        return self._ativo
    
    @property
    def saldo(self):
        return self._saldo
    
    @property
    def titular(self):
        return self._titular

    def ativar_conta(self):
        self._ativo = True
    
   
    
    

conta1 = ContaBancaria("leandro", 2500)
conta2 = ContaBancaria("alexsandra", 1000)

print(conta1)
print(conta2)
    