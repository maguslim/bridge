package bridge;

public abstract class Pagamento {

    protected MeioPagamento meioPagamento;

    public Pagamento(MeioPagamento meioPagamento) {
        this.meioPagamento = meioPagamento;
    }

    public abstract String pagar(Float valor);
}
