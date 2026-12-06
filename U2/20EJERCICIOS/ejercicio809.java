import java.util.Scanner;

public class ejercicio809 {

    //FUNCION QUE LEE UN NUMERO SI EL USUARIO ESCRIBE OTRA COSA DEVUELVE MENOS UNO QUE ES INVALIDO EN TODOS LOS RANGOS
    public int leerNumero(Scanner sc) {
        int numero = -1;
        if (sc.hasNextInt()) {
            numero = sc.nextInt();
        } else {
            sc.next();
        }
        return numero;
    }

    //FUNCION PARA CLASIFICAR SEGUN EL PROMEDIO DEL PARTICIPANTE
    public String clasificar(float promedio) {
        String texto;
        if (promedio <= 40) {
            texto = "Inicial";
        } else if (promedio <= 70) {
            texto = "Intermedio";
        } else if (promedio <= 90) {
            texto = "Avanzado";
        } else {
            texto = "Sobresaliente";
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
        ejercicio809 academia = new ejercicio809();

        //DECLARAMOS VARIABLES
        int opcion = 0;
        int participantes = 0;
        int puntos = 0;
        int validos = 0;
        int rechazados = 0;
        int total = 0;
        int suma_general = 0;
        int mayor = -1;
        int menor = 101;
        int aprobados_general = 0;
        int perfectos = 0;
        int sin_avance_general = 0;
        int inicial = 0;
        int intermedio = 0;
        int avanzado = 0;
        int sobresaliente = 0;
        int suma_partes = 0;
        int suma_grupo = 0;
        int rechazados_grupo = 0;
        int aprobados_grupo = 0;
        int sin_avance_grupo = 0;
        int mayor_grupo = -1;
        int menor_grupo = 101;
        int participante_mayor = 0;
        int suma_participante_mayor = 0;
        int participante_menor = 0;
        int suma_participante_menor = 0;
        float promedio = 0.0f;
        float promedio_grupo = 0.0f;
        boolean hay_datos = false;
        boolean mostrar = false;
        boolean salir = false;
        String confirmar = "";

        //CICLO DO PARA EL MENU
        do {
            mostrar = false;
            System.out.println("----- MENÚ ADMINISTRACIÓN DE LA ACADEMIA ----");
            System.out.println("1. Procesar un nuevo lote de participantes");
            System.out.println("2. Consultar el informe general");
            System.out.println("3. Finalizar");
            opcion = academia.leerNumero(sc);

            //SE VALIDA QUE LAS OPCIONES INGRESADAS POR EL USUARIO SEAN VALIDAS
            while (opcion < 1 || opcion > 3) {
                System.out.println("Dato inválido. Debe estar entre 1 y 3.");
                opcion = academia.leerNumero(sc);
            }

            //SWITCH PARA LA OPCION ELEGIDA
            switch (opcion) {
                case 1:
                    //REINICIO DE ACUMULADORES Y CONTADORES
                    suma_general = 0;
                    validos = 0;
                    rechazados = 0;
                    total = 0;
                    aprobados_general = 0;
                    perfectos = 0;
                    sin_avance_general = 0;
                    suma_partes = 0;
                    inicial = 0;
                    intermedio = 0;
                    avanzado = 0;
                    sobresaliente = 0;
                    mayor = -1;
                    menor = 101;

                    System.out.println("¿Cuántos participantes va a procesar? (1 a 10)");
                    participantes = academia.leerNumero(sc);

                    //VALIDA QUE LOS DATOS INGRESADOS SEAN CORRECTOS
                    while (participantes < 1 || participantes > 10) {
                        System.out.println("Dato inválido. Debe estar entre 1 y 10.");
                        participantes = academia.leerNumero(sc);
                    }

                    //CICLO QUE RECORRE A LOS PARTICIPANTES
                    for (int g = 1; g <= participantes; g++) {
                        suma_grupo = 0;
                        rechazados_grupo = 0;
                        aprobados_grupo = 0;
                        sin_avance_grupo = 0;
                        mayor_grupo = -1;
                        menor_grupo = 101;
                        System.out.println("--- Participante " + g + " ---");

                        //CICLO QUE RECORRE LOS REGISTROS
                        for (int r = 1; r <= 8; r++) {
                            System.out.println("Participante " + g + " | Registro " + r
                                    + " (puntos, 0-100):");
                            puntos = academia.leerNumero(sc);
                            total = total + 1;

                            //VALIDA QUE LOS PUNTOS ESTEN DENTRO DEL RANGO CORRECTO
                            while (puntos < 0 || puntos > 100) {
                                System.out.println("Dato inválido. Debe estar entre 0 y 100.");
                                rechazados = rechazados + 1;
                                rechazados_grupo = rechazados_grupo + 1;
                                total = total + 1;
                                puntos = academia.leerNumero(sc);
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

                            //IF PARA CUANDO EL REGISTRO ESTE APROBADO
                            if (puntos >= 60) {
                                aprobados_general = aprobados_general + 1;
                                aprobados_grupo = aprobados_grupo + 1;
                                System.out.println("Evaluación aprobada");
                            } else {
                                System.out.println("Evaluación reprobada");
                            }

                            //CLASIFICACION DEL REGISTRO SEGUN LOS PUNTOS
                            if (puntos <= 40) {
                                inicial = inicial + 1;

                                //UN PUNTAJE DE CERO ES UN CASO ESPECIAL DE LA CATEGORIA INICIAL
                                if (puntos == 0) {
                                    sin_avance_general = sin_avance_general + 1;
                                    sin_avance_grupo = sin_avance_grupo + 1;
                                    System.out.println("Sin avance registrado");
                                }
                            } else if (puntos <= 70) {
                                intermedio = intermedio + 1;
                            } else if (puntos <= 90) {
                                avanzado = avanzado + 1;
                            } else {
                                sobresaliente = sobresaliente + 1;

                                //DEPENDE DEL VALOR Y DEL ESTADO DEL PARTICIPANTE
                                if (puntos == 100) {
                                    perfectos = perfectos + 1;
                                    System.out.println("Puntaje perfecto");
                                } else if (aprobados_grupo >= 5) {
                                    System.out.println("Alerta! participante con rendimiento sobresaliente sostenido");
                                } else {
                                    System.out.println("Nivel sobresaliente");
                                }
                            }
                        }

                        //INFORME PARCIAL POR PARTICIPANTE
                        promedio_grupo = (float) suma_grupo / 8;
                        System.out.println("--- Informe parcial participante " + g + " ---");
                        System.out.println("Total: " + suma_grupo + " | Promedio: "
                                + promedio_grupo + " | Rechazados: " + rechazados_grupo);
                        System.out.println("Mayor: " + mayor_grupo + " | Menor: " + menor_grupo
                                + " | Aprobados: " + aprobados_grupo
                                + " | Sin avance: " + sin_avance_grupo);
                        System.out.println("Clasificación del participante: "
                                + academia.clasificar(promedio_grupo));

                        //COMPARACION ENTRE PARTICIPANTES
                        suma_partes = suma_partes + suma_grupo;
                        if (g == 1 || suma_grupo > suma_participante_mayor) {
                            participante_mayor = g;
                            suma_participante_mayor = suma_grupo;
                        }
                        if (g == 1 || suma_grupo < suma_participante_menor) {
                            participante_menor = g;
                            suma_participante_menor = suma_grupo;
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
                System.out.println("Participantes: " + participantes + " | Total procesado: " + total);
                System.out.println("Registros válidos: " + validos + " | Rechazados: " + rechazados);
                System.out.println("Total de puntos: " + suma_general + " | Promedio: " + promedio);
                System.out.println("Mayor: " + mayor + " | Menor: " + menor);
                System.out.println("Registros aprobados (>=60): " + aprobados_general
                        + " | Puntajes perfectos (=100): " + perfectos
                        + " | Sin avance (=0): " + sin_avance_general);
                System.out.println("Inicial: " + inicial + " (" + academia.porcentaje(inicial, validos) + "%)");
                System.out.println("Intermedio: " + intermedio + " (" + academia.porcentaje(intermedio, validos) + "%)");
                System.out.println("Avanzado: " + avanzado + " (" + academia.porcentaje(avanzado, validos) + "%)");
                System.out.println("Sobresaliente: " + sobresaliente + " (" + academia.porcentaje(sobresaliente, validos) + "%)");
                System.out.println("Rechazados sobre el total procesado: "
                        + academia.porcentaje(rechazados, total) + "%");
                System.out.println("Clasificación final: " + academia.clasificar(promedio));
                System.out.println("Participante con más puntos: " + participante_mayor
                        + " (" + suma_participante_mayor + ")");
                System.out.println("Participante con menos puntos: " + participante_menor
                        + " (" + suma_participante_menor + ")");
                if (suma_partes == suma_general && validos == participantes * 8) {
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