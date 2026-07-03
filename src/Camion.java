public class Camion extends Vehiculo{

    public Camion(String placa, int horasestacionado) {
        super(placa, horasestacionado, new TarifaCamion());
    }

    @Override
    public String tipovehiculo() {
        return "Camion.";
    }
}
