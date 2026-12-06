import java.util.Scanner;

public class ejercicio356 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // DECLARAMOS VARIABLES
        int cantidad_huespedes;
        int huespedes;
        int registro;
        int noches;
        int validos;
        int rechazados;
        int total_procesado;
        int categoria;
        int suma_general;
        int suma_huesped;
        int mayor;
        int menor;
        float promedio;
        int nivel_corta;
        int nivel_media;
        int nivel_larga;
        int nivel_prolongada;
        int alertas;
        String repetir;

        // Bucle principal, en done se repite todo el proceso si el usuario lo desea

        do {
            suma_general = 0;
            validos = 0;
            rechazados = 0;
            total_procesado = 0;
            nivel_corta = 0;
            nivel_media = 0;
            nivel_larga = 0;
            nivel_prolongada = 0;
            alertas = 0;
            mayor = 0;
            menor = 31;

            System.out.println("¿Cuántos huéspedes va a procesar?");
            cantidad_huespedes = sc.nextInt();

            // Validación de la cantidad de huéspedes ingresados por el usuario

            while (cantidad_huespedes < 1) {
                System.out.println("Debe ser al menos 1. Intente de nuevo:");
                cantidad_huespedes = sc.nextInt();
            }

            // Bucle para procesar cada huésped  ingresado

            for (huespedes = 1; huespedes <= cantidad_huespedes; huespedes++) {
                suma_huesped = 0;
                System.out.println("Huésped " + huespedes);

                // Bucle para procesar cada registro del huésped

                for (registro = 1; registro <= 8; registro++) {
                    System.out.println("Registro " + registro + " (noches reservadas):");
                    noches = sc.nextInt();
                    total_procesado = total_procesado + 1;

                    // Validación
                    while (noches < 1 || noches > 30) {
                        System.out.println("Dato inválido. Debe estar entre 1 y 30.");
                        rechazados = rechazados + 1;
                        total_procesado = total_procesado + 1;
                        noches = sc.nextInt();
                    }

                    // Acumulación de datos válidos

                    validos = validos + 1;
                    suma_huesped = suma_huesped + noches;
                    suma_general = suma_general + noches;

                    //Actualización de mayor y menor noches reservadas

                    if (noches > mayor) {
                        mayor = noches;
                    }
                    if (noches < menor) {
                        menor = noches;
                    }
                    // Condición en donde si noches <= 14, tarifa normal; si noches > 14, tarifa con descuento

                    if (noches <= 14) {
                        System.out.println("Tarifa normal");
                    } else {
                        System.out.println("Tarifa con descuento por estadía larga");
                    }

                    // Cálculo de la categoría según las noches reservadas

                    categoria = (noches - 1) / 7;

                    switch (categoria) {
                        case 0:
                            nivel_corta = nivel_corta + 1;
                            break;
                        case 1:
                            nivel_media = nivel_media + 1;
                            break;
                        case 2:
                            nivel_larga = nivel_larga + 1;
                            break;
                        default:
                            nivel_prolongada = nivel_prolongada + 1;

                            // Condición en donde si noches > 28, se requiere aprobación de la gerencia

                            if (noches > 28) {
                                System.out.println("Alerta! reserva de larga duración, requiere aprobación");
                                alertas = alertas + 1;
                            } else {
                                System.out.println("Estadía prolongada");
                            }
                            break;
                    }
                }

                System.out.println("Total huésped " + huespedes + ": " + suma_huesped);
                System.out.println("Promedio huésped " + huespedes + ": " + (suma_huesped / 8.0f));
            }

            // Informe final
            if (validos > 0) {
                promedio = (float) suma_general / validos;
            } else {
                promedio = 0;
            }

            System.out.println("---INFORME FINAL----");
            System.out.println("Total procesado: " + total_procesado);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor: " + mayor);
            System.out.println("Menor: " + menor);
            System.out.println("Corta: " + nivel_corta + " | Media: " + nivel_media);
            System.out.println("Larga: " + nivel_larga + " | Prolongada: " + nivel_prolongada);
            System.out.println("Alertas de aprobación: " + alertas);

            // Clasificación final según el promedio
            if (promedio <= 7) {
                System.out.println("Clasificación final: CORTA");
            } else if (promedio <= 14) {
                System.out.println("Clasificación final: MEDIA");
            } else if (promedio <= 21) {
                System.out.println("Clasificación final: LARGA");
            } else {
                System.out.println("Clasificación final: PROLONGADA");
            }

            System.out.println("¿Desea hacer otro proceso? (Si/No)");
            repetir = sc.next();

        } while (repetir.equalsIgnoreCase("Si"));

        System.out.println("Programa finalizado");
        sc.close();
    }
}