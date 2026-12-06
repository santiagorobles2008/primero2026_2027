import java.util.Scanner;

public class ejercicio357 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // DECLARAMOS VARIABLES
        int cantidad_trabajadores;
        int trabajadores;
        int registro;
        int horas;
        int validos;
        int rechazados;
        int total_procesado;
        int categoria;
        int suma_general;
        int suma_trabajador;
        int mayor;
        int menor;
        float promedio;
        int nivel_baja;
        int nivel_media;
        int nivel_alta;
        int nivel_sobresaliente;
        int alertas;
        String repetir;

        // Bucle principal para repetir el proceso

        do {
            suma_general = 0;
            validos = 0;
            rechazados = 0;
            total_procesado = 0;
            nivel_baja = 0;
            nivel_media = 0;
            nivel_alta = 0;
            nivel_sobresaliente = 0;
            alertas = 0;
            mayor = 0;
            menor = 241;

            System.out.println("¿Cuántos trabajadores va a procesar?");
            cantidad_trabajadores = sc.nextInt();

            // Validación de la cantidad de trabajadores ingresados

            while (cantidad_trabajadores < 1) {
                System.out.println("Debe ser al menos 1. Intente de nuevo:");
                cantidad_trabajadores = sc.nextInt();
            }

            // Bucle para procesar cada trabajador ingresado

            for (trabajadores = 1; trabajadores <= cantidad_trabajadores; trabajadores++) {
                suma_trabajador = 0;
                System.out.println("Trabajador " + trabajadores);

                // Bucle para procesar cada registro del trabajador

                for (registro = 1; registro <= 8; registro++) {
                    System.out.println("Registro " + registro + " (horas trabajadas):");
                    horas = sc.nextInt();
                    total_procesado = total_procesado + 1;

                    // Validación
                    while (horas < 0 || horas > 240) {
                        System.out.println("Dato inválido. Debe estar entre 0 y 240.");
                        rechazados = rechazados + 1;
                        total_procesado = total_procesado + 1;
                        horas = sc.nextInt();
                    }

                    // Acumulación de datos válidos

                    validos = validos + 1;
                    suma_trabajador = suma_trabajador + horas;
                    suma_general = suma_general + horas;

                    // Actualización de mayor y menor horas trabajadas

                    if (horas > mayor) {
                        mayor = horas;
                    }
                    if (horas < menor) {
                        menor = horas;
                    }

                    // Condición en donde  si horas < 120, asistencia incompleta; si horas >= 120, asistencia completa

                    if (horas < 120) {
                        System.out.println("Asistencia incompleta");
                    } else {
                        System.out.println("Asistencia completa");
                    }

                    // Cálculo de la categoría según las horas trabajadas

                    categoria = horas / 60;

                    switch (categoria) {
                        case 0:
                            nivel_baja = nivel_baja + 1;
                            break;
                        case 1:
                            nivel_media = nivel_media + 1;
                            break;
                        case 2:
                            nivel_alta = nivel_alta + 1;
                            break;
                        default:
                            nivel_sobresaliente = nivel_sobresaliente +1;
                            // Condición anidada
                            if (horas > 200) {
                                System.out.println("Alerta! exceso horas, revisar horas extra");
                                alertas = alertas + 1;
                            } else {
                                System.out.println("Asistencia sobresaliente");
                            }
                            break;
                    }
                }

                System.out.println("Total trabajador " + trabajadores + ": " + suma_trabajador);
                System.out.println("Promedio trabajador " + trabajadores + ": " + (suma_trabajador / 8.0f));
            }

            // Informe final
            if (validos > 0) {
                promedio = (float) suma_general / validos;
            } else {
                promedio = 0;
            }

            System.out.println("---INFORME FINAL---");
            System.out.println("Total procesado: " + total_procesado);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor: " + mayor);
            System.out.println("Menor: " + menor);
            System.out.println("Baja: " + nivel_baja + " | Media: " + nivel_media);
            System.out.println("Alta: " + nivel_alta + " | Sobresaliente: " + nivel_sobresaliente);
            System.out.println("Alertas de horas extra: " + alertas);

            // Clasificación final según el promedio
            if (promedio < 60) {
                System.out.println("Clasificación final: BAJA");
            } else if (promedio < 120) {
                System.out.println("Clasificación final: MEDIA");
            } else if (promedio < 180) {
                System.out.println("Clasificación final: ALTA");
            } else {
                System.out.println("Clasificación final: SOBRESALIENTE");
            }

            System.out.println("¿Desea hacer otro proceso? (Si/No)");
            repetir = sc.next();

        } while (repetir.equalsIgnoreCase("Si"));

        System.out.println("Programa finalizado");
        sc.close();
    }
}