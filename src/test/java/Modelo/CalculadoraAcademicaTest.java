/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;


import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 *
 * @author felip
 */
public class CalculadoraAcademicaTest {

    @Test
    public void testCalcularDefinitiva() {

        CalculadoraAcademica calc = new CalculadoraAcademica();

        double resultado = calc.calcularDefinitiva(4.0, 3.0);

        assertEquals(3.6, resultado, 0.01);
    }

    @Test
    public void testDeterminarAprobacionAprueba() {

        CalculadoraAcademica calc = new CalculadoraAcademica();

        String estado = calc.determinarAprobacion(4.0);

        assertEquals("SI APRUEBA", estado);
        System.out.println("este es mi otro cambio");
    }

    @Test
    public void testDeterminarAprobacionNoAprueba() {

        CalculadoraAcademica calc = new CalculadoraAcademica();

        String estado = calc.determinarAprobacion(2.5);

        assertEquals("NO APRUEBA", estado);
    }
}
