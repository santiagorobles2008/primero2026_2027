import java.util.Scanner;

public class ejercicio353 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // DECLARAMOS VARIABLES
        int cantidad_medidores;
        int medidores;
        int registro;
        int consumo;
        int validos;
        int rechazados;
        int total_procesado;
        int categoria;
        float suma_general;
        float suma_medidor;
        float promedio;
        float mayor;
        float menor;
        int consumo_bajo;
        int consumo_medio;
        int consumo_alto;
        int consumo_critico;
        int alertas;
        String repetir;

        do {
            suma_general = 0;
            validos = 0;
            rechazados = 0;
            total_procesado = 0;
            consumo_bajo = 0;
            consumo_medio = 0;
            consumo_alto = 0;
            consumo_critico = 0;
            alertas = 0;
            mayor = 0;
            menor = 1001;

            System.out.println("¿Cuántos medidores va a procesar?");
            cantidad_medidores = sc.nextInt();

            // Validación de la cantidad de medidores

            while (cantidad_medidores < 1) {
                System.out.println("Debe ser al menos 1 intente de nuevo:");
                cantidad_medidores = sc.nextInt();
            }
            // Bucle para procesar cada medidor

            for (medidores = 1; medidores <= cantidad_medidores; medidores++) {
                suma_medidor = 0;
                System.out.println("Medidor " + medidores);

                for (registro = 1; registro <= 8; registro++) {
                    System.out.println("Registro " + registro + " (kWh):");
                    consumo = sc.nextInt();
                    total_procesado = total_procesado + 1;

                    // Validación
                    while (consumo < 1 || consumo > 1000) {
                        System.out.println("Dato inválido. Debe estar entre 1 y 1000.");
                        rechazados = rechazados + 1;
                        total_procesado = total_procesado + 1;
                        consumo = sc.nextInt();
                    }


                    validos = validos + 1;
                    suma_medidor = suma_medidor + consumo;
                    suma_general = suma_general + consumo;

                    if (consumo > mayor) {
                        mayor = consumo;
                    }
                    if (consumo < menor) {
                        menor = consumo;
                    }

                    // Clasificación del consumo
                    if (consumo <= 500) {
                        System.out.println("El consumo es normal");
                    } else {
                        System.out.println("El consumo es elevado");
                    }
                    categoria = (consumo - 1) / 250;

                    switch (categoria) {
                        case 0:
                            consumo_bajo = consumo_bajo + 1;
                            break;
                        case 1:
                            consumo_medio = consumo_medio + 1;
                            break;
                        case 2:
                            consumo_alto = consumo_alto + 1;
                            break;
                        default:
                            consumo_critico = consumo_critico + 1;

                            if (consumo > 900) {
                                System.out.println("Alerta! existe una posible sobrecarga");
                                alertas = alertas + 1;
                            } else {
                                System.out.println("El consumo crítico está moderado");
                            }
                            break;
                    }
                }

                System.out.println("Total medidor " + medidores + ": " + suma_medidor);
                System.out.println("Promedio medidor " + medidores + ": " + (suma_medidor / 8));
            }

            // Cálculo del promedio general
            if (validos > 0) {
                promedio = suma_general / validos;
            } else {
                promedio = 0;
            }

            // Informe final

            System.out.println("INFORME FINAL");
            System.out.println("Total procesado: " + total_procesado);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor: " + mayor);
            System.out.println("Menor: " + menor);
            System.out.println("Bajo: " + consumo_bajo + " | Medio: " + consumo_medio);
            System.out.println("Alto: " + consumo_alto + " | Crítico: " + consumo_critico);
            System.out.println("Alertas de sobrecarga: " + alertas);

            // Clasificación final según el promedio
            if (promedio <= 250) {
                System.out.println("Clasificación final: BAJO");
            } else if (promedio <= 500) {
                System.out.println("Clasificación final: MEDIO");
            } else if (promedio <= 750) {
                System.out.println("Clasificación final: ALTO");
            } else {
                System.out.println("Clasificación final: CRÍTICO");
            }

            System.out.println("¿Desea repetir? (Si/No)");
            repetir = sc.next();

        } while (repetir.equalsIgnoreCase("Si"));

        sc.close();
    }
}