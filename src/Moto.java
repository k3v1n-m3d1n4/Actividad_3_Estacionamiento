public class Moto extends Vehiculo{

    public Moto(String placa, int horasestacionado) {
        super(placa, horasestacionado, new TarifaMoto());
    }

    @Override
    public String tipovehiculo() {
        return "Moto.";
    }
}
