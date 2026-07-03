public class Carro extends Vehiculo{

    public Carro(String placa, int horasestacionado) {
        super(placa, horasestacionado, new TarifaAuto());
    }

    @Override
    public String tipovehiculo() {
        return "Carro.";
    }
}
