package CalculoEnvio.TestEnvio;

import CalculoEnvio.Envio;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestEnvio {
    private Envio envio;

    @Before
    public void iniciarEnvio(){
        envio = new Envio();
    }

    @Test
    public void testCostoMenorA5kg(){
        assertEquals(10,envio.calcularCosto(2),0.0001);
    }
    @Test
    public void testCostoMenorA5kgHasta20kg(){
        assertEquals(25,envio.calcularCosto(15),0.0001);
    }
    @Test
    public void testCostoMayora20kg(){
        assertEquals(50,envio.calcularCosto(34),0.0001);
    }
}
