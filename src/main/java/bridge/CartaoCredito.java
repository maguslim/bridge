package bridge;

public class CartaoCredito implements MeioPagamento {
    @Override
    public String processarPagamento(Float valor) {
        return "Pagamento via Cartão de Crédito: " + valor;
    }
}
