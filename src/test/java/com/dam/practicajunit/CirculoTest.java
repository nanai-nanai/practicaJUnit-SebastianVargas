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

    @org.junit.jupiter.api.BeforeAll
    public static void setUpClass() throws Exception {
    }

    @org.junit.jupiter.api.AfterAll
    public static void tearDownClass() throws Exception {
    }

    @org.junit.jupiter.api.BeforeEach
    public void setUp() throws Exception {
    }

    @org.junit.jupiter.api.AfterEach
    public void tearDown() throws Exception {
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

    /**
     * Test of calcularArea method, of class Circulo.
     */
    @org.junit.jupiter.api.Test
    public void testCalcularArea() {
        System.out.println("calcularArea");
        Circulo instance = new Circulo();
        double expResult = 0.0;
        double result = instance.calcularArea();
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of calcularPerimetro method, of class Circulo.
     */
    @org.junit.jupiter.api.Test
    public void testCalcularPerimetro() {
        System.out.println("calcularPerimetro");
        Circulo instance = new Circulo();
        double expResult = 0.0;
        double result = instance.calcularPerimetro();
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getRadio method, of class Circulo.
     */
    @org.junit.jupiter.api.Test
    public void testGetRadio() {
        System.out.println("getRadio");
        Circulo instance = new Circulo();
        double expResult = 0.0;
        double result = instance.getRadio();
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setRadio method, of class Circulo.
     */
    @org.junit.jupiter.api.Test
    public void testSetRadio() {
        System.out.println("setRadio");
        double radio = 0.0;
        Circulo instance = new Circulo();
        instance.setRadio(radio);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of mostrarNombre method, of class Circulo.
     */
    @org.junit.jupiter.api.Test
    public void testMostrarNombre() {
        System.out.println("mostrarNombre");
        Circulo instance = new Circulo();
        instance.mostrarNombre();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of mostrarRadio method, of class Circulo.
     */
    @org.junit.jupiter.api.Test
    public void testMostrarRadio() {
        System.out.println("mostrarRadio");
        Circulo circulito = null;
        double expResult = 0.0;
        double result = Circulo.mostrarRadio(circulito);
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
