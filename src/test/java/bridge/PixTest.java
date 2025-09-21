package bridge;


import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PixTest {

    @Test
    public void deveProcessarPagamentoPIXOnline() {
        MeioPagamento pix = new Pix();
        Pagamento pagamento = new PagamentoOnline(pix);

        String resultado = pagamento.pagar(1000.0f);
        assertEquals("Pagamento via PIX: 1000.0", resultado);
    }

    @Test
    public void deveProcessarPagamentoPIXPresencial() {
        MeioPagamento pix = new Pix();
        Pagamento pagamento = new PagamentoPresencial(pix);

        String resultado = pagamento.pagar(1000.0f);
        assertEquals("Pagamento via PIX: 1000.0", resultado);
    }
}