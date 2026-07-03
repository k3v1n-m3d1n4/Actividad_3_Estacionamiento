import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int opc=0;
        Estacionamiento estacionamiento = new Estacionamiento();

        do {
            System.out.println("ESTACIONAMIENTO");
            System.out.println("1) Carro.");
            System.out.println("2) Moto.");
            System.out.println("3) Camión.");
            System.out.println("4) Reporte.");
            System.out.println("5) Salir.");
            System.out.println("Selecciona el tipo de vehiculo que desea estacionar:");
            opc = sc.nextInt();
            switch (opc) {
                case 1:
                    System.out.println("---Carro---");
                    System.out.println("Ingresa las placas:");
                    String placas=sc.next();
                    System.out.println("Ingresa las horas estacionadas:");
                    int horas_E= sc.nextInt();
                    Carro carro = new Carro(placas, horas_E);
                    estacionamiento.getVehiculo(carro);
                    System.out.println("Auto estacionado.");
                    break;
                case 2:
                    System.out.println("---MOTO---");
                    System.out.println("Ingresa las placas:");
                    String placas2=sc.next();
                    System.out.println("Ingresa las horas estacionadas:");
                    int horas_E2= sc.nextInt();
                    Moto moto = new Moto(placas2, horas_E2);
                    estacionamiento.getVehiculo(moto);
                    System.out.println("Moto estacionada.");
                    break;
                case 3:
                    System.out.println("---CAMION---");
                    System.out.println("Ingresa las placas:");
                    String placas3=sc.next();
                    System.out.println("Ingresa las horas estacionadas:");
                    int horas_E3= sc.nextInt();
                    Camion camion = new Camion(placas3, horas_E3);
                    estacionamiento.getVehiculo(camion);
                    System.out.println("Camion estacionado.");
                    break;
                case 4:
                    estacionamiento.reporte();
                    break;
                case 5:
                    System.out.println("Adios.");
                    break;
                default:
                    System.out.println("opción invalida.");
            }
        } while (opc!=5);
    }
}