package bridge;

public class PagamentoPresencial extends Pagamento {

    public PagamentoPresencial(MeioPagamento meioPagamento) {
        super(meioPagamento);
    }

    @Override
    public String pagar(Float valor){
        return meioPagamento.processarPagamento(valor);

    }
}
