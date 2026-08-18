package carrinho;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import produto.Produto;
import produto.ProdutoNaoEncontradoException;

public class CarrinhoTest {

    Carrinho carrinho;
    Produto maca;
    Produto banana;
    Produto laranja;
    Produto uva;

    @BeforeEach
    public void inicializa() {
        carrinho = new Carrinho();
        
        maca = new Produto("Maçã", 3.50);
        banana = new Produto("Banana", 2.00);
        laranja = new Produto("Laranja", 4.00);
        uva = new Produto("Uva", 6.50);
    }

    @Test
    public void testCarrinhoIniciaVazio() {
        Assertions.assertAll("carrinhoVazio",
            () -> assertEquals(0, carrinho.getQtdeItems()),
            () -> assertTrue(0.0 == carrinho.getValorTotal())
        );
    }

    @Test
    public void testAdicionarFrutasEVerificarQuantidadeEValor() {
        carrinho.addItem(maca);
        carrinho.addItem(banana);
        carrinho.addItem(laranja);

        assertEquals(3, carrinho.getQtdeItems());
        assertThat(carrinho.getValorTotal(), equalTo(9.50));
    }

    @Test
    public void testRemoverUmaFrutaDoCarrinho() throws ProdutoNaoEncontradoException {
        carrinho.addItem(maca);
        carrinho.addItem(banana);
        carrinho.addItem(laranja);

        carrinho.removeItem(banana);

        Assertions.assertAll("apósRemoverBanana",
            () -> assertEquals(2, carrinho.getQtdeItems()),
            () -> assertEquals(7.50, carrinho.getValorTotal(), 0.001)
        );
    }

    @Test
    public void testRemoverFrutaQueNaoEstaNoCarrinho() {
        carrinho.addItem(maca);
        carrinho.addItem(banana);


        Assertions.assertThrows(ProdutoNaoEncontradoException.class, () -> {
            carrinho.removeItem(uva);
        });
    }

    @Test
    public void testEsvaziarCarrinhoComFrutas() {
        carrinho.addItem(maca);
        carrinho.addItem(banana);
        carrinho.addItem(laranja);

        carrinho.esvazia();

        assertThat(carrinho.getQtdeItems(), equalTo(0));
        assertThat(carrinho.getValorTotal(), equalTo(0.0));
    }

    @Test
    public void testAdicionarFrutaDepoisDeEsvaziar() {
        carrinho.addItem(maca);
        carrinho.addItem(banana);

        carrinho.esvazia();

        carrinho.addItem(uva);

        assertEquals(1, carrinho.getQtdeItems());
        assertThat(carrinho.getValorTotal(), equalTo(6.50));
    }
}