public abstract class Vehiculo {
    private String placa;
    private int horasestacionado;

    private Tarifa tarifa;

    public double calcularCostoEstacionamiento() {
        return tarifa.calcular(horasestacionado);
    }

    public Vehiculo(String placa, int horasestacionado, Tarifa tarifa) {
        this.placa = placa;
        this.horasestacionado = horasestacionado;
        this.tarifa = tarifa;
    }

    public abstract String tipovehiculo();


    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public int getHorasestacionado() {
        return horasestacionado;
    }

    public void setHorasestacionado(int horasestacionado) {
        this.horasestacionado = horasestacionado;
    }

    public Tarifa getTarifa() {
        return tarifa;
    }

    public void setTarifa(Tarifa tarifa) {
        this.tarifa = tarifa;
    }

}
