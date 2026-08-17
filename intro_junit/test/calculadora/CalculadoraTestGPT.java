package calculadora;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CalculadoraTestGPT {

    private Calculadora calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new Calculadora();
    }

    @Test
    void deveSomarDoisNumerosPositivos() {
        assertEquals(8, calculadora.soma(3, 5));
    }

    @Test
    void deveSomarNumerosNegativos() {
        assertEquals(-8, calculadora.soma(-3, -5));
    }

    @Test
    void deveSomarNumeroPositivoComNegativo() {
        assertEquals(2, calculadora.soma(5, -3));
    }

    @Test
    void deveSomarComZero() {
        assertEquals(5, calculadora.soma(5, 0));
    }

    @Test
    void deveSubtrairDoisNumerosPositivos() {
        assertEquals(2, calculadora.subtracao(5, 3));
    }

    @Test
    void deveSubtrairResultandoEmNumeroNegativo() {
        assertEquals(-2, calculadora.subtracao(3, 5));
    }

    @Test
    void deveSubtrairNumerosNegativos() {
        assertEquals(2, calculadora.subtracao(-3, -5));
    }

    @Test
    void deveSubtrairComZero() {
        assertEquals(5, calculadora.subtracao(5, 0));
    }

    @Test
    void deveMultiplicarDoisNumerosPositivos() {
        assertEquals(15, calculadora.multiplicacao(3, 5));
    }

    @Test
    void deveMultiplicarPorZero() {
        assertEquals(0, calculadora.multiplicacao(10, 0));
    }

    @Test
    void deveMultiplicarNumerosNegativos() {
        assertEquals(15, calculadora.multiplicacao(-3, -5));
    }

    @Test
    void deveMultiplicarNumeroPositivoPorNegativo() {
        assertEquals(-15, calculadora.multiplicacao(3, -5));
    }

    @Test
    void deveDividirDoisNumerosInteiros() {
        assertEquals(5, calculadora.divisao(10, 2));
    }

    @Test
    void deveRealizarDivisaoInteira() {
        assertEquals(3, calculadora.divisao(10, 3));
    }

    @Test
    void deveDividirNumerosNegativos() {
        assertEquals(5, calculadora.divisao(-10, -2));
    }

    @Test
    void deveLancarExcecaoAoDividirPorZero() {
        assertThrows(ArithmeticException.class, () -> calculadora.divisao(10, 0));
    }

    @Test
    void deveCalcularSomatoriaDeZeroAteCinco() {
        assertEquals(15, calculadora.somatoria(5));
    }

    @Test
    void deveCalcularSomatoriaQuandoNForZero() {
        assertEquals(0, calculadora.somatoria(0));
    }

    @Test
    void deveRetornarZeroParaSomatoriaComNumeroNegativo() {
        assertEquals(0, calculadora.somatoria(-1));
    }

    @Test
    void deveCalcularSomatoriaDeZeroAteDez() {
        assertEquals(55, calculadora.somatoria(10));
    }

    @Test
    void deveRetornarVerdadeiroParaNumeroPositivo() {
        assertTrue(calculadora.ehPositivo(10));
    }

    @Test
    void deveRetornarVerdadeiroParaZero() {
        assertTrue(calculadora.ehPositivo(0));
    }

    @Test
    void deveRetornarFalsoParaNumeroNegativo() {
        assertFalse(calculadora.ehPositivo(-1));
    }

    @Test
    void deveRetornarZeroQuandoNumerosSaoIguais() {
        assertEquals(0, calculadora.compara(5, 5));
    }

    @Test
    void deveRetornarUmQuandoPrimeiroNumeroForMaior() {
        assertEquals(1, calculadora.compara(10, 5));
    }

    @Test
    void deveRetornarMenosUmQuandoPrimeiroNumeroForMenor() {
        assertEquals(-1, calculadora.compara(5, 10));
    }

    @Test
    void deveCompararNumerosNegativosIguais() {
        assertEquals(0, calculadora.compara(-5, -5));
    }

    @Test
    void deveCompararZeroComNumeroPositivo() {
        assertEquals(-1, calculadora.compara(0, 5));
    }

    @Test
    void deveCompararZeroComNumeroNegativo() {
        assertEquals(1, calculadora.compara(0, -5));
    }
}