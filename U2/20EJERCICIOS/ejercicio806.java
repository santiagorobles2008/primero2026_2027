import java.util.Scanner;

public class ejercicio806 {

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

    //FUNCION PARA CLASIFICAR SEGUN EL PROMEDIO DEL HUESPED
    public String clasificar(float promedio) {
        String texto;
        if (promedio <= 7) {
            texto = "Corta";
        } else if (promedio <= 14) {
            texto = "Media";
        } else if (promedio <= 21) {
            texto = "Larga";
        } else {
            texto = "Prolongada";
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
        ejercicio806 hotel = new ejercicio806();

        //DECLARAMOS VARIABLES
        
        int opcion = 0;
        int huespedes = 0;
        int noches = 0;
        int validos = 0;
        int rechazados = 0;
        int total = 0;
        int suma_general = 0;
        int mayor = 0;
        int menor = 0;
        int descuentos_general = 0;
        int aprobaciones = 0;
        int corta = 0;
        int media = 0;
        int larga = 0;
        int prolongada = 0;
        int suma_partes = 0;
        int suma_grupo = 0;
        int rechazados_grupo = 0;
        int descuentos_grupo = 0;
        int mayor_grupo = 0;
        int menor_grupo = 0;
        int huesped_mayor = 0;
        int suma_huesped_mayor = 0;
        int huesped_menor = 0;
        int suma_huesped_menor = 0;
        float promedio = 0.0f;
        float promedio_grupo = 0.0f;
        boolean hay_datos = false;
        boolean mostrar = false;
        boolean salir = false;
        String confirmar = "";

        //CICLO DO PARA EL MENU

        do {
            mostrar = false;
            System.out.println("----- MENÚ RESERVACIONES HOTELERAS----");
            System.out.println("1. Procesar un nuevo lote de huéspedes");
            System.out.println("2. Consultar el informe general");
            System.out.println("3. Finalizar");
            opcion = hotel.leerNumero(sc);

            //SE VALIDA QUE LAS OPCIONES INGRESADAS POR EL USUARIO SEAN VALIDAS

            while (opcion < 1 || opcion > 3) {
                System.out.println("Dato inválido. Debe estar entre 1 y 3.");
                opcion = hotel.leerNumero(sc);
            }

            //SWITCH PARA LA OPCION ELEGIDA

            switch (opcion) {
                case 1:
                    //REINICIO DE ACUMULADORES Y CONTADORES
                    suma_general = 0;
                    validos = 0;
                    rechazados = 0;
                    total = 0;
                    descuentos_general = 0;
                    aprobaciones = 0;
                    suma_partes = 0;
                    corta = 0;
                    media = 0;
                    larga = 0;
                    prolongada = 0;
                    mayor = 0;
                    menor = 31;

                    System.out.println("¿Cuántos huéspedes va a procesar? (1 a 10)");
                    huespedes = hotel.leerNumero(sc);

                    //VALIDA QUE LOS DATOS INGRESADOS SEAN CORRECTOS
                    while (huespedes < 1 || huespedes > 10) {
                        System.out.println("Dato inválido. Debe estar entre 1 y 10.");
                        huespedes = hotel.leerNumero(sc);
                    }

                    //CICLO QUE RECORRE A LOS HUESPEDES
                    for (int g = 1; g <= huespedes; g++) {
                        suma_grupo = 0;
                        rechazados_grupo = 0;
                        descuentos_grupo = 0;
                        mayor_grupo = 0;
                        menor_grupo = 31;
                        System.out.println("--- Huésped " + g + " ---");

                        //CICLO QUE RECORRE LOS REGISTROS
                        for (int r = 1; r <= 8; r++) {
                            System.out.println("Huésped " + g + " | Registro " + r + " (noches reservadas, 1-30):");
                            noches = hotel.leerNumero(sc);
                            total = total + 1;

                            //VALIDA QUE LAS NOCHES ESTEN DENTRO DEL RANGO CORRECTO
                            while (noches < 1 || noches > 30) {
                                System.out.println("Dato inválido. Debe estar entre 1 y 30.");
                                rechazados = rechazados + 1;
                                rechazados_grupo = rechazados_grupo + 1;
                                total = total + 1;
                                noches = hotel.leerNumero(sc);
                            }

                            validos = validos + 1;
                            suma_general = suma_general + noches;
                            suma_grupo = suma_grupo + noches;

                            //ACTUALIZACION DEL VALOR MAYOR Y MENOR
                            if (noches > mayor) {
                                mayor = noches;
                            }
                            if (noches < menor) {
                                menor = noches;
                            }
                            if (noches > mayor_grupo) {
                                mayor_grupo = noches;
                            }
                            if (noches < menor_grupo) {
                                menor_grupo = noches;
                            }

                            //IF PARA CUANDO LA RESERVA TENGA DESCUENTO POR ESTADIA LARGA

                            if (noches > 14) {
                                descuentos_general = descuentos_general + 1;
                                descuentos_grupo = descuentos_grupo + 1;
                                System.out.println("Tarifa con descuento por estadía larga");
                            } else {
                                System.out.println("Tarifa normal");
                            }

                            //CLASIFICACION DEL REGISTRO SEGUN LAS NOCHES RESERVADAS
                            if (noches <= 7) {
                                corta = corta + 1;
                            } else if (noches <= 14) {
                                media = media + 1;
                            } else if (noches <= 21) {
                                larga = larga + 1;
                            } else {
                                prolongada = prolongada + 1;

                                //DEPENDE DEL VALOR Y DEL ESTADO DEL HUESPED
                                if (noches > 28) {
                                    aprobaciones = aprobaciones + 1;
                                    System.out.println("Alerta! reserva de larga duración requiere aprobación");
                                } else if (descuentos_grupo >= 3) {
                                    System.out.println("Alerta! huésped con estadías largas reiteradas");
                                } else {
                                    System.out.println("Estadía prolongada");
                                }
                            }
                        }

                        //INFORME PARCIAL POR HUESPED
                        promedio_grupo = (float) suma_grupo / 8;
                        System.out.println("--- Informe parcial huésped " + g + " ---");
                        System.out.println("Total: " + suma_grupo + " | Promedio: " + promedio_grupo + " | Rechazados: " + rechazados_grupo);
                        System.out.println("Mayor: " + mayor_grupo + " | Menor: " + menor_grupo + " | Con descuento: " + descuentos_grupo);
                        System.out.println("Clasificación del huésped: " + hotel.clasificar(promedio_grupo));

                        //COMPARACION ENTRE HUESPEDES
                        suma_partes = suma_partes + suma_grupo;
                        if (g == 1 || suma_grupo > suma_huesped_mayor) {
                            huesped_mayor = g;
                            suma_huesped_mayor = suma_grupo;
                        }
                        if (g == 1 || suma_grupo < suma_huesped_menor) {
                            huesped_menor = g;
                            suma_huesped_menor = suma_grupo;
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
                System.out.println("Huéspedes: " + huespedes + " | Total procesado: " + total);
                System.out.println("Registros válidos: " + validos + " | Rechazados: " + rechazados);
                System.out.println("Total de noches: " + suma_general + " | Promedio: " + promedio);
                System.out.println("Mayor: " + mayor + " | Menor: " + menor);
                System.out.println("Registros con descuento (>14): " + descuentos_general + " | Reservas por aprobar (>28): " + aprobaciones);
                System.out.println("Corta: " + corta + " (" + hotel.porcentaje(corta, validos) + "%)");
                System.out.println("Media: " + media + " (" + hotel.porcentaje(media, validos) + "%)");
                System.out.println("Larga: " + larga + " (" + hotel.porcentaje(larga, validos) + "%)");
                System.out.println("Prolongada: " + prolongada + " (" + hotel.porcentaje(prolongada, validos) + "%)");
                System.out.println("Rechazados sobre el total procesado: " + hotel.porcentaje(rechazados, total) + "%");
                System.out.println("Clasificación final: " + hotel.clasificar(promedio));
                System.out.println("Huésped con más noches: " + huesped_mayor + " (" + suma_huesped_mayor + ")");
                System.out.println("Huésped con menos noches: " + huesped_menor + " (" + suma_huesped_menor + ")");
                if (suma_partes == suma_general && validos == huespedes * 8) {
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