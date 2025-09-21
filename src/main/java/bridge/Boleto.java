package bridge;

public class Boleto implements MeioPagamento {
    @Override
    public String processarPagamento(Float valor) {
        return "Pagamento via boleto: " + valor;
    }
}
