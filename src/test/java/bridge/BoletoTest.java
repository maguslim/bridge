package bridge;


import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class BoletoTest {

    @Test
    public void deveProcessarPagamentoBoletoOnline() {
        MeioPagamento boleto = new Boleto();
        Pagamento pagamento = new PagamentoOnline(boleto);

        String resultado = pagamento.pagar(1000.0f);
        assertEquals("Pagamento via boleto: 1000.0", resultado);

    }

    @Test
    public void deveProcessarPagamentoBoletoPresencial() {
        MeioPagamento boleto = new Boleto();
        Pagamento pagamento = new PagamentoPresencial(boleto);

        String resultado = pagamento.pagar(1000.0f);
        assertEquals("Pagamento via boleto: 1000.0", resultado);
    }
}