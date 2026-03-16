/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author felip
 */
public class EstudianteTest {

    @Test
    public void testCrearEstudiante() {

        Estudiante est = new Estudiante(21001, "Felipe", 4.5, 3.8);

        assertEquals(21001, est.getCodigo());
        assertEquals("Felipe", est.getNombre());
        assertEquals(4.5, est.getNotaDesarrollo(), 0.01);
        assertEquals(3.8, est.getNotaMatematica(), 0.01);
    }
}