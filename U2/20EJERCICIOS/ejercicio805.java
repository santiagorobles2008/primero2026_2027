import java.util.Scanner;

public class ejercicio805 {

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
        if (promedio < 125) {
            texto = "Bajo";
        } else if (promedio < 250) {
            texto = "Medio";
        } else if (promedio < 375) {
            texto = "Alto";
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
        ejercicio805 torneo = new ejercicio805();

        //DECLARAMOS VARIABLES
        int opcion = 0;
        int participantes = 0;
        int puntos = 0;
        int validos = 0;
        int rechazados = 0;
        int total = 0;
        int suma_general = 0;
        int mayor = 0;
        int menor = 0;
        int clasificados_general = 0;
        int elites = 0;
        int bajo = 0;
        int medio = 0;
        int alto = 0;
        int sobresaliente = 0;
        int suma_partes = 0;
        int suma_grupo = 0;
        int rechazados_grupo = 0;
        int clasificados_grupo = 0;
        int mayor_grupo = 0;
        int menor_grupo = 0;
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
            System.out.println("-.-.-.-MENÚ TORNEOS DEPORTIVOS -.-.-.-");
            System.out.println("1. Procesar un nuevo lote de participantes");
            System.out.println("2. Consultar el informe general");
            System.out.println("3. Finalizar");
            opcion = torneo.leerNumero(sc);

            //SE VALIDA QUE LAS OPCIONES INGRESADAS POR EL USUARIO SEAN VALIDAS

            while (opcion < 1 || opcion > 3) {
                System.out.println("Dato inválido. Debe estar entre 1 y 3.");
                opcion = torneo.leerNumero(sc);
            }

            //SWITCH PARA LA OPCION ELEGIDA

            switch (opcion) {
                case 1:
                    //REINICIO DE ACUMULADORES Y CONTADORES
                    suma_general = 0;
                    validos = 0;
                    rechazados = 0;
                    total = 0;
                    clasificados_general = 0;
                    elites = 0;
                    suma_partes = 0;
                    bajo = 0;
                    medio = 0;
                    alto = 0;
                    sobresaliente = 0;
                    mayor = 0;
                    menor = 501;

                    System.out.println("¿Cuántos participantes va a procesar? (1 a 10)");
                    participantes = torneo.leerNumero(sc);

                    //VALIDA QUE LOS DATOS INGRESADOS SEAN CORRECTOS
                    while (participantes < 1 || participantes > 10) {
                        System.out.println("Dato inválido. Debe estar entre 1 y 10.");
                        participantes = torneo.leerNumero(sc);
                    }

                    //CICLO QUE RECORRE A LOS PARTICIPANTES
                    for (int g = 1; g <= participantes; g++) {
                        suma_grupo = 0;
                        rechazados_grupo = 0;
                        clasificados_grupo = 0;
                        mayor_grupo = 0;
                        menor_grupo = 501;
                        System.out.println("--- Participante " + g + " ---");

                        //CICLO QUE RECORRE LOS REGISTROS
                        for (int r = 1; r <= 8; r++) {
                            System.out.println("Participante " + g + " | Registro " + r + " (puntuación en puntos, 0-500):");
                            puntos = torneo.leerNumero(sc);
                            total = total + 1;

                            //VALIDA QUE LA PUNTUACION ESTE DENTRO DEL RANGO CORRECTO
                            while (puntos < 0 || puntos > 500) {
                                System.out.println("Dato inválido. Debe estar entre 0 y 500.");
                                rechazados = rechazados + 1;
                                rechazados_grupo = rechazados_grupo + 1;
                                total = total + 1;
                                puntos = torneo.leerNumero(sc);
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

                            //IF PARA CUANDO EL REGISTRO CLASIFICA A LA SIGUIENTE RONDA

                            if (puntos >= 250) {
                                clasificados_general = clasificados_general + 1;
                                clasificados_grupo = clasificados_grupo + 1;
                                System.out.println("Clasifica a la siguiente ronda");
                            } else {
                                System.out.println("No clasifica a la siguiente ronda");
                            }

                            //CLASIFICACION DEL REGISTRO SEGUN LA PUNTUACION
                            if (puntos < 125) {
                                bajo = bajo + 1;
                            } else if (puntos < 250) {
                                medio = medio + 1;
                            } else if (puntos < 375) {
                                alto = alto + 1;
                            } else {
                                sobresaliente = sobresaliente + 1;

                                //DEPENDE DEL VALOR Y DEL ESTADO DEL PARTICIPANTE
                                if (puntos > 450) {
                                    elites = elites + 1;
                                    System.out.println("Alerta! puntuación de élite posible récord");
                                } else if (clasificados_grupo >= 3) {
                                    System.out.println("Alerta! participante con puntuación alta reiterada");
                                } else {
                                    System.out.println("Desempeño sobresaliente");
                                }
                            }
                        }

                        //INFORME PARCIAL POR PARTICIPANTE
                        promedio_grupo = (float) suma_grupo / 8;
                        System.out.println("--- Informe parcial participante " + g + " ---");
                        System.out.println("Total: " + suma_grupo + " | Promedio: " + promedio_grupo + " | Rechazados: " + rechazados_grupo);
                        System.out.println("Mayor: " + mayor_grupo + " | Menor: " + menor_grupo + " | Clasificados: " + clasificados_grupo);
                        System.out.println("Clasificación del participante: " + torneo.clasificar(promedio_grupo));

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

                System.out.println("-.-.-.- INFORME GENERAL -.-.-.-");
                System.out.println("Participantes: " + participantes + " | Total procesado: " + total);
                System.out.println("Registros válidos: " + validos + " | Rechazados: " + rechazados);
                System.out.println("Total de puntos: " + suma_general + " | Promedio: " + promedio);
                System.out.println("Mayor: " + mayor + " | Menor: " + menor);
                System.out.println("Registros que clasifican (>=250): " + clasificados_general + " | Puntuaciones de élite (>450): " + elites);
                System.out.println("Bajo: " + bajo + " (" + torneo.porcentaje(bajo, validos) + "%)");
                System.out.println("Medio: " + medio + " (" + torneo.porcentaje(medio, validos) + "%)");
                System.out.println("Alto: " + alto + " (" + torneo.porcentaje(alto, validos) + "%)");
                System.out.println("Sobresaliente: " + sobresaliente + " (" + torneo.porcentaje(sobresaliente, validos) + "%)");
                System.out.println("Rechazados sobre el total procesado: " + torneo.porcentaje(rechazados, total) + "%");
                System.out.println("Clasificación final: " + torneo.clasificar(promedio));
                System.out.println("Participante con más puntos: " + participante_mayor + " (" + suma_participante_mayor + ")");
                System.out.println("Participante con menos puntos: " + participante_menor + " (" + suma_participante_menor + ")");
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