import java.util.Scanner;

public class Pares{
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("ingrese un numero");
    Integer numero = scanner.nextInt();
    for(Integer i = 1; i <= numero;i++){
        if(i%2==0){
            System.out.println(i + " es par");
        }else{
            System.out.println(i + " es impar");
        }
    }
    scanner.close();
  }
}