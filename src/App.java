import object.CarroCorrida;

public class App {
    public static void main(String[] args) {

        CarroCorrida carro = new CarroCorrida("Lewis Hamilton");

        carro.abastecer();

        carro.acelerar();
        carro.acelerar();
        carro.acelerar();
        carro.acelerar();

        carro.acelerar();

        carro.frear();
    }
}
