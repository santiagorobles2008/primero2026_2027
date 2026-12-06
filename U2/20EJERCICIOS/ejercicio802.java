import java.util.Scanner;

public class ejercicio802 {

    //FUNCION QUE LEE UN NUMERO, SI EL USUARIO ESCRIBE OTRA COSA DEVUELVE -1, LO QUE ES INVALIDO EN TODOS LOS RANGOS
    public int leerNumero(Scanner sc) {
        int numero = -1;
        if (sc.hasNextInt()) {
            numero = sc.nextInt();
        } else {
            sc.next();
        }
        return numero;
    }

    //FUNCION PARA CLASIFICAR SEGUN EL PROMEDIO DEL LECTOR
    public String clasificar(float promedio) {
        String texto;
        if (promedio == 0) {
            texto = "Sin actividad";
        } else if (promedio <= 5) {
            texto = "Bajo";
        } else if (promedio <= 15) {
            texto = "Medio";
        } else if (promedio <= 25) {
            texto = "Alto";
        } else {
            texto = "Crítico";
        }
        return texto;
    }

    //FUNCION PARA EL PORCENTAJE SIN DIVISION ENTRE 0
    public float porcentaje(int parte, int base) {
        float resultado = 0.0f;
        if (base > 0) {
            resultado = parte * 100.0f / base;
        }
        return resultado;
    }

    //FUNCION PRINCIPAL

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ejercicio802 biblioteca = new ejercicio802();

        // DECLARAMOS VARIABLES
        int opcion = 0;
        int lectores = 0;
        int libros = 0;
        int validos = 0;
        int rechazados = 0;
        int total = 0;
        int suma_general = 0;
        int mayor = 0;
        int menor = 0;
        int exceso_general = 0;
        int maximos = 0;
        int sin = 0;
        int bajo = 0;
        int medio = 0;
        int alto = 0;
        int critico = 0;
        int suma_partes = 0;
        int suma_grupo = 0;
        int rechazados_grupo = 0;
        int exceso_grupo = 0;
        int mayor_grupo = 0;
        int menor_grupo = 0;
        int lector_mayor = 0;
        int suma_lector_mayor = 0;
        int lector_menor = 0;
        int suma_lector_menor = 0;
        float promedio = 0.0f;
        float promedio_grupo = 0.0f;
        boolean hay_datos = false;
        boolean mostrar = false;
        boolean salir = false;
        String confirmar = "";

