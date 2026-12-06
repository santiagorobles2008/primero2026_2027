import java.util.Scanner;

public class ejercicio811 {

    //FUNCION QUE LEE UN NUMERO SI EL USUARIO ESCRIBE OTRA COSA DEVUELVE MENOS UNO QUE ES INVALIDO EN  LOS RANGOS

    public int leerNumero(Scanner sc) {
        int numero = -1;
        if (sc.hasNextInt()) {
            numero = sc.nextInt();
        } else {
            sc.next();
        }
        return numero;
    }

    //FUNCION PARA CLASIFICAR SEGUN EL PROMEDIO DEL ESTUDIANTE
    public String clasificar(float promedio) {
        String texto;
        if (promedio <= 59) {
            texto = "Insuficiente";
        } else if (promedio <= 74) {
            texto = "Regular";
        } else if (promedio <= 89) {
            texto = "Bueno";
        } else {
            texto = "Destacado";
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
        ejercicio811 notas = new ejercicio811();

        //DECLARAMOS VARIABLES
        int opcion = 0;
        int estudiantes = 0;
        int puntos = 0;
        int validos = 0;
        int rechazados = 0;
        int total = 0;
        int suma_general = 0;
        int mayor = -1;
        int menor = 101;
        int becas_general = 0;
        int refuerzos_general = 0;
        int insuficiente = 0;
        int regular = 0;
        int bueno = 0;
        int destacado = 0;
        int suma_partes = 0;
        int suma_grupo = 0;
        int rechazados_grupo = 0;
        int becas_grupo = 0;
        int refuerzos_grupo = 0;
        int insuficientes_grupo = 0;
        int mayor_grupo = -1;
        int menor_grupo = 101;
        int estudiante_mayor = 0;
        int suma_estudiante_mayor = 0;
        int estudiante_menor = 0;
        int suma_estudiante_menor = 0;
        float promedio = 0.0f;
        float promedio_grupo = 0.0f;
        boolean hay_datos = false;
        boolean mostrar = false;
        boolean salir = false;
        String confirmar = "";

        //CICLO DO PARA EL MENU

        do {
            mostrar = false;
            System.out.println("----- MENÚ CALIFICACIONES ACADÉMICAS ----");
            System.out.println("1. Procesar un nuevo lote de estudiantes");
            System.out.println("2. Consultar el informe general");
            System.out.println("3. Finalizar");
            opcion = notas.leerNumero(sc);

            //SE VALIDA QUE LAS OPCIONES INGRESADAS POR EL USUARIO SEAN VALIDAS
            while (opcion < 1 || opcion > 3) {
                System.out.println("Dato inválido. Debe estar entre 1 y 3.");
                opcion = notas.leerNumero(sc);
            }

            //SWITCH PARA LA OPCION ELEGIDA

            switch (opcion) {
                case 1:
                    //REINICIO DE ACUMULADORES Y CONTADORES
                    suma_general = 0;
                    validos = 0;
                    rechazados = 0;
                    total = 0;
                    becas_general = 0;
                    refuerzos_general = 0;
                    suma_partes = 0;
                    insuficiente = 0;
                    regular = 0;
                    bueno = 0;
                    destacado = 0;
                    mayor = -1;
                    menor = 101;

                    System.out.println("¿Cuántos estudiantes va a procesar? (1 a 10)");
                    estudiantes = notas.leerNumero(sc);

                    //VALIDA QUE LOS DATOS INGRESADOS SEAN CORRECTOS
                    
                    while (estudiantes < 1 || estudiantes > 10) {
                        System.out.println("Dato inválido. Debe estar entre 1 y 10.");
                        estudiantes = notas.leerNumero(sc);
                    }

                    //CICLO QUE RECORRE A LOS ESTUDIANTES
                    for (int g = 1; g <= estudiantes; g++) {
                        suma_grupo = 0;
                        rechazados_grupo = 0;
                        becas_grupo = 0;
                        refuerzos_grupo = 0;
                        insuficientes_grupo = 0;
                        mayor_grupo = -1;
                        menor_grupo = 101;
                        System.out.println("--- Estudiante " + g + " ---");

                        //CICLO QUE RECORRE LOS REGISTROS
                        for (int r = 1; r <= 10; r++) {
                            System.out.println("Estudiante " + g + " | Registro " + r
                                    + " (promedio en puntos, 0-100):");
                            puntos = notas.leerNumero(sc);
                            total = total + 1;

                            //VALIDA QUE LOS PUNTOS ESTEN DENTRO DEL RANGO CORRECTO
                            while (puntos < 0 || puntos > 100) {
                                System.out.println("Dato inválido. Debe estar entre 0 y 100.");
                                rechazados = rechazados + 1;
                                rechazados_grupo = rechazados_grupo + 1;
                                total = total + 1;
                                puntos = notas.leerNumero(sc);
                            }

                            validos = validos + 1;
                            suma_general = suma_general + puntos;
                            suma_grupo = suma_grupo + puntos;

                            //ACTUALIZACION DEL VALOR MAYOR Y MENOR
                            if (puntos > mayor) {
                                mayor = puntos;
                            }
                            if (puntos < menor) {
                                menor = puntos;
                            }
                            if (puntos > mayor_grupo) {
                                mayor_grupo = puntos;
                            }
                            if (puntos < menor_grupo) {
                                menor_grupo = puntos;
                            }

                            //IF PARA CUANDO EL REGISTRO CUMPLA EL INDICADOR DE BECA
                            if (puntos >= 85) {
                                becas_general = becas_general + 1;
                                becas_grupo = becas_grupo + 1;
                                System.out.println("Cumple el indicador de beca");
                            } else {
                                System.out.println("Sin indicador de beca");
                            }

                            //CLASIFICACION DEL REGISTRO SEGUN LOS PUNTOS
                            if (puntos <= 59) {
                                insuficiente = insuficiente + 1;
                                insuficientes_grupo = insuficientes_grupo + 1;

                                //DEPENDE DEL VALOR Y DEL ESTADO DEL ESTUDIANTE
                                if (puntos <= 30) {
                                    refuerzos_general = refuerzos_general + 1;
                                    refuerzos_grupo = refuerzos_grupo + 1;
                                    System.out.println("Alerta! requiere plan de refuerzo");
                                } else if (insuficientes_grupo >= 3) {
                                    System.out.println("Alerta! estudiante con bajo rendimiento reiterado");
                                } else {
                                    System.out.println("Rendimiento insuficiente");
                                }
                            } else if (puntos <= 74) {
                                regular = regular + 1;
                            } else if (puntos <= 89) {
                                bueno = bueno + 1;
                            } else {
                                destacado = destacado + 1;
                            }
                        }

                        //INFORME PARCIAL POR ESTUDIANTE
                        promedio_grupo = (float) suma_grupo / 10;
                        System.out.println("--- Informe parcial estudiante " + g + " ---");
                        System.out.println("Total: " + suma_grupo + " | Promedio: "
                                + promedio_grupo + " | Rechazados: " + rechazados_grupo);
                        System.out.println("Mayor: " + mayor_grupo + " | Menor: " + menor_grupo
                                + " | Con indicador de beca: " + becas_grupo
                                + " | Planes de refuerzo: " + refuerzos_grupo);
                        System.out.println("Clasificación del estudiante: "
                                + notas.clasificar(promedio_grupo));

                        //COMPARACION ENTRE ESTUDIANTES
                        suma_partes = suma_partes + suma_grupo;
                        if (g == 1 || suma_grupo > suma_estudiante_mayor) {
                            estudiante_mayor = g;
                            suma_estudiante_mayor = suma_grupo;
                        }
                        if (g == 1 || suma_grupo < suma_estudiante_menor) {
                            estudiante_menor = g;
                            suma_estudiante_menor = suma_grupo;
                        }
                    }

                    hay_datos = true;
                    mostrar = true;
                    break;

                //EN CASO DE QUE NO SE HAYA INGRESADO LOS DATOS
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

            //SE PRESENTA EL INFORME GENERAL AL USUARIO
            if (mostrar) {
                if (validos > 0) {
                    promedio = (float) suma_general / validos;
                } else {
                    promedio = 0;
                }

                System.out.println("----- INFORME GENERAL----");
                System.out.println("Estudiantes: " + estudiantes + " | Total procesado: " + total);
                System.out.println("Registros válidos: " + validos + " | Rechazados: " + rechazados);
                System.out.println("Total de puntos: " + suma_general + " | Promedio: " + promedio);
                System.out.println("Mayor: " + mayor + " | Menor: " + menor);
                System.out.println("Registros con indicador de beca (>=85): " + becas_general
                        + " | Planes de refuerzo (<=30): " + refuerzos_general);
                System.out.println("Insuficiente: " + insuficiente + " (" + notas.porcentaje(insuficiente, validos) + "%)");
                System.out.println("Regular: " + regular + " (" + notas.porcentaje(regular, validos) + "%)");
                System.out.println("Bueno: " + bueno + " (" + notas.porcentaje(bueno, validos) + "%)");
                System.out.println("Destacado: " + destacado + " (" + notas.porcentaje(destacado, validos) + "%)");
                System.out.println("Rechazados sobre el total procesado: "
                        + notas.porcentaje(rechazados, total) + "%");
                System.out.println("Clasificación final: " + notas.clasificar(promedio));
                System.out.println("Estudiante con más puntos: " + estudiante_mayor
                        + " (" + suma_estudiante_mayor + ")");
                System.out.println("Estudiante con menos puntos: " + estudiante_menor
                        + " (" + suma_estudiante_menor + ")");
                if (suma_partes == suma_general && validos == estudiantes * 10) {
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