import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite un numero");
        Integer n = scanner.nextInt();

        int primero = 0;
        int segundo = 1;

        for (int i = 0; i < n; i++) {
            System.out.print(primero + " + ");
            int siguiente = primero + segundo;
            primero = segundo;
            segundo = siguiente;
        }

        scanner.close();
    }
}

