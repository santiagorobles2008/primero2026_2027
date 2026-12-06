import java.util.Scanner;

public class ejercicio360 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // DECLARAMOS VARIABLES
        int cantidad_repartidores;
        int repartidores;
        int registro;
        int entregas;
        int validos;
        int rechazados;
        int total_procesado;
        int categoria;
        int suma_general;
        int suma_repartidor;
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
            menor = 501;

            System.out.println("¿Cuántos repartidores va a ingresar?");
            cantidad_repartidores = sc.nextInt();

            // Validación de la cantidad de repartidores

            while (cantidad_repartidores < 1) {
                System.out.println("Debe ser al menos 1. Intente de nuevo:");
                cantidad_repartidores = sc.nextInt();
            }

            // Bucle para procesar cada repartidor

            for (repartidores = 1; repartidores <= cantidad_repartidores; repartidores++) {
                suma_repartidor = 0;
                System.out.println("Repartidor " + repartidores);

                // Bucle para procesar cada registro del repartidor

                for (registro = 1; registro <= 8; registro++) {
                    System.out.println("Registro " + registro + " (entregas realizadas en paquetes):");
                    entregas = sc.nextInt();
                    total_procesado = total_procesado + 1;

                    // Validación
                    while (entregas < 0 || entregas > 500) {
                        System.out.println("Dato inválido. Debe estar entre 0 y 500.");
                        rechazados = rechazados + 1;
                        total_procesado = total_procesado + 1;
                        entregas = sc.nextInt();
                    }

                    // Acumulación de datos válidos

                    validos = validos + 1;
                    suma_repartidor = suma_repartidor + entregas;
                    suma_general = suma_general + entregas;

                    // Actualización de mayor y menor cantidad de entregas

                    if (entregas > mayor) {
                        mayor = entregas;
                    }
                    if (entregas < menor) {
                        menor = entregas;
                    }

                    // Condición doble: menos de 200 paquetes, meta no cumplida; desde 200, meta cumplida

                    if (entregas < 200) {
                        System.out.println("Meta no cumplida");
                    } else {
                        System.out.println("Meta cumplida");
                    }

                    // Cálculo de la categoría según las entregas realizadas

                    categoria = entregas / 100;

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
                            if (entregas > 450) {
                                System.out.println("Alerta! entregas récord, revisar capacidad de reparto");
                                alertas = alertas + 1;
                            } else {
                                System.out.println("Desempeño sobresaliente");
                            }
                            break;
                    }
                }

                System.out.println("Total repartidor " + repartidores + ": " + suma_repartidor);
                System.out.println("Promedio repartidor " + repartidores + ": " + (suma_repartidor / 8.0f));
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
            System.out.println("Bajo: " + nivel_bajo + " | Medio: " + nivel_medio);
            System.out.println("Alto: " + nivel_alto + " | Sobresaliente: " + nivel_sobresaliente);
            System.out.println("Alertas de capacidad: " + alertas);

            // Clasificación final según el promedio
            if (promedio < 100) {
                System.out.println("Clasificación final: BAJO");
            } else if (promedio < 200) {
                System.out.println("Clasificación final: MEDIO");
            } else if (promedio < 300) {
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