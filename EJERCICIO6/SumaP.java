
import java.util.Scanner;


public class SumaP {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        System.out.println("ingrese un numero: ");
        Integer numero = scanner.nextInt();
        int result= 0;
        for(int i = 2; i<=numero; i+=2){
            result +=2;
            System.out.print(i + " + " );
        }
        System.out.println(" = " + result);
        scanner.close();
    }
}
