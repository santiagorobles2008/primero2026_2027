import java.util.Scanner;
public class factorial {
    public static void main(String[] args) {
        
    
    Scanner sc  = new Scanner(System.in);
    int n = 0;
    long factorial = 1 ;

    System.out.println(" Ingresa los datos: ");
    n = sc.nextInt();

    for (int i = 1; i <= n; i++){
        factorial = factorial *  i ;

    }
    System.out.println("El factorial de " + n +  " es : " +  factorial);

sc.close();
}

    
}
