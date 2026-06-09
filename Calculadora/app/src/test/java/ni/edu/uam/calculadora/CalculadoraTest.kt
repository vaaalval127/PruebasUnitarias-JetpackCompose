package ni.edu.uam.calculadora

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class CalculadoraTest {

    private val calculadora = Calculadora()

    @Test
    fun verificarSuma() {
        val resultado = calculadora.sumar(5, 3)
        assertEquals(8, resultado)
    }

    @Test
    fun verificarResta() {
        val resultado = calculadora.restar(10, 4)
        assertEquals(6, resultado)
    }

    @Test
    fun verificarMultiplicacion() {
        val resultado = calculadora.multiplicar(6, 7)
        assertEquals(42, resultado)
    }

    @Test
    fun verificarDivision() {
        val resultado = calculadora.dividir(10, 2)
        // El tercer argumento (delta) es necesario al comparar Double
        assertEquals(5.0, resultado, 0.0001)
    }

    @Test
    fun verificarNumerosNegativos() {
        assertEquals(-2, calculadora.sumar(-5, 3))
        assertEquals(-8, calculadora.restar(-5, 3))
        assertEquals(-15, calculadora.multiplicar(-5, 3))
    }

    @Test
    fun verificarDivisionEntreCero() {
        assertThrows(IllegalArgumentException::class.java) {
            calculadora.dividir(5, 0)
        }
    }

    // Actividad complementaria 5: prueba que falla intencionalmente
    @Test
    fun pruebaQueFallaIntencionalmente() {
        val resultado = calculadora.sumar(2, 2)
        // Esperamos 5, pero 2 + 2 = 4 -> la prueba fallará
        assertEquals(5, resultado)
    }
}