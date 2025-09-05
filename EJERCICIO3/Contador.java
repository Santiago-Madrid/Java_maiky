import java.util.Scanner;

public class Contador {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int [] array  = new int [10];
        int ceros=0;
        int positivo=0;
        int negativo=0;
        for(int i = 0; i< 10;i++){
            System.out.print("digite un numero: ");
            int numero = scanner.nextInt();
            if(numero<0){
                System.out.println("Es negativo ");
                array [i]=numero;
                negativo= negativo + 1;
            }else if(numero==0){
                System.out.println("Es cero ");
                array [i]=numero;
                ceros= ceros + 1;
            }else{
                System.out.println("Es positivo ");
                array [i]=numero;
                positivo= positivo + 1;

            }
        }
        System.out.println(negativo + " negativo");
        System.out.println(ceros + " ceros");
        System.out.println(positivo + " positivos" );
        scanner.close();
    }
}
