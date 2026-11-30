import java.util.Scanner;

public class ejercicioenclase {

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    //DECLARAMOS VARIABLES
    float precio = 0.0f;
    float total = 0.0f; 
    float descuento = 0.0f;
    float total_pagar;
    int contador_productos = 0;
    final float  DESCUENTO = 0.05f;

    //SOLICITAMOS AL USUARIO QUE INGRESE LOS DATOS
    System.out.print("Ingresa el precio del producto (0 para terminar): ");
    precio = sc.nextFloat();
        
    //SOLICITAMOS AL USUARIO QUE INGRESE LOS DATOS
     while (precio != 0) {
        // Validar que no sea negativo
            while (precio < 0) {
                System.out.print("Error: el precio debe ser mayor que 0. Intenta de nuevo: ");
                precio = sc.nextFloat();
            }

            // Si el precio es válido, acumulamos y contamos
            if (precio > 0) {
                total = total + precio;
                contador_productos = contador_productos + 1;
            }

            System.out.print("Ingresa el precio de más productos (0 para terminar): ");
            precio = sc.nextFloat();
        }

        // 3. Evaluación del descuento al finalizar la compra
        if (total > 100) {
            descuento = total * DESCUENTO;
        }

        total_pagar = total - descuento;

        // 4. Salida de resultados
        System.out.println("\n--- Resumen de Compra ---");
        System.out.println("Cantidad de productos comprados: " + contador_productos);
        System.out.printf("Su total a pagar es de: $%.2f%n", total_pagar);


        sc.close();
        
     }



}




 