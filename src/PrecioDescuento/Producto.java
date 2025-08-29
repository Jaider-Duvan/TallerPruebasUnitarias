package PrecioDescuento;

public class Producto {
    private String nombre;
    private double precioBase;
    private double descuento;

    public Producto() {
    }

    public Producto(String nombre, double precioBase, double descuento) {
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.descuento = descuento;
    }

    public double CalcularPrecioFinal(double precioBase , double descuento){
        double descuentoAplicado = (precioBase * descuento)/100;
        double precioFinal = precioBase-descuentoAplicado;
        return precioFinal;
    }




}
