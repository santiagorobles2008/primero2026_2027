import java.util.Scanner;

public class ejercicio361 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // DECLARAMOS VARIABLES
        int cantidad_estudiantes;
        int estudiantes;
        int registro;
        int nota;
        int validos;
        int rechazados;
        int total_procesado;
        int categoria;
        int suma_general;
        int suma_estudiante;
        int mayor;
        int menor;
        float promedio;
        int nivel_insuficiente;
        int nivel_regular;
        int nivel_bueno;
        int nivel_excelente;
        int honores;
        String repetir;

        // Bucle principal

        do {
            suma_general = 0;
            validos = 0;
            rechazados = 0;
            total_procesado = 0;
            nivel_insuficiente = 0;
            nivel_regular = 0;
            nivel_bueno = 0;
            nivel_excelente = 0;
            honores = 0;
            mayor = 0;
            menor = 101;


            System.out.println("¿Cuántos estudiantes se va a procesar?");
            cantidad_estudiantes = sc.nextInt();

            // Validación de la cantidad de estudiantes

            while (cantidad_estudiantes < 1) {
                System.out.println("Debe ser al menos 1. Intente de nuevo:");
                cantidad_estudiantes = sc.nextInt();
            }


            // Bucle para procesar cada estudiante

            for (estudiantes = 1; estudiantes <= cantidad_estudiantes; estudiantes++) {
                suma_estudiante = 0;
                System.out.println("Estudiante " + estudiantes);


                // Bucle para procesar cada registro del estudiante (grupos de 10)

                for (registro = 1; registro <= 10; registro++) {
                    System.out.println("Registro " + registro + " (promedio en puntos):");
                    nota = sc.nextInt();
                    total_procesado = total_procesado + 1;

                    // Validación

                    while (nota < 0 || nota > 100) {
                        System.out.println("Dato inválido. Debe estar entre 0 y 100.");
                        rechazados = rechazados + 1;
                        total_procesado = total_procesado + 1;
                        nota = sc.nextInt();
                    }

                    // Acumulación de datos válidos

                    validos = validos + 1;
                    suma_estudiante = suma_estudiante + nota;
                    suma_general = suma_general + nota;

                    // Actualización de mayor y menor nota

                    if (nota > mayor) {
                        mayor = nota;
                    }
                    if (nota < menor) {
                        menor = nota;
                    }

                    // Condición doble: menos de 60 puntos, reprobado; desde 60, aprobado

                    if (nota < 60) {
                        System.out.println("Reprobado");
                    } else {
                        System.out.println("Aprobado");
                    }

                    // Cálculo de la categoría: la nota dividida entre 10

                    categoria = nota / 10;

                

                    switch (categoria) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                            nivel_insuficiente = nivel_insuficiente + 1;
                            break;
                        case 4:
                        case 5:
                        case 6:
                            nivel_regular = nivel_regular + 1;
                            break;
                        case 7:
                        case 8:
                            nivel_bueno = nivel_bueno + 1;
                            break;
                        default:
                            nivel_excelente = nivel_excelente + 1;
                            // Condición anidada
                            if (nota > 95) {
                                System.out.println("Alerta! promedio de honor, candidato a beca");
                                honores = honores + 1;
                            } else {
                                System.out.println("Rendimiento excelente");
                            }
                            break;
                    }
                }

                System.out.println("Total estudiante " + estudiantes + ": " + suma_estudiante);
                System.out.println("Promedio estudiante " + estudiantes + ": " + (suma_estudiante / 10.0f));
            }

            // Informe final
            if (validos > 0) {
                promedio = (float) suma_general / validos;
            } else {
                promedio = 0;
            }

            System.out.println("-----INFORME FINAL-----");
            System.out.println("Total procesado: " + total_procesado);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor: " + mayor);
            System.out.println("Menor: " + menor);
            System.out.println("Insuficiente: " + nivel_insuficiente + " | Regular: " + nivel_regular);
            System.out.println("Bueno: " + nivel_bueno + " | Excelente: " + nivel_excelente);
            System.out.println("Promedios de honor: " + honores);

            // Clasificación final según el promedio
            if (promedio < 40) {
                System.out.println("Clasificación final: INSUFICIENTE");
            } else if (promedio < 70) {
                System.out.println("Clasificación final: REGULAR");
            } else if (promedio < 90) {
                System.out.println("Clasificación final: BUENO");
            } else {
                System.out.println("Clasificación final: EXCELENTE");
            }

            System.out.println("¿Desea repetir? (Si/No)");
            repetir = sc.next();

        } while (repetir.equalsIgnoreCase("Si"));

        System.out.println("Programa finalizado");
        sc.close();

        
    }
}