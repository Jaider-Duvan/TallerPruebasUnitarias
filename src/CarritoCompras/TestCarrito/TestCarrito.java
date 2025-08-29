package CarritoCompras.TestCarrito;

import CarritoCompras.Carrito;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class TestCarrito {
    private  Carrito carrito;

    @Before
    public void iniciarCarrito (){
        carrito = new Carrito();
    }
    @Test
    public void testCarritoVacio (){

        assertTrue(carrito.estaVacio());
    }

    @Test
    public void testAgregarProducto(){
        carrito.agregarProducto("leche");
        assertFalse(carrito.estaVacio());
    }

    @Test
    public void testCantidadProductos(){
        carrito.agregarProducto("queso");
        assertEquals(1,carrito.getCantidadProductos());

    }
}
