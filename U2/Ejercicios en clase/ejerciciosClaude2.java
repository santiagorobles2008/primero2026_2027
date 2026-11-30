/* Ejercicio 2: Suma del 1 al N (while + acumulador)

Con n = 5, suma 1 + 2 + 3 + 4 + 5 usando un while.

Necesitas un contador (i) y un acumulador (suma).
Acuérdate de hacer i++ dentro del while, o el ciclo no termina.

Salida esperada: Suma: 15 */

import java.util.Scanner;
public class ejerciciosClaude2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int i = 0;
        int suma = 0;

       

        System.out.println("Ingrese n: ");
        n = sc.nextInt();

        while (i <= n) {
            suma = suma + i;
            i++;
            
        }
        System.out.println(" total : " + suma);

    











        sc.close();
    }


}