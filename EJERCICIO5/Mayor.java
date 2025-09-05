import java.util.Scanner;

public class Mayor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int array[] = new int[5];
        for (int i = 0; i < 5; i++) {
            System.out.println("Ingrese un número:");
            array[i] = scanner.nextInt();
        }
       

        int mayor = array[0];
        int menor = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] > mayor) {
                mayor = array[i];
            }
            if (array[i] < menor) {
                menor = array[i];
            }
        }

        System.out.println("El número mayor es: " + mayor);
        System.out.println("El número menor es: " + menor);
        scanner.close();
    }
}