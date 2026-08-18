package jokenpo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JokenpoTestGPT {

    @Test
    void deveRetornarEmpateQuandoJogadoresEscolhemPapel() {
        Jokenpo jokenpo = new Jokenpo();

        assertEquals(0, jokenpo.jogar(1, 1));
    }

    @Test
    void deveRetornarEmpateQuandoJogadoresEscolhemPedra() {
        Jokenpo jokenpo = new Jokenpo();

        assertEquals(0, jokenpo.jogar(2, 2));
    }

    @Test
    void deveRetornarEmpateQuandoJogadoresEscolhemTesoura() {
        Jokenpo jokenpo = new Jokenpo();

        assertEquals(0, jokenpo.jogar(3, 3));
    }

    @Test
    void jogador1DeveVencerComPapelContraPedra() {
        Jokenpo jokenpo = new Jokenpo();

        assertEquals(1, jokenpo.jogar(1, 2));
    }

    @Test
    void jogador1DeveVencerComPedraContraTesoura() {
        Jokenpo jokenpo = new Jokenpo();

        assertEquals(1, jokenpo.jogar(2, 3));
    }

    @Test
    void jogador1DeveVencerComTesouraContraPapel() {
        Jokenpo jokenpo = new Jokenpo();

        assertEquals(1, jokenpo.jogar(3, 1));
    }

    @Test
    void jogador2DeveVencerComPapelContraPedra() {
        Jokenpo jokenpo = new Jokenpo();

        assertEquals(2, jokenpo.jogar(2, 1));
    }

    @Test
    void jogador2DeveVencerComPedraContraTesoura() {
        Jokenpo jokenpo = new Jokenpo();

        assertEquals(2, jokenpo.jogar(3, 2));
    }

    @Test
    void jogador2DeveVencerComTesouraContraPapel() {
        Jokenpo jokenpo = new Jokenpo();

        assertEquals(2, jokenpo.jogar(1, 3));
    }

    @Test
    void deveRetornarMenosUmQuandoJogador1EscolheZero() {
        Jokenpo jokenpo = new Jokenpo();

        assertEquals(-1, jokenpo.jogar(0, 1));
    }

    @Test
    void deveRetornarMenosUmQuandoJogador2EscolheZero() {
        Jokenpo jokenpo = new Jokenpo();

        assertEquals(-1, jokenpo.jogar(1, 0));
    }

    @Test
    void deveRetornarMenosUmQuandoJogador1EscolheValorMaiorQueTres() {
        Jokenpo jokenpo = new Jokenpo();

        assertEquals(-1, jokenpo.jogar(4, 1));
    }

    @Test
    void deveRetornarMenosUmQuandoJogador2EscolheValorMaiorQueTres() {
        Jokenpo jokenpo = new Jokenpo();

        assertEquals(-1, jokenpo.jogar(1, 4));
    }

    @Test
    void deveRetornarMenosUmQuandoJogador1EscolheValorNegativo() {
        Jokenpo jokenpo = new Jokenpo();

        assertEquals(-1, jokenpo.jogar(-1, 2));
    }

    @Test
    void deveRetornarMenosUmQuandoJogador2EscolheValorNegativo() {
        Jokenpo jokenpo = new Jokenpo();

        assertEquals(-1, jokenpo.jogar(2, -1));
    }

    @Test
    void deveRetornarMenosUmQuandoAmbosEscolhemValoresInvalidos() {
        Jokenpo jokenpo = new Jokenpo();

        assertEquals(-1, jokenpo.jogar(0, 4));
    }
}