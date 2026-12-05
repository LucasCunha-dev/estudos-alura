// INTERFACE = um CONTRATO.
// Ela diz O QUE a classe precisa saber fazer, mas não diz COMO.
// Qualquer classe que "assinar" este contrato (implements Classificavel)
// é OBRIGADA a ter o método getClassificacao().
public interface Classificavel {
    int getClassificacao(); // sem corpo: só a "assinatura" do método
}
