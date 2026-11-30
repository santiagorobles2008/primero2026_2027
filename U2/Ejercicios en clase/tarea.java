import java.util.Scanner;

public class tarea {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ejecutarMenu(sc);
        sc.close();
    }

    // 1. Módulo de menú e interacción con el usuario
    public static void ejecutarMenu(Scanner sc) {
        int opcion;

        do {
            System.out.println("\n1. Resolver serie");
            System.out.println("2. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.print("Ingrese hasta donde: ");
                int limite = sc.nextInt();
                resolverSerie(limite);
            } else if (opcion != 2) {
                System.out.println("Opcion no valida.");
            }

        } while (opcion != 2);
    }

    // 2. Módulo coordinador de la serie
    public static void resolverSerie(int limite) {
        double suma = 0;
        int a = 0, b = 1; // Valores iniciales de Fibonacci
        int signo = 1;    // 1 = positivo, -1 = negativo

        System.out.print("S = ");

        for (int num = 1; num <= limite; num += 2) {
            double fact = calcularFactorial(num);
            imprimirTermino(num, b, signo);

            suma += signo * (fact / b);

            // Avanzar Fibonacci y alternar signo
            int siguienteFib = calcularSiguienteFibonacci(a, b);
            a = b;
            b = siguienteFib;
            signo *= -1;
        }

        System.out.println("\nResultado = " + suma);
    }

    // 3. Módulo matemático: calcula el factorial de un número
    public static double calcularFactorial(int numero) {
        double fact = 1;
        for (int i = 1; i <= numero; i++) {
            fact *= i;
        }
        return fact;
    }

    // 4. Módulo matemático: obtiene el siguiente término de Fibonacci
    public static int calcularSiguienteFibonacci(int a, int b) {
        return a     + b;
    }

    // 5. Módulo de presentación: imprime el signo y la fracción
    public static void imprimirTermino(int num, int denominador, int signo) {
        if (num > 1) {
            System.out.print(signo == 1 ? " + " : " - ");
        }
        System.out.print(num + "!/" + denominador);
    }
}