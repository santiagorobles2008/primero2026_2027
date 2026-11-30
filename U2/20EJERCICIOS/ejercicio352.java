import java.util.Scanner;

public class ejercicio352 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int REGISTROS = 8;
        final int MIN = 0;
        final int MAX = 30;
        char repetir;

        do {                                            

            System.out.print("Cantidad de lectores a procesar: ");
            int n = sc.nextInt();
            while (n <= 0) {                            // MIENTRAS: valida n
                System.out.print("Error: debe ser mayor que 0. Intente de nuevo: ");
                n = sc.nextInt();
            }

            // CONTADORES GENERALES
            int validos = 0;
            int rechazados = 0;
            int sumaGeneral = 0;
            int excesoGeneral = 0;
            int contadorSin = 0;
            int contadorBajo = 0;
            int contadorMedio = 0;
            int contadorAlto = 0;
            int contadorCritico = 0;
            int mayorGeneral = MIN;
            int menorGeneral = MAX;

            for (int lector = 1; lector <= n; lector++) {   

                // CONTADORES PARCIALES
                int sumaLibros = 0;
                int validosLibros = 0;
                int rechazadosLibros = 0;
                int excesoLibros = 0;
                int mayorLibros = MIN;
                int menorLibros = MAX;

                System.out.println("\n--- Lector " + lector + " ---");

                for (int reg = 1; reg <= REGISTROS; reg++) {  
                    // for interno: 8 registros
                    System.out.print("Lector " + lector + " | Registro " + reg + " (0-30): ");
                    int libros = sc.nextInt();

                    while (libros < MIN || libros > MAX) {   
                         // while para dato fuera de rango
                        rechazadosLibros++;
                        System.out.print("Dato inválido (" + libros + "). Debe estar entre 0 y 30. Ingrese de nuevo: ");
                        libros = sc.nextInt();
                    }

                    validosLibros++;
                    sumaLibros += libros;

                    if (libros > mayorLibros) {               
                        mayorLibros = libros;
                    }
                    if (libros < menorLibros) {              
                        menorLibros = libros;
                    }

                    if (libros == MAX) {                     
                        System.out.println("  Aviso: tope máximo de 30 libros alcanzado.");
                    }

                    if (libros > 15) {                        
                        excesoLibros++;
                    } else {
                        // préstamo normal, no requiere contador
                    }

                    String clasif;
                    if (libros == 0) {                       
                        clasif = "Sin préstamo";
                        contadorSin++;
                    } else if (libros <= 5) {
                        clasif = "Bajo";
                        contadorBajo++;
                    } else if (libros <= 15) {
                        clasif = "Medio";
                        contadorMedio++;
                    } else {
                        if (libros <= 25) {                   
                            clasif = "Alto";
                            contadorAlto++;
                        } else {
                            clasif = "Crítico";
                            contadorCritico++;
                        }
                    }
                    System.out.println("  -> Clasificación: " + clasif);
                }

                double promedioLibros = (double) sumaLibros / validosLibros;
                System.out.println("Resultados parciales lector " + lector + ":");
                System.out.printf("  Suma: %d | Promedio: %.2f | Mayor: %d | Menor: %d | Rechazados: %d | En exceso: %d%n",
                        sumaLibros, promedioLibros, mayorLibros, menorLibros, rechazadosLibros, excesoLibros);

                // Parciales a  generales
                sumaGeneral += sumaLibros;
                validos += validosLibros;
                rechazados += rechazadosLibros;
                excesoGeneral += excesoLibros;
                if (mayorLibros > mayorGeneral) {
                    mayorGeneral = mayorLibros;
                }
                if (menorLibros < menorGeneral) {
                    menorGeneral = menorLibros;
                }
            }

            double promedio = (double) sumaGeneral / validos;

            String clasificacionFinal;
            if (promedio == 0) {
                clasificacionFinal = "Sin actividad";
            } else if (promedio <= 5) {
                clasificacionFinal = "Bajo";
            } else if (promedio <= 15) {
                clasificacionFinal = "Medio";
            } else {
                if (promedio <= 25) {
                    clasificacionFinal = "Alto";
                } else {
                    clasificacionFinal = "Crítico";
                }
            }

            System.out.println("\n========== INFORME GENERAL ==========");
            System.out.println("Total procesado (válidos + rechazados): " + (validos + rechazados));
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Total de libros prestados: " + sumaGeneral);
            System.out.printf("Promedio: %.2f%n", promedio);
            System.out.println("Mayor valor: " + mayorGeneral);
            System.out.println("Menor valor: " + menorGeneral);
            System.out.println("Registros en exceso (>15): " + excesoGeneral);
            System.out.println("Sin préstamo: " + contadorSin + " | Bajo: " + contadorBajo
                    + " | Medio: " + contadorMedio + " | Alto: " + contadorAlto
                    + " | Crítico: " + contadorCritico);
            System.out.println("Clasificación final: " + clasificacionFinal);

            if (validos == n * REGISTROS) {
                System.out.println("Verificación: parciales = generales ");
            } else {
                System.out.println("Verificación: inconsistencia ");
            }

            System.out.print("\n¿Desea procesar otro lote? (S/N): ");
            repetir = Character.toUpperCase(sc.next().charAt(0));

        } while (repetir == 'S');

        System.out.println("Programa finalizado.");
        sc.close();
    }
}