        //CICLO DO PARA EL MENU
        do {
            mostrar = false;
            System.out.println("---- MENÚ BIBLIOTECA ----");
            System.out.println("1. Procesar un nuevo lote de lectores");
            System.out.println("2. Consultar el informe general");
            System.out.println("3. Finalizar");
            opcion = biblioteca.leerNumero(sc);

            //SE VALIDA QUE LAS OPCIONES INGRESADAS POR EL USUARIO SEAN VALIDAS

            while (opcion < 1 || opcion > 3) {
                System.out.println("Dato inválido. Debe estar entre 1 y 3.");
                opcion = biblioteca.leerNumero(sc);
            }

            //SWITCH PARA LA OPCION ELEGIDA

            switch (opcion) {
                case 1:
                    // Reinicio de acumuladores y contadores
                    suma_general = 0;
                    validos = 0;
                    rechazados = 0;
                    total = 0;
                    exceso_general = 0;
                    maximos = 0;
                    suma_partes = 0;
                    sin = 0;
                    bajo = 0;
                    medio = 0;
                    alto = 0;
                    critico = 0;
                    mayor = 0;
                    menor = 31;

                    System.out.println("¿Cuántos lectores va a procesar? (1 a 10)");
                    lectores = biblioteca.leerNumero(sc);

                    //VALIDA QUE LOS DATOS INGRESADOS SEAN CORRECTOS
                    while (lectores < 1 || lectores > 10) {
                        System.out.println("Dato inválido. Debe estar entre 1 y 10.");
                        lectores = biblioteca.leerNumero(sc);
                    }

                    // CICLO QUE RECORRE A LOS LECTORES
                    for (int g = 1; g <= lectores; g++) {
                        suma_grupo = 0;
                        rechazados_grupo = 0;
                        exceso_grupo = 0;
                        mayor_grupo = 0;
                        menor_grupo = 31;
                        System.out.println("--- Lector " + g + " ---");

                        //CICLO QUE RECORRE LOS REGISTROS
                        for (int r = 1; r <= 8; r++) {
                            System.out.println("Lector " + g + " | Registro " + r + " (libros prestados, 0-30):");
                            libros = biblioteca.leerNumero(sc);
                            total = total + 1;

                            // VALIDA QUE LOS LIBROS ESTEN DENTRO DEL RANGO CORRECTO
                            while (libros < 0 || libros > 30) {
                                System.out.println("Dato inválido. Debe estar entre 0 y 30.");
                                rechazados = rechazados + 1;
                                rechazados_grupo = rechazados_grupo + 1;
                                total = total + 1;
                                libros = biblioteca.leerNumero(sc);
                            }

                            validos = validos + 1;
                            suma_general = suma_general + libros;
                            suma_grupo = suma_grupo + libros;

                            //ACTUALIZACION DEL VALOR MAYOR Y MENOR
                            if (libros > mayor) {
                                mayor = libros;
                            }
                            if (libros < menor) {
                                menor = libros;
                            }
                            if (libros > mayor_grupo) {
                                mayor_grupo = libros;
                            }
                            if (libros < menor_grupo) {
                                menor_grupo = libros;
                            }

                            //IF PARA CUANDO LOS LIBROS ESTEN EN EXCESO

                            if (libros > 15) {
                                exceso_general = exceso_general + 1;
                                exceso_grupo = exceso_grupo + 1;
                                System.out.println("Préstamo en exceso");
                            } else {
                                System.out.println("Préstamo normal");
                            }

                            // CLASIFICACION EN EL REGISTRO SEGUN LOS LIBROS PRESTADOS
                            if (libros == 0) {
                                sin = sin + 1;
                            } else if (libros <= 5) {
                                bajo = bajo + 1;
                            } else if (libros <= 15) {
                                medio = medio + 1;
                            } else if (libros <= 25) {
                                alto = alto + 1;
                            } else {
                                critico = critico + 1;

                                //DEPENDE DEL VALOR Y DEL ESTADO DEL LECTOR
                                if (libros == 30) {
                                    maximos = maximos + 1;
                                    System.out.println("Alerta! máximo de 30 libros alcanzado");
                                } else if (exceso_grupo >= 3) {
                                    System.out.println("Alerta! lector con exceso reiterado");
                                } else {
                                    System.out.println("Nivel crítico moderado");
                                }
                            }
                        }

                        // INFORME PARCIAL POR LECTOR
                        promedio_grupo = (float) suma_grupo / 8;
                        System.out.println("--- Informe parcial lector " + g + " ---");
                        System.out.println("Total: " + suma_grupo + " | Promedio: " + promedio_grupo + " | Rechazados: " + rechazados_grupo);
                        System.out.println("Mayor: " + mayor_grupo + " | Menor: " + menor_grupo + " | En exceso: " + exceso_grupo);
                        System.out.println("Clasificación del lector: " + biblioteca.clasificar(promedio_grupo));

                        //COMPARACION ENTRE LECTORES
                        suma_partes = suma_partes + suma_grupo;
                        if (g == 1 || suma_grupo > suma_lector_mayor) {
                            lector_mayor = g;
                            suma_lector_mayor = suma_grupo;
                        }
                        if (g == 1 || suma_grupo < suma_lector_menor) {
                            lector_menor = g;
                            suma_lector_menor = suma_grupo;
                        }
                    }

                    hay_datos = true;
                    mostrar = true;
                    break;

                // EN CASO DE QUE NO SE HAYA INGRESADO LOS DATOS
                case 2:
                    if (hay_datos) {
                        mostrar = true;
                    } else {
                        System.out.println("Aún no hay resultados. Procese un lote con la opción 1.");
                    }
                    break;

                default:
                    System.out.println("¿Seguro que desea finalizar? (Si/No)");
                    confirmar = sc.next();
                    if (confirmar.equalsIgnoreCase("Si")) {
                        salir = true;
                    }
                    break;
            }

            // SE PRESENTA EL INFORME GENERAL AL USUARIO
            if (mostrar) {
                if (validos > 0) {
                    promedio = (float) suma_general / validos;
                } else {
                    promedio = 0;
                }

                System.out.println("---- INFORME GENERAL ----");
                System.out.println("Lectores: " + lectores + " | Total procesado: " + total);
                System.out.println("Registros válidos: " + validos + " | Rechazados: " + rechazados);
                System.out.println("Total de libros: " + suma_general + " | Promedio: " + promedio);
                System.out.println("Mayor: " + mayor + " | Menor: " + menor);
                System.out.println("Registros en exceso (>15): " + exceso_general + " | Con el máximo (30): " + maximos);
                System.out.println("Sin préstamo: " + sin + " (" + biblioteca.porcentaje(sin, validos) + "%)");
                System.out.println("Bajo: " + bajo + " (" + biblioteca.porcentaje(bajo, validos) + "%)");
                System.out.println("Medio: " + medio + " (" + biblioteca.porcentaje(medio, validos) + "%)");
                System.out.println("Alto: " + alto + " (" + biblioteca.porcentaje(alto, validos) + "%)");
                System.out.println("Crítico: " + critico + " (" + biblioteca.porcentaje(critico, validos) + "%)");
                System.out.println("Rechazados sobre el total procesado: " + biblioteca.porcentaje(rechazados, total) + "%");
                System.out.println("Clasificación final: " + biblioteca.clasificar(promedio));
                System.out.println("Lector con más libros: " + lector_mayor + " (" + suma_lector_mayor + ")");
                System.out.println("Lector con menos libros: " + lector_menor + " (" + suma_lector_menor + ")");
                if (suma_partes == suma_general && validos == lectores * 8) {
                    System.out.println("Verificación: parciales = generales");
                } else {
                    System.out.println("Verificación: inconsistencia");
                }
            }
        } while (!salir);

        System.out.println("Programa finalizado");
        sc.close();
    }
}