import java.util.Scanner;

public class ejercicio354 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // DECLARAMOS VARIABLES
        int cantidad_pacientes;
        int pacientes;
        int registro;
        int prioridad;
        int validos;
        int rechazados;
        int total_procesado;
        int categoria;
        int suma_general;
        int suma_paciente;
        int mayor;
        int menor;
        float promedio;
        int nivel_bajo;
        int nivel_medio;
        int nivel_alto;
        int nivel_critico;
        int alertas;
        String repetir;

        // Bucle principal para repetir el proceso

        do {
            suma_general = 0;
            validos = 0;
            rechazados = 0;
            total_procesado = 0;
            nivel_bajo = 0;
            nivel_medio = 0;
            nivel_alto = 0;
            nivel_critico = 0;
            alertas = 0;
            mayor = 0;
            menor = 101;

            System.out.println("¿Cuántos pacientes va a procesar?");
            cantidad_pacientes = sc.nextInt();

            // Validación de la cantidad de pacientes

            while (cantidad_pacientes < 1) {
                System.out.println("Debe ser al menos 1. Intente de nuevo:");
                cantidad_pacientes = sc.nextInt();
            }

            // Bucle para procesar cada paciente

            for (pacientes = 1; pacientes <= cantidad_pacientes; pacientes++) {
                suma_paciente = 0;
                System.out.println("Paciente " + pacientes);

                for (registro = 1; registro <= 8; registro++) {
                    System.out.println("Registro " + registro + " (puntos de prioridad):");
                    prioridad = sc.nextInt();
                    total_procesado = total_procesado + 1;

                    // Validación
                    while (prioridad < 1 || prioridad > 100) {
                        System.out.println("Dato inválido. Debe estar entre 1 y 100.");
                        rechazados = rechazados + 1;
                        total_procesado = total_procesado + 1;
                        prioridad = sc.nextInt();
                    }

                    // Acumulación de datos válidos

                    validos = validos + 1;
                    suma_paciente = suma_paciente + prioridad;
                    suma_general = suma_general + prioridad;

                    // Actualización de mayor y menor prioridad

                    if (prioridad > mayor) {
                        mayor = prioridad;
                    }
                    if (prioridad < menor) {
                        menor = prioridad;
                    }

                    if (prioridad <= 50) {
                        System.out.println("La atención es programable");
                    } else {
                        System.out.println("La atención es prioritaria");

                    }

                    // Cálculo de la categoría según la prioridad
                    categoria = (prioridad - 1) / 25;

                    // Clasificación del consumo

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
                            nivel_critico = nivel_critico + 1;

                            if (prioridad > 90) {
                                System.out.println("Alerta! requiere atención inmediata");
                                alertas = alertas + 1;
                            } else {
                                System.out.println("Nivel crítico, atención en observación");
                            }
                            break;
                    }
                }

                System.out.println("Total paciente " + pacientes + ": " + suma_paciente);
                System.out.println("Promedio paciente " + pacientes + ": " + (suma_paciente / 8.0f));
            }

            // Informe final
            if (validos > 0) {
                promedio = (float) suma_general / validos;
            } else {
                promedio = 0;
            }

            //Informe final

            System.out.println("------INFORME FINAL-------");
            System.out.println("Total procesado: " + total_procesado);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor: " + mayor);
            System.out.println("Menor: " + menor);
            System.out.println("Bajo: " + nivel_bajo + " | Medio: " + nivel_medio);
            System.out.println("Alto: " + nivel_alto + " | Crítico: " + nivel_critico);
            System.out.println("Alertas de atención inmediata: " + alertas);

            // Clasificación final según el promedio
            if (promedio <= 25) {
                System.out.println("Clasificación final: BAJO");
            } else if (promedio <= 50) {
                System.out.println("Clasificación final: MEDIO");
            } else if (promedio <= 75) {
                System.out.println("Clasificación final: ALTO");
            } else {
                System.out.println("Clasificación final: CRÍTICO");
            }

            System.out.println("¿Desea repetir? (S/N)");
            repetir = sc.next();

        } while (repetir.equalsIgnoreCase("S"));

        sc.close();
    }
}