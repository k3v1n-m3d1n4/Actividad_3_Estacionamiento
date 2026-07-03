import java.util.ArrayList;
import java.util.List;

public class Estacionamiento {
    List<Vehiculo> vehiculos=new ArrayList();

    public void getVehiculo(Vehiculo vehiculo) {
        vehiculos.add(vehiculo);
    }

    public void reporte() {
        int cont=1;
        double total=0;
        double costo=0;
      for (Vehiculo vehiculo:this.vehiculos)
      {
          costo=vehiculo.calcularCostoEstacionamiento();
          total=total+costo;
          System.out.println(cont + ") Placa: " + vehiculo.getPlaca() + " Horas estacionado: " + vehiculo.getHorasestacionado());
          System.out.println("Costo individual: " + costo);
          cont++;
          System.out.println("Tipo de vehiculo: " + vehiculo.tipovehiculo());
      }
        System.out.println("Total recaudado en el dia: " + total);
    }
}