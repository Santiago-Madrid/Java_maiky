import java.util.Scanner;

public class Contraseña {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("ingrese una contraseña: ");
        String real= "santi12";
        String contraseña = scanner.nextLine();
        boolean verificacion=true;
        while (verificacion) {
            if(contraseña.equals(real)){

                System.out.println("CORRECTO");
                verificacion=false;
            }else{

                System.out.println("INCORRECTO");
                contraseña = scanner.nextLine();
            }
        }
        scanner.close();
    }
}
