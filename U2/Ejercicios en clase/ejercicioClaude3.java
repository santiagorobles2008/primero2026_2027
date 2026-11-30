/* Ejercicio 3: Cuenta regresiva (do while)

Imprime 5, 4, 3, 2, 1 y luego Despegue! usando un do while.

Recuerda: el do while ejecuta el bloque al menos una vez y revisa la condición al final. */


import java.util.Scanner;
public class ejercicioClaude3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int desde_donde;


        System.out.println("ingrese desde donde: ");
        desde_donde = sc.nextInt();
        

        do{
            System.out.println(desde_donde);

            desde_donde = desde_donde - 1;
        } while(desde_donde > 0 );
        System.out.println("Despegue");


        sc.close();



    }
    
}
