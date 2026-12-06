import java.util.Scanner;

public class ejercicio355 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // DECLARAMOS VARIABLES
        int cantidad_participantes;
        int participantes;
        int registro;
        int puntos;
        int validos;
        int rechazados;
        int total_procesado;
        int categoria;
        int suma_general;
        int suma_participante;
        int mayor;
        int menor;
        float promedio;
        int nivel_bajo;
        int nivel_medio;
        int nivel_alto;
        int nivel_sobresaliente;
        int elites;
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
            elites = 0;
            mayor = 0;
            menor = 501;

            System.out.println("¿Cuántos participantes va a procesar?");
            cantidad_participantes = sc.nextInt();

            // Validación de la cantidad de participantes

            while (cantidad_participantes < 1) {
                System.out.println("Debe ser al menos 1. Intente de nuevo:");
                cantidad_participantes = sc.nextInt();
            }

            // Bucle para procesar cada participante

            for (participantes = 1; participantes <= cantidad_participantes; participantes++) {
                suma_participante = 0;
                System.out.println("Participante " + participantes);

                // Bucle para procesar cada registro del participante
                for (registro = 1; registro <= 8; registro++) {
                    System.out.println("Registro " + registro + " (puntos):");
                    puntos = sc.nextInt();
                    total_procesado = total_procesado + 1;

                    // Validación
                    while (puntos < 0 || puntos > 500) {
                        System.out.println("Dato inválido. Debe estar entre 0 y 500.");
                        rechazados = rechazados + 1;
                        total_procesado = total_procesado + 1;
                        puntos = sc.nextInt();
                    }

                    // Acumulación de datos válidos
                    validos = validos + 1;
                    suma_participante = suma_participante + puntos;
                    suma_general = suma_general + puntos;

                    // Actualización de mayor y menor prioridad
                    if (puntos > mayor) {
                        mayor = puntos;
                    }
                    if (puntos < menor) {
                        menor = puntos;
                    }

                    if (puntos < 250) {
                        System.out.println("No clasifica a la siguiente ronda");
                    } else {
                        System.out.println("Clasifica a la siguiente ronda");
                    }

                    // Cálculo de la categoría según los puntos
                    categoria = puntos / 125;

                    // Clasificación del nivel según la categoría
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

                            // Verificación de puntuación de élite
                            if (puntos > 450) {
                                System.out.println("Alerta! puntuación de élite, posible récord");
                                elites = elites + 1;
                            } else {
                                System.out.println("Desempeño sobresaliente");
                            }
                            break;
                    }
                }

                System.out.println("Total participante " + participantes + ": " + suma_participante);
                System.out.println("Promedio participante " + participantes + ": " + (suma_participante / 8.0f));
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
            System.out.println("Bajo: " + nivel_bajo + " | Medio: " + nivel_medio);
            System.out.println("Alto: " + nivel_alto + " | Sobresaliente: " + nivel_sobresaliente);
            System.out.println("Puntuaciones de élite: " + elites);

            // Clasificación final según el promedio
            if (promedio < 125) {
                System.out.println("Clasificación final: BAJO");
            } else if (promedio < 250) {
                System.out.println("Clasificación final: MEDIO");
            } else if (promedio < 375) {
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