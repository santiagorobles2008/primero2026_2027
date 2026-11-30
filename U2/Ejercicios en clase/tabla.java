import java.util.Scanner;

public class tabla {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // 1. Declaración de la constante (la tabla del 10) y variables
        final int CONSTANTE = 10;
        int n = 0;
        int resultado = 0;

     

        // 3. Ciclo Para (for):
        // Inicialización: int i = 1
        // Condición: i <= n (hasta n)
        // Incremento / paso: i++ (de 1 en 1; si fuera de 2 en 2 sería i += 2)
        for (int i = 1; i <= n; i++) {
            
            // Cálculo dentro del ciclo
            resultado = CONSTANTE * i;
            
            // Presentar / imprimir en cada vuelta
            System.out.println(CONSTANTE + " x " + i + " = " + resultado);
        }

        teclado.close();
    }
}
