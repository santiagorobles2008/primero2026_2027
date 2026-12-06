import java.util.Scanner;

public class ejercicio358 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // DECLARAMOS VARIABLES
        int cantidad_facturas;
        int facturas;
        int registro;
        int importe;
        int validos;
        int rechazados;
        int total_procesado;
        int categoria;
        int suma_general;
        int suma_factura;
        int mayor;
        int menor;
        float promedio;
        int nivel_bajo;
        int nivel_medio;
        int nivel_alto;
        int nivel_sobresaliente;
        int alertas;
        String repetir;

        // Bucle principal

        do {
            suma_general = 0;
            validos = 0;
            rechazados = 0;
            total_procesado = 0;
            nivel_bajo = 0;
            nivel_medio = 0;
            nivel_alto = 0;
            nivel_sobresaliente = 0;
            alertas = 0;
            mayor = 0;
            menor = 10001;

            // Solicitar al usuario la cantidad de facturas a procesar

            System.out.println("Ingrese la cantidad de facturas a procesar");
            cantidad_facturas = sc.nextInt();

            // Validación de la cantidad de facturas

            while (cantidad_facturas < 1) {
                System.out.println("Debe ser al menos 1 intente de nuevo:");
                cantidad_facturas = sc.nextInt();
            }

            // Bucle para procesar cada factura

            for (facturas = 1; facturas <= cantidad_facturas; facturas++) {
                suma_factura = 0;
                System.out.println("Factura " + facturas);

                // Bucle para procesar cada registro de la factura

                for (registro = 1; registro <= 8; registro++) {
                    System.out.println("Registro " + registro + " (importe en dólares):");
                    importe = sc.nextInt();
                    total_procesado = total_procesado + 1;

                    // Validación
                    while (importe < 1 || importe > 10000) {
                        System.out.println("Dato inválido. Debe estar entre 1 y 10000.");
                        rechazados = rechazados + 1;
                        total_procesado = total_procesado + 1;
                        importe = sc.nextInt();
                    }

                    // Si el importe es válido, se procesan los datos

                    validos = validos + 1;
                    suma_factura = suma_factura + importe;
                    suma_general = suma_general + importe;

                    // Actualización de mayor y menor

                    if (importe > mayor) {
                        mayor = importe;
                    }
                    if (importe < menor) {
                        menor = importe;
                    }

                    // Condicióm en donde el importe es menor o igual a 5000, se considera operación estándar, de lo contrario, operación de alto valor

                    if (importe <= 5000) {
                        System.out.println("Operación estándar");
                    } else {
                        System.out.println("Operación de alto valor");
                    }

                    // Clasificación del importe en categorías según su valor

                    categoria = (importe - 1) / 2500;

                    // Clasificación de la categoría del importe

                    switch (categoria) {
                        case 0:
                            nivel_bajo = nivel_bajo + 1;
                            break;
                        case 1:
                            nivel_medio = nivel_medio + 1;
                            break;
                        case 2:
                            nivel_alto = nivel_alto + 1;
                            break;
                        default:
                            nivel_sobresaliente = nivel_sobresaliente +1;
                            // Condición anidada
                            if (importe > 9000) {
                                System.out.println("Alerta! importe elevado, requiere autorización");
                                alertas = alertas + 1;
                            } else {
                                System.out.println("Importe sobresaliente");
                            }
                            break;
                    }
                }

                System.out.println("Total factura " + facturas + ": " + suma_factura);
                System.out.println("Promedio factura " + facturas + ": " + (suma_factura / 8.0f));
            }

            // Informe final
            if (validos > 0) {
                promedio = (float) suma_general / validos;
            } else {
                promedio = 0;
            }

            System.out.println("-.-.-.-INFORME FINAL -.-.-.-");
            System.out.println("Total procesado: " + total_procesado);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor: " + mayor);
            System.out.println("Menor: " + menor);
            System.out.println("Bajo: " + nivel_bajo + " | Medio: " + nivel_medio);
            System.out.println("Alto: " + nivel_alto + " | Sobresaliente: " + nivel_sobresaliente);
            System.out.println("Alertas de autorización: " + alertas);

            // Clasificación final según el promedio
            if (promedio <= 2500) {
                System.out.println("Clasificación final: BAJO");
            } else if (promedio <= 5000) {
                System.out.println("Clasificación final: MEDIO");
            } else if (promedio <= 7500) {
                System.out.println("Clasificación final: ALTO");
            } else {
                System.out.println("Clasificación final: SOBRESALIENTE");
            }

            System.out.println("¿Desea repetir? (Si/No)");
            repetir = sc.next();

        } while (repetir.equalsIgnoreCase("Si"));

        System.out.println("Programa finalizado");
        sc.close();
    }
}