package GestionStock.TestInventario;

import GestionStock.Inventario;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestInventario {
    private Inventario inventario;

    @Before
    public void iniciarInventario(){
        inventario = new Inventario();
    }

    @Test
    public void testaAregarStock(){
        inventario.agregarStock(6);
        assertEquals(6 , inventario.getStock());
    }
    @Test
    public void testReducirStock(){
        inventario.agregarStock(8);
        inventario.reducirStock(4);
        assertEquals(4 , inventario.getStock());
    }

    @Test
    public void testReducirStockMayor(){
        inventario.agregarStock(8);
        inventario.reducirStock(14);
    }


}
