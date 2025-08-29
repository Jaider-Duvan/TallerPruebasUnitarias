package PrecioDescuento.Test;

import PrecioDescuento.Producto;
import org.junit.Before;
import org.junit.Test;


import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestProducto {
    private Producto producto;
    @Before
    public void precioFinal(){
        producto = new Producto();
    }

    @Test
    public  void testPrecioFinal(){
        double precioFinal = producto.CalcularPrecioFinal(900,20);
        assertEquals(720.0, precioFinal);
    }

}
