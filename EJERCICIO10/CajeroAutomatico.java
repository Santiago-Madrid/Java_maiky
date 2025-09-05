import java.util.Scanner;

public class CajeroAutomatico {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int saldo = 5000000;
        boolean salir = false;

        while (!salir) {
            System.out.println("1. Consultar saldo");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Depositar dinero");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción (1-4): ");

            int opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Su saldo actual es: $" + saldo);
                    break;

                case 2:
                    System.out.print("Ingrese el monto a retirar: $");
                    int retiro = scanner.nextInt();
                    if (retiro > saldo) {
                        System.out.println(" no se puede retirar.");
                    } else {
                        saldo -= retiro;
                        System.out.println(" Nuevo saldo: $" + saldo);
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el monto a depositar: ");
                    int deposito = scanner.nextInt();
                    if (deposito <= 0) {
                        System.out.println(" El monto debe ser mayor que cero .");
                    } else {
                        saldo += deposito;
                        System.out.println(" Depósito exitoso. Nuevo saldo: " +  saldo);
                    }
                    break;

                case 4:
                    System.out.println(" Adios anuel");
                    salir = true;
                    break;

                default:
                    System.out.println("ERROR");
                    break;
            }
        }

        scanner.close();
    }
}
