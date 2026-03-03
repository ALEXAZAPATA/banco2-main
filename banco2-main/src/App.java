import java.util.ArrayList;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa tu nombre: ");
        String nombre = sc.nextLine();

        Account cuenta = new Account(nombre, "1234");

        int opcion;

        do {

            System.out.println("\n1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Pagar servicio");
            System.out.println("4. Consultar saldo");
            System.out.println("5. Ver movimientos");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    ArrayList<Double> billetes = new ArrayList<>();
                    System.out.print("¿Cuántos billetes vas a insertar? ");
                    int cantidadBilletes = sc.nextInt();

                    for(int i = 0; i < cantidadBilletes; i++){
                        System.out.print("Ingresa el valor del billete: ");
                        billetes.add(sc.nextDouble());
                    }

                    ATM.deposit(cuenta, billetes);
                    break;

                case 2:
                    System.out.print("Cantidad a retirar: ");
                    double cantidadRetiro = sc.nextDouble();
                    ATM.withdraw(cuenta, cantidadRetiro);
                    break;

                case 3:
                    System.out.print("Monto del servicio: ");
                    double montoServicio = sc.nextDouble();
                    cuenta.payService(montoServicio);
                    break;

                case 4:
                    System.out.println("Saldo actual: $" + cuenta.getSaved());
                    break;

                case 5:
                    System.out.println("\n--- Movimientos ---");
                    for (Transaction t : cuenta.getTransactionHistory()) {
                        System.out.println("Fecha: " + t.getDate() +
                                           " | Monto: $" + t.getAmount());
                    }
                    break;

                case 6:
                    System.out.println("Gracias por usar el cajero");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 6);

        sc.close();
    }
}