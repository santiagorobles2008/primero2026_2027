import java.util.Scanner;

public class ejercicio359 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // DECLARAMOS VARIABLES
        int cantidad_participantes;
        int participantes;
        int registro;
        int nivel;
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
            menor = 101;

            // Solicitar al usuario la cantidad de participantes a procesar

            System.out.println("Ingrese la cantidad de participantes que desea procesar");
            cantidad_participantes = sc.nextInt();

            // Validación de la cantidad de participantes

            while (cantidad_participantes < 1) {
                System.out.println("Debe ser al menos 1 intente de nuevo:");
                cantidad_participantes = sc.nextInt();

                // Bucle para procesar cada participante
            }

            for (participantes = 1; participantes <= cantidad_participantes; participantes++) {
                suma_participante = 0;
                System.out.println("Participante " + participantes);

                // Bucle para procesar cada registro del participante

                for (registro = 1; registro <= 8; registro++) {
                    System.out.println("Registro " + registro + " (nivel alcanzado en puntos):");
                    nivel = sc.nextInt();
                    total_procesado = total_procesado + 1;

                    // Validación
                    while (nivel < 0 || nivel > 100) {
                        System.out.println("Dato inválido. Debe estar entre 0 y 100.");
                        rechazados = rechazados + 1;
                        total_procesado = total_procesado + 1;
                        nivel = sc.nextInt();
                    }

                    // Acumulación de datos válidos

                    validos = validos + 1;
                    suma_participante = suma_participante + nivel;
                    suma_general = suma_general + nivel;

                    // Comparación para determinar el mayor y menor nivel alcanzado

                    if (nivel > mayor) {
                        mayor = nivel;
                    }
                    if (nivel < menor) {
                        menor = nivel;
                    }

                    if (nivel < 50) {
                        System.out.println("Nivel no aprobado");
                    } else {
                        System.out.println("Nivel aprobado");
                    }
                    // Cálculo de la categoría según el nivel alcanzado

                    categoria = nivel / 25;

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
                            nivel_sobresaliente = nivel_sobresaliente + 1;
                            // Condición anidada
                            if (nivel > 90) {
                                System.out.println("Alerta! nivel de excelencia, candidato a reconocimiento");
                                alertas = alertas + 1;
                            } else {
                                System.out.println("Nivel sobresaliente");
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

            System.out.println("-----INFORME FINAL-------");
            System.out.println("Total procesado: " + total_procesado);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor: " + mayor);
            System.out.println("Menor: " + menor);
            System.out.println("Bajo: " + nivel_bajo + " | Medio: " + nivel_medio);
            System.out.println("Alto: " + nivel_alto + " | Sobresaliente: " + nivel_sobresaliente);
            System.out.println("Alertas de excelencia: " + alertas);

            // Clasificación final según el promedio

            if (promedio < 25) {
                System.out.println("Clasificación final: BAJO");
            } else if (promedio < 50) {
                System.out.println("Clasificación final: MEDIO");
            } else if (promedio < 75) {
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