package GestionStock;

public class Inventario {
    private int Stock;

    public Inventario() {
        this.Stock=0;
    }
    public void agregarStock(int cantidad){
        if (cantidad<0){
            throw new IllegalArgumentException("No se pueden agregar cantiad negativas");
        }
        this.Stock += cantidad;

    }

    public void reducirStock(int cantidad){
        if (cantidad<0){
            throw new IllegalArgumentException("No se puede reducir el Stock con valores negativos");
        } else if (cantidad>this.Stock) {
            throw new IllegalArgumentException("No se puede reducir el Stock si al cantidad es mayor a la disponioble");
        }
        this.Stock -= cantidad;
    }
    public int getStock(){
        return this.Stock;
    }
}
