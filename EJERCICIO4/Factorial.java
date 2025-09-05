import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int numero = scanner.nextInt();

       
            long factorial = 1;

            System.out.print(numero + " = ");

            for (int i = numero; i > 0; i--) {
                factorial *= i;
                System.out.print(i);
                if (i > 1) {
                    System.out.print(" * ");
                }
            }

            System.out.println(" = " + factorial);
            scanner.close();
        }

    }

