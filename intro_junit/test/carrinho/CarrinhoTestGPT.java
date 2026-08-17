package carrinho;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import produto.Produto;
import produto.ProdutoNaoEncontradoException;

class CarrinhoTestGPT {

    private Carrinho carrinho;

    @BeforeEach
    void setUp() {
        carrinho = new Carrinho();
    }

    // =========================
    // Testes de criação
    // =========================

    @Test
    void deveCriarCarrinhoVazio() {
        assertEquals(0, carrinho.getQtdeItems());
    }

    @Test
    void valorTotalDeCarrinhoVazioDeveSerZero() {
        assertEquals(0.0, carrinho.getValorTotal(), 0.001);
    }

    // =========================
    // Testes de adicionar item
    // =========================

    @Test
    void deveAdicionarUmItemAoCarrinho() {
        Produto produto = new Produto("Produto 1", 10.0);

        carrinho.addItem(produto);

        assertEquals(1, carrinho.getQtdeItems());
    }

    @Test
    void deveAdicionarDoisItensAoCarrinho() {
        Produto produto1 = new Produto("Produto 1", 10.0);
        Produto produto2 = new Produto("Produto 2", 20.0);

        carrinho.addItem(produto1);
        carrinho.addItem(produto2);

        assertEquals(2, carrinho.getQtdeItems());
    }

    // =========================
    // Testes de valor total
    // =========================

    @Test
    void deveCalcularValorTotalDeUmItem() {
        Produto produto = new Produto("Produto 1", 10.0);

        carrinho.addItem(produto);

        assertEquals(10.0, carrinho.getValorTotal(), 0.001);
    }

    @Test
    void deveCalcularValorTotalDeDoisItens() {
        Produto produto1 = new Produto("Produto 1", 10.0);
        Produto produto2 = new Produto("Produto 2", 20.0);

        carrinho.addItem(produto1);
        carrinho.addItem(produto2);

        assertEquals(30.0, carrinho.getValorTotal(), 0.001);
    }

    @Test
    void deveCalcularValorTotalDeVariosItens() {
        carrinho.addItem(new Produto("Produto 1", 10.0));
        carrinho.addItem(new Produto("Produto 2", 20.0));
        carrinho.addItem(new Produto("Produto 3", 30.0));

        assertEquals(60.0, carrinho.getValorTotal(), 0.001);
    }

    // =========================
    // Testes de remoção
    // =========================

    @Test
    void deveRemoverItemDoCarrinho() throws ProdutoNaoEncontradoException {
        Produto produto = new Produto("Produto 1", 10.0);

        carrinho.addItem(produto);
        carrinho.removeItem(produto);

        assertEquals(0, carrinho.getQtdeItems());
    }

    @Test
    void deveAtualizarValorTotalDepoisDeRemoverItem()
            throws ProdutoNaoEncontradoException {

        Produto produto1 = new Produto("Produto 1", 10.0);
        Produto produto2 = new Produto("Produto 2", 20.0);

        carrinho.addItem(produto1);
        carrinho.addItem(produto2);

        carrinho.removeItem(produto1);

        assertEquals(20.0, carrinho.getValorTotal(), 0.001);
    }

    @Test
    void deveLancarExcecaoAoRemoverItemQueNaoExiste() {
        Produto produto = new Produto("Produto 1", 10.0);

        assertThrows(
            ProdutoNaoEncontradoException.class,
            () -> carrinho.removeItem(produto)
        );
    }

    @Test
    void deveLancarExcecaoAoRemoverItemDeCarrinhoVazio() {
        Produto produto = new Produto("Produto 1", 10.0);

        assertThrows(
            ProdutoNaoEncontradoException.class,
            () -> carrinho.removeItem(produto)
        );
    }

    // =========================
    // Testes de quantidade
    // =========================

    @Test
    void quantidadeDeItensDeveAumentarAoAdicionar() {
        Produto produto1 = new Produto("Produto 1", 10.0);
        Produto produto2 = new Produto("Produto 2", 20.0);

        carrinho.addItem(produto1);
        assertEquals(1, carrinho.getQtdeItems());

        carrinho.addItem(produto2);
        assertEquals(2, carrinho.getQtdeItems());
    }

    @Test
    void quantidadeDeItensDeveDiminuirAoRemover()
            throws ProdutoNaoEncontradoException {

        Produto produto1 = new Produto("Produto 1", 10.0);
        Produto produto2 = new Produto("Produto 2", 20.0);

        carrinho.addItem(produto1);
        carrinho.addItem(produto2);

        carrinho.removeItem(produto1);

        assertEquals(1, carrinho.getQtdeItems());
    }

    // =========================
    // Testes de esvaziar
    // =========================

    @Test
    void deveEsvaziarCarrinho() {
        carrinho.addItem(new Produto("Produto 1", 10.0));
        carrinho.addItem(new Produto("Produto 2", 20.0));

        carrinho.esvazia();

        assertEquals(0, carrinho.getQtdeItems());
    }

    @Test
    void valorTotalDeveSerZeroDepoisDeEsvaziar() {
        carrinho.addItem(new Produto("Produto 1", 10.0));
        carrinho.addItem(new Produto("Produto 2", 20.0));

        carrinho.esvazia();

        assertEquals(0.0, carrinho.getValorTotal(), 0.001);
    }

    @Test
    void devePermitirAdicionarItemDepoisDeEsvaziar() {
        Produto produto1 = new Produto("Produto 1", 10.0);
        Produto produto2 = new Produto("Produto 2", 20.0);

        carrinho.addItem(produto1);
        carrinho.esvazia();
        carrinho.addItem(produto2);

        assertEquals(1, carrinho.getQtdeItems());
        assertEquals(20.0, carrinho.getValorTotal(), 0.001);
    }
}