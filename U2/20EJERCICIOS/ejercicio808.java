import java.util.Scanner;

public class ejercicio808 {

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

    //FUNCION PARA CLASIFICAR SEGUN EL PROMEDIO DE LA FACTURA

    public String clasificar(float promedio) {
        String texto;
        if (promedio <= 500) {
            texto = "Básico";
        } else if (promedio <= 2500) {
            texto = "Estándar";
        } else if (promedio <= 7500) {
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
        ejercicio808 factura = new ejercicio808();

        //DECLARAMOS VARIABLES
        int opcion = 0;
        int facturas = 0;
        int importe = 0;
        int validos = 0;
        int rechazados = 0;
        int total = 0;
        int suma_general = 0;
        int mayor = 0;
        int menor = 10001;
        int retenciones_general = 0;
        int autorizaciones = 0;
        int basico = 0;
        int estandar = 0;
        int alto = 0;
        int critico = 0;
        int suma_partes = 0;
        int suma_grupo = 0;
        int rechazados_grupo = 0;
        int retenciones_grupo = 0;
        int mayor_grupo = 0;
        int menor_grupo = 10001;
        int factura_mayor = 0;
        int suma_factura_mayor = 0;
        int factura_menor = 0;
        int suma_factura_menor = 0;
        float promedio = 0.0f;
        float promedio_grupo = 0.0f;
        boolean hay_datos = false;
        boolean mostrar = false;
        boolean salir = false;
        String confirmar = "";

        //CICLO DO PARA EL MENU

        do {

            mostrar = false;
            System.out.println("----- MENÚ SISTEMA DE FACTURACIÓN ----");
            System.out.println("1. Procesar un nuevo lote de facturas");
            System.out.println("2. Consultar el informe general");
            System.out.println("3. Finalizar");
            opcion = factura.leerNumero(sc);

            //SE VALIDA QUE LAS OPCIONES INGRESADAS POR EL USUARIO SEAN VALIDAS
            while (opcion < 1 || opcion > 3) {
                System.out.println("Dato inválido. Debe estar entre 1 y 3.");
                opcion = factura.leerNumero(sc);
            }

            //SWITCH PARA LA OPCION ELEGIDA


            switch (opcion) {
                case 1:
                    //REINICIO DE ACUMULADORES Y CONTADORES

                    suma_general = 0;
                    validos = 0;
                    rechazados = 0;
                    total = 0;
                    retenciones_general = 0;
                    autorizaciones = 0;
                    suma_partes = 0;
                    basico = 0;
                    estandar = 0;
                    alto = 0;
                    critico = 0;
                    mayor = 0;
                    menor = 10001;

                    System.out.println("¿Cuántas facturas va a procesar? (1 a 10)");
                    facturas = factura.leerNumero(sc);

                    //VALIDA QUE LOS DATOS INGRESADOS SEAN CORRECTOS

                    while (facturas < 1 || facturas > 10) {
                        System.out.println("Dato inválido. Debe estar entre 1 y 10.");
                        facturas = factura.leerNumero(sc);
                    }

                    //CICLO QUE RECORRE LAS FACTURAS

                    for (int g = 1; g <= facturas; g++) {
                        suma_grupo = 0;
                        rechazados_grupo = 0;
                        retenciones_grupo = 0;
                        mayor_grupo = 0;
                        menor_grupo = 10001;
                        System.out.println("--- Factura " + g + " ---");

                        //CICLO QUE RECORRE LOS REGISTROS

                        for (int r = 1; r <= 8; r++) {
                            System.out.println("Factura " + g + " | Registro " + r
                                    + " (importe en dólares, 1-10000):");
                            importe = factura.leerNumero(sc);
                            total = total + 1;

                            //VALIDA QUE EL IMPORTE ESTE DENTRO DEL RANGO CORRECTO

                            while (importe < 1 || importe > 10000) {
                                System.out.println("Dato inválido. Debe estar entre 1 y 10000.");
                                rechazados = rechazados + 1;
                                rechazados_grupo = rechazados_grupo + 1;
                                total = total + 1;
                                importe = factura.leerNumero(sc);
                            }

                            validos = validos + 1;
                            suma_general = suma_general + importe;
                            suma_grupo = suma_grupo + importe;

                            //ACTUALIZACION DEL VALOR MAYOR Y MENOR
                            if (importe > mayor) {
                                mayor = importe;
                            }
                            if (importe < menor) {
                                menor = importe;
                            }
                            if (importe > mayor_grupo) {
                                mayor_grupo = importe;
                            }
                            if (importe < menor_grupo) {
                                menor_grupo = importe;
                            }

                            //IF PARA CUANDO EL IMPORTE ESTE SUJETO A RETENCION

                            if (importe > 2500) {
                                retenciones_general = retenciones_general + 1;
                                retenciones_grupo = retenciones_grupo + 1;
                                System.out.println("Importe sujeto a retención");
                            } else {
                                System.out.println("Importe sin retención");
                            }

                            //CLASIFICACION DEL REGISTRO SEGUN EL IMPORTE

                            if (importe <= 500) {
                                basico = basico + 1;
                            } else if (importe <= 2500) {
                                estandar = estandar + 1;
                            } else if (importe <= 7500) {
                                alto = alto + 1;
                            } else {
                                critico = critico + 1;

                                //DEPENDE DEL VALOR Y DEL ESTADO DE LA FACTURA

                                if (importe > 9500) {
                                    autorizaciones = autorizaciones + 1;
                                    System.out.println("Alerta! importe requiere autorización");
                                } else if (retenciones_grupo >= 3) {
                                    System.out.println("Alerta! factura con importes altos reiterados");
                                } else {
                                    System.out.println("Importe crítico");
                                }
                            }
                        }

                        //INFORME PARCIAL POR FACTURA

                        promedio_grupo = (float) suma_grupo / 8;
                        System.out.println("--- Informe parcial factura " + g + " ---");
                        System.out.println("Total: " + suma_grupo + " | Promedio: "
                                + promedio_grupo + " | Rechazados: " + rechazados_grupo);
                        System.out.println("Mayor: " + mayor_grupo + " | Menor: " + menor_grupo
                                + " | Con retención: " + retenciones_grupo);
                        System.out.println("Clasificación de la factura: "
                                + factura.clasificar(promedio_grupo));

                        //COMPARACION ENTRE FACTURAS

                        suma_partes = suma_partes + suma_grupo;
                        if (g == 1 || suma_grupo > suma_factura_mayor) {
                            factura_mayor = g;
                            suma_factura_mayor = suma_grupo;
                        }
                        if (g == 1 || suma_grupo < suma_factura_menor) {
                            factura_menor = g;
                            suma_factura_menor = suma_grupo;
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
                System.out.println("Facturas: " + facturas + " | Total procesado: " + total);
                System.out.println("Registros válidos: " + validos + " | Rechazados: " + rechazados);
                System.out.println("Total de importes: " + suma_general + " | Promedio: " + promedio);
                System.out.println("Mayor: " + mayor + " | Menor: " + menor);
                System.out.println("Registros con retención (>2500): " + retenciones_general
                        + " | Importes por autorizar (>9500): " + autorizaciones);
                System.out.println("Básico: " + basico + " (" + factura.porcentaje(basico, validos) + "%)");
                System.out.println("Estándar: " + estandar + " (" + factura.porcentaje(estandar, validos) + "%)");
                System.out.println("Alto: " + alto + " (" + factura.porcentaje(alto, validos) + "%)");
                System.out.println("Crítico: " + critico + " (" + factura.porcentaje(critico, validos) + "%)");
                System.out.println("Rechazados sobre el total procesado: "
                        + factura.porcentaje(rechazados, total) + "%");
                System.out.println("Clasificación final: " + factura.clasificar(promedio));
                System.out.println("Factura con más importe: " + factura_mayor
                        + " (" + suma_factura_mayor + ")");
                System.out.println("Factura con menos importe: " + factura_menor
                        + " (" + suma_factura_menor + ")");
                if (suma_partes == suma_general && validos == facturas * 8) {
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