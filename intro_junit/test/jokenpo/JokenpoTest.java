package jokenpo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class JokenpoTest {

    private Jokenpo jogo;

    @BeforeEach
    public void setUp() {
        jogo = new Jokenpo();
    }

    @Test
    public void testEmpateDuasTesouras() {
        int resultado = jogo.jogar(3, 3);

        assertEquals(0, resultado);
    }

    @Test
    public void testJogador1Vence() {

        int resultado = jogo.jogar(1, 2);

        assertEquals(1, resultado);
    }

    @Test
    public void testJogador2Vence() {
        int resultado = jogo.jogar(2, 1);

        assertEquals(2, resultado);
    }

    @Test
    public void testOpcaoInvalida() {
        int resultadoOpcaoMaior = jogo.jogar(4, 3);
        int resultadoOpcaoNegativa = jogo.jogar(-1, 1);

        assertEquals(-1, resultadoOpcaoMaior);
        assertEquals(-1, resultadoOpcaoNegativa);
    }
}