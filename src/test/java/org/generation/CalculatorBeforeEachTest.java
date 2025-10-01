package org.generation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Uso de Before Each")
public class CalculatorBeforeEachTest {

    Calculator cal;

    @DisplayName("Inicializar los objetos de Calculator")
    @BeforeEach //Se ejecuta antes de cada prueba 
    void setUp(){
        cal = new Calculator();
    }

    @Test
    void addTest(){
        assertEquals(5, cal.add(3,2), "Suma 3 y 2 debe ser 5");

        assertEquals(100, cal.add(30,70), "Suma 3 y 2 debe ser 5");

        assertEquals(99, cal.add(90,9), "Suma 3 y 2 debe ser 5");

        assertEquals(30, cal.add(15,15), "Suma 3 y 2 debe ser 5");
    }
    @Test
    void addDoubleTest(){
        assertEquals(5, cal.add(3.0,2.0),0.00001, "Suma 3 y 2 debe ser 5");
    }

    @Test
    void subsTest(){
        assertEquals(12, cal.subs(18,6), "Resta de 18 y 6 debe de ser 12");
        
        assertEquals(24, cal.subs(26,2), "Resta de 18 y 6 debe de ser 12");

        assertEquals(300_000, cal.subs(500_000,200_000), "Resta de 18 y 6 debe de ser 12");
    }

    @Test
    void divTest(){
        Calculator cal = new Calculator();
        assertEquals(6, cal.div(18, 3), "Division entre 18 y 3 el resultado debe de der 3 ");

        assertEquals(5, cal.div(40, 8), "Division entre 40 y 8 el resultado debe de der 5 ");

        assertEquals(9, cal.div(54, 6), "Division entre 54 y 6 el resultado debe de der 9 ");
    }
    @DisplayName("División por cero")
	@Test
	void divisionZeroTest() {
		// assertEquals(0, cal.division(10, 0), "Division por cero");
		//assertThrows(ArithmeticException.class, ()-> cal.division(10,0) );
		assertThrows(IllegalArgumentException.class, ()-> cal.div(10,0) );
	}
}
