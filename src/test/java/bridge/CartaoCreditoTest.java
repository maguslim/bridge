package bridge;


import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CartaoCreditoTest {

    @Test
    public void deveProcessarPagamentoCartaoCreditoOnline() {
        MeioPagamento cartaoCredito = new CartaoCredito();
        Pagamento pagamento = new PagamentoOnline(cartaoCredito);

        String resultado = pagamento.pagar(1000.0f);
        assertEquals("Pagamento via Cartão de Crédito: 1000.0", resultado );

    }

    @Test
    public void deveProcessarPagamentoCartaoCreditoPresencial() {
        MeioPagamento cartaoCredito = new CartaoCredito();
        Pagamento pagamento = new PagamentoPresencial(cartaoCredito);

        String resultado = pagamento.pagar(1000.0f);
        assertEquals("Pagamento via Cartão de Crédito: 1000.0", resultado );

    }
}