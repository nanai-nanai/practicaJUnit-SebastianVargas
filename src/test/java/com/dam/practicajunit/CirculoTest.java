/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.dam.practicajunit;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author sebastian.eduardo.va
 */
public class CirculoTest {
    
    public CirculoTest() {
    }

    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }
    
    // a) Constructor vacío
    @Test
    public void testConstructorVacio() {
        // 1. Se crea un objeto usando el constructor vacío.
        Circulo c = new Circulo();
        
        // 2. Se comprueba que el radio es 0. 
       
        assertEquals(0.0, c.getRadio(), 0.0); 
    }
    
    // b) testGetRadio
    @Test
    public void testGetRadio() {

        Circulo c = new Circulo(3.5); 
        

        double resultadoEsperado = 3.5;
        double resultadoReal = c.getRadio();
        

        assertEquals(resultadoEsperado, resultadoReal, 0.0);
    }
    
    //c) metodo setRadio
    @Test
    public void testSetRadio() {

        Circulo c = new Circulo(2.5);       

        c.setRadio(5.0);
        
        assertEquals(5.0, c.getRadio(), 0.0);
    }
    
    //d) metodo calcularArea
    @Test
    public void testCalcularArea() {

        Circulo c = new Circulo(1.0);
        
        double esperado = Math.PI;
        double real = c.calcularArea();

        assertEquals(esperado, real, 0.0);
    }
    
    //e)metodo calcularPerimetro
    @Test
    public void testCalcularPerimetro() {

        Circulo c = new Circulo(2.0);
        
        double esperado = 4 * Math.PI;
        double real = c.calcularPerimetro();
        
        assertEquals(esperado, real, 0.01);
    }
    
    //f) metodo testMostrarRadio
    @Test
    public void testMostrarRadio() {

        Circulo c = new Circulo(4.0);
        

        String esperado = "4.0";
        double real = c.mostrarRadio(c);
        

        assertEquals(esperado, real);
    }
    
    //g) metodo mayorCirculo
    @Test
    public void testMayorCirculo() {

        Circulo c1 = new Circulo(3.0);
        Circulo c2 = new Circulo(5.0);
        

        Circulo esperado = c2;
        Circulo real = c1.mayorCirculo(c1,c2);
        
        assertEquals(esperado, real);
    }
}
