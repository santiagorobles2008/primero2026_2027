import java.util.Scanner;

public class ejercicio807 {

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

    //FUNCION PARA CLASIFICAR SEGUN EL PROMEDIO DEL TRABAJADOR
    public String clasificar(float promedio) {
        String texto;
        if (promedio <= 80) {
            texto = "Baja";
        } else if (promedio <= 160) {
            texto = "Media";
        } else if (promedio <= 200) {
            texto = "Completa";
        } else {
            texto = "Sobrecarga";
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
        ejercicio807 control = new ejercicio807();

        //DECLARAMOS VARIABLES
        int opcion = 0;
        int trabajadores = 0;
        int horas = 0;
        int validos = 0;
        int rechazados = 0;
        int total = 0;
        int suma_general = 0;
        int mayor = -1;
        int menor = 241;
        int extras_general = 0;
        int revisiones = 0;
        int ausencias_general = 0;
        int baja = 0;
        int media = 0;
        int completa = 0;
        int sobrecarga = 0;
        int suma_partes = 0;
        int suma_grupo = 0;
        int rechazados_grupo = 0;
        int extras_grupo = 0;
        int ausencias_grupo = 0;
        int mayor_grupo = -1;
        int menor_grupo = 241;
        int trabajador_mayor = 0;
        int suma_trabajador_mayor = 0;
        int trabajador_menor = 0;
        int suma_trabajador_menor = 0;
        float promedio = 0.0f;
        float promedio_grupo = 0.0f;
        boolean hay_datos = false;
        boolean mostrar = false;
        boolean salir = false;
        String confirmar = "";

        //CICLO DO PARA EL MENU
        do {
            mostrar = false;
            System.out.println("----- MENÚ CONTROL DE ASISTENCIA ----");
            System.out.println("1. Procesar un nuevo lote de trabajadores");
            System.out.println("2. Consultar el informe general");
            System.out.println("3. Finalizar");
            opcion = control.leerNumero(sc);

            //SE VALIDA QUE LAS OPCIONES INGRESADAS POR EL USUARIO SEAN VALIDAS
            while (opcion < 1 || opcion > 3) {
                System.out.println("Dato inválido. Debe estar entre 1 y 3.");
                opcion = control.leerNumero(sc);
            }

            //SWITCH PARA LA OPCION ELEGIDA
            switch (opcion) {
                case 1:
                    //REINICIO DE ACUMULADORES Y CONTADORES
                    suma_general = 0;
                    validos = 0;
                    rechazados = 0;
                    total = 0;
                    extras_general = 0;
                    revisiones = 0;
                    ausencias_general = 0;
                    suma_partes = 0;
                    baja = 0;
                    media = 0;
                    completa = 0;
                    sobrecarga = 0;
                    mayor = -1;
                    menor = 241;

                    System.out.println("¿Cuántos trabajadores va a procesar? (1 a 10)");
                    trabajadores = control.leerNumero(sc);

                    //VALIDA QUE LOS DATOS INGRESADOS SEAN CORRECTOS
                    while (trabajadores < 1 || trabajadores > 10) {
                        System.out.println("Dato inválido. Debe estar entre 1 y 10.");
                        trabajadores = control.leerNumero(sc);
                    }

                    //CICLO QUE RECORRE A LOS TRABAJADORES
                    for (int g = 1; g <= trabajadores; g++) {
                        suma_grupo = 0;
                        rechazados_grupo = 0;
                        extras_grupo = 0;
                        ausencias_grupo = 0;
                        mayor_grupo = -1;
                        menor_grupo = 241;
                        System.out.println("--- Trabajador " + g + " ---");

                        //CICLO QUE RECORRE LOS REGISTROS
                        for (int r = 1; r <= 8; r++) {
                            System.out.println("Trabajador " + g + " | Registro " + r
                                    + " (horas trabajadas, 0-240):");
                            horas = control.leerNumero(sc);
                            total = total + 1;

                            //VALIDA QUE LAS HORAS ESTEN DENTRO DEL RANGO CORRECTO
                            while (horas < 0 || horas > 240) {
                                System.out.println("Dato inválido. Debe estar entre 0 y 240.");
                                rechazados = rechazados + 1;
                                rechazados_grupo = rechazados_grupo + 1;
                                total = total + 1;
                                horas = control.leerNumero(sc);
                            }

                            validos = validos + 1;
                            suma_general = suma_general + horas;
                            suma_grupo = suma_grupo + horas;

                            //ACTUALIZACION DEL VALOR MAYOR Y MENOR
                            if (horas > mayor) {
                                mayor = horas;
                            }
                            if (horas < menor) {
                                menor = horas;
                            }
                            if (horas > mayor_grupo) {
                                mayor_grupo = horas;
                            }
                            if (horas < menor_grupo) {
                                menor_grupo = horas;
                            }

                            //IF PARA CUANDO EL REGISTRO TENGA HORAS EXTRA
                            if (horas > 160) {
                                extras_general = extras_general + 1;
                                extras_grupo = extras_grupo + 1;
                                System.out.println("Jornada con horas extra");
                            } else {
                                System.out.println("Jornada regular");
                            }

                            //CLASIFICACION DEL REGISTRO SEGUN LAS HORAS TRABAJADAS
                            if (horas <= 80) {
                                baja = baja + 1;

                                //UNA AUSENCIA ES UN CASO ESPECIAL DE LA CATEGORIA BAJA
                                if (horas == 0) {
                                    ausencias_general = ausencias_general + 1;
                                    ausencias_grupo = ausencias_grupo + 1;
                                    System.out.println("Ausencia registrada");
                                }
                            } else if (horas <= 160) {
                                media = media + 1;
                            } else if (horas <= 200) {
                                completa = completa + 1;
                            } else {
                                sobrecarga = sobrecarga + 1;

                                //DEPENDE DEL VALOR Y DEL ESTADO DEL TRABAJADOR
                                if (horas > 220) {
                                    revisiones = revisiones + 1;
                                    System.out.println("Alerta! jornada excesiva requiere revisión");
                                } else if (extras_grupo >= 3) {
                                    System.out.println("Alerta! trabajador con sobrecargas reiteradas");
                                } else {
                                    System.out.println("Sobrecarga de trabajo");
                                }
                            }
                        }

                        //INFORME PARCIAL POR TRABAJADOR
                        promedio_grupo = (float) suma_grupo / 8;
                        System.out.println("--- Informe parcial trabajador " + g + " ---");
                        System.out.println("Total: " + suma_grupo + " | Promedio: "
                                + promedio_grupo + " | Rechazados: " + rechazados_grupo);
                        System.out.println("Mayor: " + mayor_grupo + " | Menor: " + menor_grupo
                                + " | Con horas extra: " + extras_grupo
                                + " | Ausencias: " + ausencias_grupo);
                        System.out.println("Clasificación del trabajador: "
                                + control.clasificar(promedio_grupo));

                        //COMPARACION ENTRE TRABAJADORES
                        suma_partes = suma_partes + suma_grupo;
                        if (g == 1 || suma_grupo > suma_trabajador_mayor) {
                            trabajador_mayor = g;
                            suma_trabajador_mayor = suma_grupo;
                        }
                        if (g == 1 || suma_grupo < suma_trabajador_menor) {
                            trabajador_menor = g;
                            suma_trabajador_menor = suma_grupo;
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
                System.out.println("Trabajadores: " + trabajadores + " | Total procesado: " + total);
                System.out.println("Registros válidos: " + validos + " | Rechazados: " + rechazados);
                System.out.println("Total de horas: " + suma_general + " | Promedio: " + promedio);
                System.out.println("Mayor: " + mayor + " | Menor: " + menor);
                System.out.println("Registros con horas extra (>160): " + extras_general  + " | Jornadas por revisar (>220): " + revisiones + " | Ausencias: " + ausencias_general);
                System.out.println("Baja: " + baja + " (" + control.porcentaje(baja, validos) + "%)");
                System.out.println("Media: " + media + " (" + control.porcentaje(media, validos) + "%)");
                System.out.println("Completa: " + completa + " (" + control.porcentaje(completa, validos) + "%)");
                System.out.println("Sobrecarga: " + sobrecarga + " (" + control.porcentaje(sobrecarga, validos) + "%)");
                System.out.println("Rechazados sobre el total procesado: "
                        + control.porcentaje(rechazados, total) + "%");
                System.out.println("Clasificación final: " + control.clasificar(promedio));
                System.out.println("Trabajador con más horas: " + trabajador_mayor
                        + " (" + suma_trabajador_mayor + ")");
                System.out.println("Trabajador con menos horas: " + trabajador_menor
                        + " (" + suma_trabajador_menor + ")");
                if (suma_partes == suma_general && validos == trabajadores * 8) {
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