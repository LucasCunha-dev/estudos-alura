
public class ConversorMoeda implements ConversaoFinanceira {
	private double cotacao;

    public double getCotacao() {
        return cotacao;
    }
    public void setCotacao(double cotacao) {
        this.cotacao = cotacao;
    }
    
    @Override
	public double converterDolarParaReal(double valorDolar) {
		return cotacao * valorDolar;
	}
}
