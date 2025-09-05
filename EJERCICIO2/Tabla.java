import java.util.Scanner;

public class Tabla {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un número para mostrar su tabla de multiplicar: ");
        int numero = scanner.nextInt();

        for (int i = 1; i <= 10; i++) {
            int resultado = i*numero;
            System.out.println(numero + " x " + i + " = " + resultado);
        }

        scanner.close();
    }
}