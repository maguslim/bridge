package bridge;

public class PagamentoOnline extends Pagamento {
    public PagamentoOnline(MeioPagamento meioPagamento) {
        super(meioPagamento);
    }

    @Override
    public String pagar(Float valor){
        return meioPagamento.processarPagamento(valor);
    }
}
