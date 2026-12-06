import java.util.Scanner;

public class ejercicio810 {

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

    //FUNCION PARA CLASIFICAR SEGUN EL PROMEDIO DEL REPARTIDOR
    public String clasificar(float promedio) {
        String texto;
        if (promedio <= 100) {
            texto = "Deficiente";
        } else if (promedio <= 250) {
            texto = "Regular";
        } else if (promedio <= 400) {
            texto = "Bueno";
        } else {
            texto = "Excelente";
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
        ejercicio810 logistica = new ejercicio810();

        //DECLARAMOS VARIABLES
        int opcion = 0;
        int repartidores = 0;
        int paquetes = 0;
        int validos = 0;
        int rechazados = 0;
        int total = 0;
        int suma_general = 0;
        int mayor = -1;
        int menor = 501;
        int metas_general = 0;
        int verificaciones = 0;
        int sin_entregas_general = 0;
        int deficiente = 0;
        int regular = 0;
        int bueno = 0;
        int excelente = 0;
        int suma_partes = 0;
        int suma_grupo = 0;
        int rechazados_grupo = 0;
        int metas_grupo = 0;
        int sin_entregas_grupo = 0;
        int mayor_grupo = -1;
        int menor_grupo = 501;
        int repartidor_mayor = 0;
        int suma_repartidor_mayor = 0;
        int repartidor_menor = 0;
        int suma_repartidor_menor = 0;
        float promedio = 0.0f;
        float promedio_grupo = 0.0f;
        boolean hay_datos = false;
        boolean mostrar = false;
        boolean salir = false;
        String confirmar = "";

        //CICLO DO PARA EL MENU
        do {
            mostrar = false;
            System.out.println("----- MENÚ DISTRIBUCIÓN LOGÍSTICA ----");
            System.out.println("1. Procesar un nuevo lote de repartidores");
            System.out.println("2. Consultar el informe general");
            System.out.println("3. Finalizar");
            opcion = logistica.leerNumero(sc);

            //SE VALIDA QUE LAS OPCIONES INGRESADAS POR EL USUARIO SEAN VALIDAS
            while (opcion < 1 || opcion > 3) {
                System.out.println("Dato inválido. Debe estar entre 1 y 3.");
                opcion = logistica.leerNumero(sc);
            }

            //SWITCH PARA LA OPCION ELEGIDA
            switch (opcion) {
                case 1:
                    //REINICIO DE ACUMULADORES Y CONTADORES
                    suma_general = 0;
                    validos = 0;
                    rechazados = 0;
                    total = 0;
                    metas_general = 0;
                    verificaciones = 0;
                    sin_entregas_general = 0;
                    suma_partes = 0;
                    deficiente = 0;
                    regular = 0;
                    bueno = 0;
                    excelente = 0;
                    mayor = -1;
                    menor = 501;

                    System.out.println("¿Cuántos repartidores va a procesar? (1 a 10)");
                    repartidores = logistica.leerNumero(sc);

                    //VALIDA QUE LOS DATOS INGRESADOS SEAN CORRECTOS
                    while (repartidores < 1 || repartidores > 10) {
                        System.out.println("Dato inválido. Debe estar entre 1 y 10.");
                        repartidores = logistica.leerNumero(sc);
                    }

                    //CICLO QUE RECORRE A LOS REPARTIDORES
                    for (int g = 1; g <= repartidores; g++) {
                        suma_grupo = 0;
                        rechazados_grupo = 0;
                        metas_grupo = 0;
                        sin_entregas_grupo = 0;
                        mayor_grupo = -1;
                        menor_grupo = 501;
                        System.out.println("--- Repartidor " + g + " ---");

                        //CICLO QUE RECORRE LOS REGISTROS
                        for (int r = 1; r <= 8; r++) {
                            System.out.println("Repartidor " + g + " | Registro " + r
                                    + " (paquetes entregados, 0-500):");
                            paquetes = logistica.leerNumero(sc);
                            total = total + 1;

                            //VALIDA QUE LOS PAQUETES ESTEN DENTRO DEL RANGO CORRECTO
                            while (paquetes < 0 || paquetes > 500) {
                                System.out.println("Dato inválido. Debe estar entre 0 y 500.");
                                rechazados = rechazados + 1;
                                rechazados_grupo = rechazados_grupo + 1;
                                total = total + 1;
                                paquetes = logistica.leerNumero(sc);
                            }

                            validos = validos + 1;
                            suma_general = suma_general + paquetes;
                            suma_grupo = suma_grupo + paquetes;

                            //ACTUALIZACION DEL VALOR MAYOR Y MENOR
                            if (paquetes > mayor) {
                                mayor = paquetes;
                            }
                            if (paquetes < menor) {
                                menor = paquetes;
                            }
                            if (paquetes > mayor_grupo) {
                                mayor_grupo = paquetes;
                            }
                            if (paquetes < menor_grupo) {
                                menor_grupo = paquetes;
                            }

                            //IF PARA CUANDO EL REGISTRO CUMPLA LA META
                            if (paquetes >= 200) {
                                metas_general = metas_general + 1;
                                metas_grupo = metas_grupo + 1;
                                System.out.println("Meta de entregas cumplida");
                            } else {
                                System.out.println("Meta de entregas no cumplida");
                            }

                            //CLASIFICACION DEL REGISTRO SEGUN LOS PAQUETES
                            if (paquetes <= 100) {
                                deficiente = deficiente + 1;

                                //UN REGISTRO EN CERO ES UN CASO ESPECIAL DE LA CATEGORIA DEFICIENTE
                                if (paquetes == 0) {
                                    sin_entregas_general = sin_entregas_general + 1;
                                    sin_entregas_grupo = sin_entregas_grupo + 1;
                                    System.out.println("Sin entregas registradas");
                                }
                            } else if (paquetes <= 250) {
                                regular = regular + 1;
                            } else if (paquetes <= 400) {
                                bueno = bueno + 1;
                            } else {
                                excelente = excelente + 1;

                                //DEPENDE DEL VALOR Y DEL ESTADO DEL REPARTIDOR
                                if (paquetes > 480) {
                                    verificaciones = verificaciones + 1;
                                    System.out.println("Alerta! carga excesiva requiere verificación");
                                } else if (metas_grupo >= 5) {
                                    System.out.println("Alerta! repartidor con cumplimiento sostenido");
                                } else {
                                    System.out.println("Entrega excelente");
                                }
                            }
                        }

                        //INFORME PARCIAL POR REPARTIDOR
                        promedio_grupo = (float) suma_grupo / 8;
                        System.out.println("--- Informe parcial repartidor " + g + " ---");
                        System.out.println("Total: " + suma_grupo + " | Promedio: "
                                + promedio_grupo + " | Rechazados: " + rechazados_grupo);
                        System.out.println("Mayor: " + mayor_grupo + " | Menor: " + menor_grupo
                                + " | Metas cumplidas: " + metas_grupo
                                + " | Sin entregas: " + sin_entregas_grupo);
                        System.out.println("Clasificación del repartidor: "
                                + logistica.clasificar(promedio_grupo));

                        //COMPARACION ENTRE REPARTIDORES
                        suma_partes = suma_partes + suma_grupo;
                        if (g == 1 || suma_grupo > suma_repartidor_mayor) {
                            repartidor_mayor = g;
                            suma_repartidor_mayor = suma_grupo;
                        }
                        if (g == 1 || suma_grupo < suma_repartidor_menor) {
                            repartidor_menor = g;
                            suma_repartidor_menor = suma_grupo;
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
                System.out.println("Repartidores: " + repartidores + " | Total procesado: " + total);
                System.out.println("Registros válidos: " + validos + " | Rechazados: " + rechazados);
                System.out.println("Total de paquetes: " + suma_general + " | Promedio: " + promedio);
                System.out.println("Mayor: " + mayor + " | Menor: " + menor);
                System.out.println("Metas cumplidas (>=200): " + metas_general
                        + " | Cargas por verificar (>480): " + verificaciones
                        + " | Sin entregas (=0): " + sin_entregas_general);
                System.out.println("Deficiente: " + deficiente + " (" + logistica.porcentaje(deficiente, validos) + "%)");
                System.out.println("Regular: " + regular + " (" + logistica.porcentaje(regular, validos) + "%)");
                System.out.println("Bueno: " + bueno + " (" + logistica.porcentaje(bueno, validos) + "%)");
                System.out.println("Excelente: " + excelente + " (" + logistica.porcentaje(excelente, validos) + "%)");
                System.out.println("Rechazados sobre el total procesado: "
                        + logistica.porcentaje(rechazados, total) + "%");
                System.out.println("Clasificación final: " + logistica.clasificar(promedio));
                System.out.println("Repartidor con más paquetes: " + repartidor_mayor
                        + " (" + suma_repartidor_mayor + ")");
                System.out.println("Repartidor con menos paquetes: " + repartidor_menor
                        + " (" + suma_repartidor_menor + ")");
                if (suma_partes == suma_general && validos == repartidores * 8) {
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