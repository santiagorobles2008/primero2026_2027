import java.util.Scanner;

public class clave {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // DECLARACIÓN DE VARIABLES
        int intento;
        String clave_ingresada = "";
        boolean accesoConcedido;

        final String CLAVE = "1234";
        accesoConcedido = false;

        // CICLO
        for (intento = 1; intento <= 3; intento++) {
            System.out.print("Intento " + intento + " de 3 ingresa la clave: ");
            clave_ingresada = sc.next();

            if (clave_ingresada.equals( CLAVE)) {
                accesoConcedido = true;
                intento = 3; 
            } else {
                System.out.println("CLAVE INCORRECTA");
            }
        }

        // EVALUACIÓN  DE ACCESO
        if (accesoConcedido == true) {
            System.out.println("Acceso concedido. Bienvenido.");
        } else {
            System.out.println("Se han agotado los 3 intentos la  cuenta esta  bloqueada.");
        }

        sc.close();
    }
}