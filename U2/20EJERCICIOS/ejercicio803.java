import java.util.Scanner;

public class ejercicio803 {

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

    //FUNCION PARA CLASIFICAR SEGUN EL PROMEDIO DEL MEDIDOR
    public String clasificar(float promedio) {
        String texto;
        if (promedio <= 250) {
            texto = "Bajo";
        } else if (promedio <= 500) {
            texto = "Medio";
        } else if (promedio <= 750) {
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
        ejercicio803 control = new ejercicio803();

        //DECLARAMOS VARIABLES
        int opcion = 0;
        int medidores = 0;
        int consumo = 0;
        int validos = 0;
        int rechazados = 0;
        int total = 0;
        int suma_general = 0;
        int mayor = 0;
        int menor = 0;
        int elevados_general = 0;
        int sobrecargas = 0;
        int bajo = 0;
        int medio = 0;
        int alto = 0;
        int critico = 0;
        int suma_partes = 0;
        int suma_grupo = 0;
        int rechazados_grupo = 0;
        int elevados_grupo = 0;
        int mayor_grupo = 0;
        int menor_grupo = 0;
        int medidor_mayor = 0;
        int suma_medidor_mayor = 0;
        int medidor_menor = 0;
        int suma_medidor_menor = 0;
        float promedio = 0.0f;
        float promedio_grupo = 0.0f;
        boolean hay_datos = false;
        boolean mostrar = false;
        boolean salir = false;
        String confirmar = "";

        //CICLO DO PARA EL MENU
        do {
            mostrar = false;
            System.out.println("--- MENÚ CONTROL DE CONSUMO -----");
            System.out.println("1. Procesar un nuevo lote de medidores");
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
                    elevados_general = 0;
                    sobrecargas = 0;
                    suma_partes = 0;
                    bajo = 0;
                    medio = 0;
                    alto = 0;
                    critico = 0;
                    mayor = 0;
                    menor = 1001;

                    System.out.println("¿Cuántos medidores va a procesar? (1 a 10)");
                    medidores = control.leerNumero(sc);

                    //VALIDA QUE LOS DATOS INGRESADOS SEAN CORRECTOS
                    while (medidores < 1 || medidores > 10) {
                        System.out.println("Dato inválido. Debe estar entre 1 y 10.");
                        medidores = control.leerNumero(sc);
                    }

                    //CICLO QUE RECORRE A LOS MEDIDORES
                    for (int g = 1; g <= medidores; g++) {
                        suma_grupo = 0;
                        rechazados_grupo = 0;
                        elevados_grupo = 0;
                        mayor_grupo = 0;
                        menor_grupo = 1001;
                        System.out.println("--- Medidor " + g + " ---");

                        //CICLO QUE RECORRE LOS REGISTROS
                        for (int r = 1; r <= 8; r++) {
                            System.out.println("Medidor " + g + " | Registro " + r + " (consumo en kWh, 1-1000):");
                            consumo = control.leerNumero(sc);
                            total = total + 1;

                            //VALIDA QUE EL CONSUMO ESTE DENTRO DEL RANGO CORRECTO
                            while (consumo < 1 || consumo > 1000) {
                                System.out.println("Dato inválido. Debe estar entre 1 y 1000.");
                                rechazados = rechazados + 1;
                                rechazados_grupo = rechazados_grupo + 1;
                                total = total + 1;
                                consumo = control.leerNumero(sc);
                            }

                            validos = validos + 1;
                            suma_general = suma_general + consumo;
                            suma_grupo = suma_grupo + consumo;

                            //ACTUALIZACION DEL VALOR MAYOR Y MENOR
                            if (consumo > mayor) {
                                mayor = consumo;
                            }
                            if (consumo < menor) {
                                menor = consumo;
                            }
                            if (consumo > mayor_grupo) {
                                mayor_grupo = consumo;
                            }
                            if (consumo < menor_grupo) {
                                menor_grupo = consumo;
                            }

                            //IF PARA CUANDO EL CONSUMO ESTE ELEVADO

                            if (consumo > 500) {
                                elevados_general = elevados_general + 1;
                                elevados_grupo = elevados_grupo + 1;
                                System.out.println("Consumo elevado");
                            } else {
                                System.out.println("Consumo normal");
                            }

                            //CLASIFICACION DEL REGISTRO SEGUN EL CONSUMO
                            if (consumo <= 250) {
                                bajo = bajo + 1;
                            } else if (consumo <= 500) {
                                medio = medio + 1;
                            } else if (consumo <= 750) {
                                alto = alto + 1;
                            } else {
                                critico = critico + 1;

                                //DEPENDE DEL VALOR Y DEL ESTADO DEL MEDIDOR
                                if (consumo > 900) {
                                    sobrecargas = sobrecargas + 1;
                                    System.out.println("Alerta! posible sobrecarga");
                                } else if (elevados_grupo >= 3) {
                                    System.out.println("Alerta! medidor con consumo elevado reiterado");
                                } else {
                                    System.out.println("Consumo crítico moderado");
                                }
                            }
                        }

                        //INFORME PARCIAL POR MEDIDOR
                        promedio_grupo = (float) suma_grupo / 8;
                        System.out.println("--- Informe parcial medidor " + g + " ---");
                        System.out.println("Total: " + suma_grupo + " | Promedio: " + promedio_grupo + " | Rechazados: " + rechazados_grupo);
                        System.out.println("Mayor: " + mayor_grupo + " | Menor: " + menor_grupo + " | Elevados: " + elevados_grupo);
                        System.out.println("Clasificación del medidor: " + control.clasificar(promedio_grupo));

                        //COMPARACION ENTRE MEDIDORES
                        suma_partes = suma_partes + suma_grupo;
                        if (g == 1 || suma_grupo > suma_medidor_mayor) {
                            medidor_mayor = g;
                            suma_medidor_mayor = suma_grupo;
                        }
                        if (g == 1 || suma_grupo < suma_medidor_menor) {
                            medidor_menor = g;
                            suma_medidor_menor = suma_grupo;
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

                System.out.println("----INFORME GENERAL ----");
                System.out.println("Medidores: " + medidores + " | Total procesado: " + total);
                System.out.println("Registros válidos: " + validos + " | Rechazados: " + rechazados);
                System.out.println("Total de kWh: " + suma_general + " | Promedio: " + promedio);
                System.out.println("Mayor: " + mayor + " | Menor: " + menor);
                System.out.println("Registros elevados (>500): " + elevados_general + " | Sobrecargas (>900): " + sobrecargas);
                System.out.println("Bajo: " + bajo + " (" + control.porcentaje(bajo, validos) + "%)");
                System.out.println("Medio: " + medio + " (" + control.porcentaje(medio, validos) + "%)");
                System.out.println("Alto: " + alto + " (" + control.porcentaje(alto, validos) + "%)");
                System.out.println("Crítico: " + critico + " (" + control.porcentaje(critico, validos) + "%)");
                System.out.println("Rechazados sobre el total procesado: " + control.porcentaje(rechazados, total) + "%");
                System.out.println("Clasificación final: " + control.clasificar(promedio));
                System.out.println("Medidor con más consumo: " + medidor_mayor + " (" + suma_medidor_mayor + ")");
                System.out.println("Medidor con menos consumo: " + medidor_menor + " (" + suma_medidor_menor + ")");
                if (suma_partes == suma_general && validos == medidores * 8) {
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