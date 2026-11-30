import java.util.Scanner;

public class Division {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dividendo, divisor, cont = 0;
        System.out.println("Ingrese el dividendo:");
        dividendo = sc.nextInt();
        System.out.println("Ingrese el divisor: ");
        divisor = sc.nextInt();

        while (dividendo >= divisor) {
            dividendo = dividendo - divisor;
            cont++;
        }
        System.out.println("El resultado de la division es: " + cont + " y el residuo es " + dividendo);
     sc.close();  
    }
    
   
}