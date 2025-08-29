package CalculoEnvio;

public class Envio {

    public double calcularCosto (double peso){

        if (peso <= 5){
            return 10;
        } else if (peso <=20) {
            return 25;
        }else {
            return 50;
        }
    }
}
