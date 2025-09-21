package bridge;

public class Pix implements MeioPagamento {
    @Override
    public String processarPagamento(Float valor) {
        return "Pagamento via PIX: " + valor;
    }

}
