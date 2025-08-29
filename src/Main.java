import CalculoEnvio.Envio;
import CarritoCompras.Carrito;
import GestionStock.Inventario;
import PrecioDescuento.Producto;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        Producto producto1 = new Producto("Celular",900,20 );
//       Carrito carro1 = new Carrito();
//
//        carro1.agregarProducto("celular");
//        System.out.println(carro1.getCantidadProductos());

//        Inventario inventario1 = new Inventario();
//        inventario1.agregarStock(4);
//        System.out.println(inventario1.getStock());
//        inventario1.reducirStock(2);
//        System.out.println(inventario1.getStock());

        Envio envio1 = new Envio();
        System.out.println(envio1.calcularCosto(70));

    }
}